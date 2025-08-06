package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.JobDetail;
import com.felix.repository.JobDetailRepository;
import com.felix.service.JobDetailService;
import java.util.Set;

@Service(value = "jobDetailService")
public class JobDetailServiceImpl extends AbstractServiceImpl<JobDetail> implements JobDetailService {

    private final JobDetailRepository repository;

    @Autowired
    public JobDetailServiceImpl(JobDetailRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<JobDetail> find(String keyword) {
        List<JobDetail> result = repository.find(keyword);
        return result;
    }

    @Override
    public JobDetail findByCode(String code) {
        JobDetail result = repository.findByCode(code);
        return result;
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<JobDetail> find(String code, String name) {
        Map<String, Object> params = new HashMap<>();
        String START = "MATCH (n:JobDetail)";
        String MATCH = " ";
        String WHERE = " WHERE HAS(n.code)";
        if (code != null && !code.trim().isEmpty()) {
            code = ".*" + code.trim() + ".*";
            params.put("code", code);
            WHERE += " AND LOWER(n.code) =~ LOWER({code})";
        }
        if (name != null && !name.trim().isEmpty()) {
            name = ".*" + name.trim() + ".*";
            params.put("name", name);
            WHERE += " AND LOWER(n.name) =~ LOWER({name})";
        }

        String RETURN = " RETURN n";
        String ORDER_BY = "";
        String SKIP = "";
        String LIMIT = "";
        String squery = START + MATCH + WHERE + RETURN + ORDER_BY + SKIP + LIMIT;
        System.out.println(squery);
        return repository.query(squery, params).as(List.class);
    }

    @Override
    public boolean checkUsed(String code) {
        return repository.checkUsed(code);
    }
    
    @Override
    public void deleteMultiOutgoing(Set<Long> ids) {
        if (ids != null && !ids.isEmpty()) {
            repository.deleteMultiOutgoing(ids);
        }
    }

}
