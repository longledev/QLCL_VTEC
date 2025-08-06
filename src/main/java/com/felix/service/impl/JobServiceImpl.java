package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.Job;
import com.felix.repository.JobRepository;
import com.felix.service.JobService;
import java.util.ArrayList;
import java.util.regex.Pattern;

@Service(value = "jobService")
public class JobServiceImpl extends AbstractServiceImpl<Job> implements JobService {

    private final JobRepository repository;

    @Autowired
    public JobServiceImpl(JobRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<Job> find(String keyword) {
        List<Job> result = repository.find(keyword);
        return result;
    }

    @Override
    public Job findByCode(String code) {
        Job result = repository.findByCode(code);
        return result;
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<Job> find(String orderCode, Long customerId, Long productCodeId, Long factoryId, Integer skip, Integer limit) {
        Map<String, Object> params = new HashMap<>();
        StringBuilder query = new StringBuilder("MATCH (n:Job)");

        if (customerId != null) {
            query.append(", (n)-[:JOB_CUSTOMER]->(cust:Customer)");
            params.put("customerId", customerId);
        }
        
        if (productCodeId != null) {
            query.append(", (n)-[:JOB_PRODUCTCODE]->(pc:ProductCode)");
            params.put("productCodeId", productCodeId);
        }

        if (factoryId != null) {
            query.append(", (n)-[:JOB_FACTORY]->(fact:Factory)");
            params.put("factoryId", factoryId);
        }

        List<String> whereClauses = new ArrayList<>();

        if (orderCode != null && !orderCode.trim().isEmpty()) {
            String codeVal = orderCode.trim().toLowerCase();
            params.put("orderCode", codeVal);
            whereClauses.add("LEFT(LOWER(n.orderCode), length({orderCode})) = {orderCode}");
        }

        if (customerId != null) {
            whereClauses.add("id(cust) = {customerId}");
        }

        if (productCodeId != null) {
            whereClauses.add("id(pc) = {productCodeId}");
        }

        if (factoryId != null) {
            whereClauses.add("id(fact) = {factoryId}");
        }

        if (!whereClauses.isEmpty()) {
            query.append(" WHERE ").append(String.join(" AND ", whereClauses));
        }

        query.append(" RETURN n ORDER BY n.createdDate ASC");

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

    @Override
    public void deleteOutgoing(String code) {
        if (code != null && !code.trim().isEmpty()) {
            repository.deleteOutgoing(code);
        }
    }

    @Override
    public void deleteDetach(String code) {
        if (code != null && !code.trim().isEmpty()) {
            repository.deleteDetach(code);
        }
    }

    @Override
    public void deleteMultiOutgoing(List<String> codes) {
        if (codes != null && !codes.isEmpty()) {
            repository.deleteMultiOutgoing(codes);
        }
    }

    @Override
    public void deleteMultiDetach(List<String> codes) {
        if (codes != null && !codes.isEmpty()) {
            repository.deleteMultiDetach(codes);
        }
    }

}
