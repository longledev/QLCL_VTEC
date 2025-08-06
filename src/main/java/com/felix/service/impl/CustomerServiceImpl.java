package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.Customer;
import com.felix.repository.CustomerRepository;
import com.felix.service.CustomerService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.regex.Pattern;

@Service(value = "customerService")
public class CustomerServiceImpl extends AbstractServiceImpl<Customer> implements CustomerService {

    private final CustomerRepository repository;

    @Autowired
    public CustomerServiceImpl(CustomerRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<Customer> find(String keyword) {
        List<Customer> result = repository.find(keyword);
        return result;
    }

    @Override
    public Customer findByCode(String code) {
        Customer result = repository.findByCode(code);
        return result;
    }

    @Override
    public Customer findByName(String name) {
        Customer result = repository.findByName(name);
        return result;
    }

    @Transactional
    @Override
    @SuppressWarnings("unchecked")
    public List<Customer> findByIds(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }

        String query = "MATCH (c:Customer) WHERE id(c) IN {ids} RETURN c";
        Map<String, Object> params = new HashMap<>();
        params.put("ids", new ArrayList<>(ids));

        return repository.query(query, params).as(List.class);
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<Customer> find(String code, String name, Integer skip, Integer limit) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder query = new StringBuilder("MATCH (n:Customer)");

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
