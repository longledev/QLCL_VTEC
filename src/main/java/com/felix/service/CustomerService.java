package com.felix.service;

import java.util.List;
import com.felix.domain.Customer;
import java.util.Set;

public interface CustomerService extends GenericService<Customer> {

    public List<Customer> find(String keyword);
    
    public List<Customer> findByIds(Set<Long> ids);

    public List<Customer> find(String code, String name, Integer skip, Integer limit);

    public Customer findByCode(String code);
    
    public Customer findByName(String name);

    public Boolean checkUsed(String code);

}
