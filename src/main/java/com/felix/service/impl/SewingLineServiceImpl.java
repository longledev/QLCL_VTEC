package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.SewingLine;
import com.felix.repository.SewingLineRepository;
import com.felix.service.SewingLineService;
import java.util.ArrayList;
import java.util.regex.Pattern;

@Service(value = "sewingLineService")
public class SewingLineServiceImpl extends AbstractServiceImpl<SewingLine> implements SewingLineService {

    private final SewingLineRepository repository;

    @Autowired
    public SewingLineServiceImpl(SewingLineRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<SewingLine> find(String keyword) {
        List<SewingLine> result = repository.find(keyword);
        return result;
    }

    @Override
    public SewingLine findByCode(String code) {
        SewingLine result = repository.findByCode(code);
        return result;
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<SewingLine> find(String code, String name, Integer skip, Integer limit) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder query = new StringBuilder("MATCH (n:SewingLine)");

        List<String> whereClauses = new ArrayList<>();

        if (code != null && !code.trim().isEmpty()) {
            String codeVal = code.trim().toLowerCase();
            params.put("code", codeVal);
            whereClauses.add("LEFT(LOWER(n.code), length({code})) = {code}");
        }

        if (name != null && !name.trim().isEmpty()) {
            params.put("name", ".*" + Pattern.quote(name.trim().toLowerCase()) + ".*");
            whereClauses.add("n.name =~ {name}");
        }

        if (!whereClauses.isEmpty()) {
            query.append(" WHERE ").append(String.join(" AND ", whereClauses));
        }

        query.append(" RETURN n ORDER BY n.code");

        if (skip != null && limit != null && skip >= 0 && limit > 0) {
            query.append(" SKIP {skip} LIMIT {limit}");
            params.put("skip", skip);
            params.put("limit", limit);
        }

        String cypher = query.toString();
        System.out.println("Generated Query: " + cypher);

        return repository.query(cypher, params).as(List.class);
    }

    @Override
    public Boolean checkUsed(String code) {
        return Boolean.TRUE.equals(repository.checkUsed(code));
    }

}
