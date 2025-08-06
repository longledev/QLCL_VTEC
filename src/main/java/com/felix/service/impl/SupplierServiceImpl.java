package com.felix.service.impl;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.felix.domain.Supplier;
import com.felix.repository.SupplierRepository;
import com.felix.service.SupplierService;
import com.felix.utils.Utility;

@Service(value = "supplierService")
public class SupplierServiceImpl extends AbstractServiceImpl<Supplier> implements SupplierService {

    private final SupplierRepository repository;

    @Autowired
    public SupplierServiceImpl(SupplierRepository repository) {
        super(repository);
        this.repository = repository;
    }

    @Override
    public List<Supplier> find(String keyword) {
        Date start = new Date();
        List<Supplier> result = repository.find(keyword);
        Date end = new Date();
        Utility.printTime(start, end);
        return result;
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<Supplier> find(String code, String name) {
        Map<String, Object> params = new HashMap<>();
        String START = "START n=node:__types__(className='Supplier')";
        String MATCH = " ";
        String WHERE = " WHERE n.deleted = false";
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
    public Supplier findByCode(String supplierCode) {
        return repository.findByCode(supplierCode);
    }

}
