package com.felix.service;

import java.util.List;
import com.felix.domain.Materials;

public interface MaterialsService extends GenericService<Materials> {

    public List<Materials> find(String keyword);

    public List<Materials> find(String code, String name);

    public Materials findByCode(String code);

    public boolean checkUsed(String code);

}
