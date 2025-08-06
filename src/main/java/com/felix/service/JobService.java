package com.felix.service;

import java.util.List;
import com.felix.domain.Job;

public interface JobService extends GenericService<Job> {

    public List<Job> find(String keyword);

    public List<Job> find(String orderCode, Long customerId, Long productCodeId, Long factoryId, Integer skip, Integer limit);

    public Job findByCode(String code);

    public Boolean checkUsed(String code);
    
    public void deleteOutgoing(String code);
    
    public void deleteDetach(String code);
    
    public void deleteMultiOutgoing(List<String> codes);
    
    public void deleteMultiDetach(List<String> codes);

}
