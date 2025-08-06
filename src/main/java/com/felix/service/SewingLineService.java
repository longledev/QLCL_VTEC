package com.felix.service;

import java.util.List;
import com.felix.domain.SewingLine;

public interface SewingLineService extends GenericService<SewingLine> {

    public List<SewingLine> find(String keyword);

    public List<SewingLine> find(String code, String name, Integer skip, Integer limit);

    public SewingLine findByCode(String code);

    public Boolean checkUsed(String code);

}
