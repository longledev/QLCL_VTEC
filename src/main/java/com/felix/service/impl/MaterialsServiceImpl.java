package com.felix.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.felix.domain.Materials;
import com.felix.repository.MaterialsRepository;
import com.felix.service.MaterialsService;

@Service(value = "materialsService")
public class MaterialsServiceImpl extends AbstractServiceImpl<Materials> implements MaterialsService {

    private final MaterialsRepository repository;

    @Autowired
    public MaterialsServiceImpl(MaterialsRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<Materials> find(String keyword) {
        List<Materials> result = repository.find(keyword);
        return result;
    }

    @Override
    public Materials findByCode(String code) {
        Materials result = repository.findByCode(code);
        return result;
    }

    @SuppressWarnings("unchecked")
    @Transactional
    @Override
    public List<Materials> find(String code, String name) {
        Map<String, Object> params = new HashMap<>();
        String START = "MATCH (n:Materials)";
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
