package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.ProductCode;
import com.felix.repository.ProductCodeRepository;
import com.felix.service.ProductCodeService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.regex.Pattern;

@Service(value = "productCodeService")
public class ProductCodeServiceImpl extends AbstractServiceImpl<ProductCode> implements ProductCodeService {

    private final ProductCodeRepository repository;

    @Autowired
    public ProductCodeServiceImpl(ProductCodeRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<ProductCode> find(String keyword) {
        List<ProductCode> result = repository.find(keyword);
        return result;
    }
    
    @Override
    public ProductCode findByCode(String code) {
        ProductCode result = repository.findByCode(code);
        return result;
    }
    
    @Transactional
    @Override
    @SuppressWarnings("unchecked")
    public List<ProductCode> findByIds(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return Collections.emptyList();
        }

        String query = "MATCH (c:ProductCode) WHERE id(c) IN {ids} RETURN c";
        Map<String, Object> params = new HashMap<>();
        params.put("ids", new ArrayList<>(ids));

        return repository.query(query, params).as(List.class);
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<ProductCode> find(String code, String name, String vendor, Long customerId, Long categoryId, Integer skip, Integer limit) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder query = new StringBuilder("MATCH (n:ProductCode)");

        if (customerId != null) {
            query.append(", (n)-[:PRODUCTCODE_CUSTOMER]->(cust:Customer)");
            params.put("customerId", customerId);
        }

        if (categoryId != null) {
            query.append(", (cat:Category), (n)-[:PRODUCTCODE_CATEGORY]->(cat)");
            params.put("categoryId", categoryId);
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

        if (vendor != null && !vendor.trim().isEmpty()) {
            String vendorVal = vendor.trim().toLowerCase();
            params.put("vendor", vendorVal);
            whereClauses.add("LEFT(LOWER(n.vendor), length({vendor})) = {vendor}");
        }

        if (customerId != null) {
            whereClauses.add("id(cust) = {customerId}");
        }

        if (categoryId != null) {
            whereClauses.add("id(cat) = {categoryId}");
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
