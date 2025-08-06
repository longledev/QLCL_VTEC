package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.Template;
import com.felix.repository.TemplateRepository;
import com.felix.service.TemplateService;

@Service(value = "templateService")
public class TemplateServiceImpl extends AbstractServiceImpl<Template> implements TemplateService {

    private final TemplateRepository repository;

    @Autowired
    public TemplateServiceImpl(TemplateRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<Template> find(String keyword) {
        List<Template> result = repository.find(keyword);
        return result;
    }

    @Override
    public Template findByCode(String code) {
        Template result = repository.findByCode(code);
        return result;
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<Template> find(String code, String name) {
        Map<String, Object> params = new HashMap<>();
        String START = "MATCH (n:Template)";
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

}
