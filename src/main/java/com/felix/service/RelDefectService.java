package com.felix.service;

import java.util.List;
import com.felix.domain.RelDefect;

public interface RelDefectService extends GenericService<RelDefect> {

    public List<RelDefect> find(String keyword);

    public List<RelDefect> find(String code, String name);

    public RelDefect findByCode(String code);

    public boolean checkUsed(String code);

}
