package com.felix.service;

import java.util.List;
import com.felix.domain.RelChecking;

public interface RelCheckingService extends GenericService<RelChecking> {

    public List<RelChecking> find(String keyword);

    public List<RelChecking> find(String code, String name);

    public RelChecking findByCode(String code);

    public boolean checkUsed(String code);

}
