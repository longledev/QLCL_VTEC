package com.felix.service;

import java.util.List;
import com.felix.domain.DefectCatalog;

public interface DefectCatalogService extends GenericService<DefectCatalog> {

    public List<DefectCatalog> find(String keyword);

    public List<DefectCatalog> find(String code, String name, Integer skip, Integer limit);

    public DefectCatalog findByCode(String code);

    public boolean checkUsed(String code);

}
