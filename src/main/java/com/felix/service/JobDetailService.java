package com.felix.service;

import java.util.List;
import com.felix.domain.JobDetail;
import java.util.Set;

public interface JobDetailService extends GenericService<JobDetail> {

    public List<JobDetail> find(String keyword);

    public List<JobDetail> find(String code, String name);

    public JobDetail findByCode(String code);

    public boolean checkUsed(String code);
    
    public void deleteMultiOutgoing(Set<Long> ids);

}
