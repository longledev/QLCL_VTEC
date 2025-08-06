package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.Checking;
import com.felix.repository.CheckingRepository;
import com.felix.service.CheckingService;
import java.util.ArrayList;
import java.util.regex.Pattern;

@Service(value = "checkingService")
public class CheckingServiceImpl extends AbstractServiceImpl<Checking> implements CheckingService {

    private final CheckingRepository repository;

    @Autowired
    public CheckingServiceImpl(CheckingRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<Checking> find(String keyword) {
        List<Checking> result = repository.find(keyword);
        return result;
    }

    @Override
    public Checking findByCode(String code) {
        Checking result = repository.findByCode(code);
        return result;
    }
    
    @Override
    public Checking findByName(String name) {
        Checking result = repository.findByName(name);
        return result;
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<Checking> find(String code, String name, Long zoneId, Integer skip, Integer limit) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder query = new StringBuilder("MATCH (n:Checking)");

        if (zoneId != null) {
            query.append(", (n)-[:CHECKING_ZONE]->(zone:Zone)");
            params.put("zoneId", zoneId);
        }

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


        if (zoneId != null) {
            whereClauses.add("id(zone) = {zoneId}");
        }


        if (!whereClauses.isEmpty()) {
            query.append(" WHERE ").append(String.join(" AND ", whereClauses));
        }

        query.append(" RETURN n ORDER BY n.position");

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
