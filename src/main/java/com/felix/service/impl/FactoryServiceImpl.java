package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.Factory;
import com.felix.repository.FactoryRepository;
import com.felix.service.FactoryService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.regex.Pattern;

@Service(value = "factoryService")
public class FactoryServiceImpl extends AbstractServiceImpl<Factory> implements FactoryService {

    private final FactoryRepository repository;

    @Autowired
    public FactoryServiceImpl(FactoryRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<Factory> find(String keyword) {
        List<Factory> result = repository.find(keyword);
        return result;
    }

    @Override
    public Factory findByCode(String code) {
        Factory result = repository.findByCode(code);
        return result;
    }

    @Transactional
    @Override
    @SuppressWarnings("unchecked")
    public List<Factory> findByIds(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }

        String query = "MATCH (c:Factory) WHERE id(c) IN {ids} RETURN c";
        Map<String, Object> params = new HashMap<>();
        params.put("ids", new ArrayList<>(ids));

        return repository.query(query, params).as(List.class);
    }
    
    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<Factory> find(String code, String name, Integer skip, Integer limit) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder query = new StringBuilder("MATCH (n:Factory)");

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
    public Boolean checkUsed(String code) {
        return Boolean.TRUE.equals(repository.checkUsed(code));
    }

}
