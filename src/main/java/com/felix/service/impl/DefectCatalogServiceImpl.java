package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.DefectCatalog;
import com.felix.repository.DefectCatalogRepository;
import com.felix.service.DefectCatalogService;
import java.util.ArrayList;
import java.util.regex.Pattern;

@Service(value = "defectCatalogService")
public class DefectCatalogServiceImpl extends AbstractServiceImpl<DefectCatalog> implements DefectCatalogService {

    private final DefectCatalogRepository repository;

    @Autowired
    public DefectCatalogServiceImpl(DefectCatalogRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<DefectCatalog> find(String keyword) {
        List<DefectCatalog> result = repository.find(keyword);
        return result;
    }

    @Override
    public DefectCatalog findByCode(String code) {
        DefectCatalog result = repository.findByCode(code);
        return result;
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<DefectCatalog> find(String code, String name, Integer skip, Integer limit) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder query = new StringBuilder("MATCH (n:DefectCatalog)");

        List<String> whereClauses = new ArrayList<>();

        if (code != null && !code.trim().isEmpty()) {
            String codeVal = code.trim().toLowerCase();
            params.put("code", codeVal);
            whereClauses.add("LEFT(LOWER(n.code), length({code})) = {code}");
        }

        if (name != null && !name.trim().isEmpty()) {
            params.put("name", ".*" + Pattern.quote(name.trim().toLowerCase()) + ".*");
            whereClauses.add("n.nameUnsigned =~ {name}");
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
    public boolean checkUsed(String code) {
        return repository.checkUsed(code);
    }

}
