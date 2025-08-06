package com.felix.service;

import java.util.List;
import com.felix.domain.Category;

public interface CategoryService extends GenericService<Category> {

    public List<Category> find(String keyword);

    public List<Category> find(String code, String name, Integer skip, Integer limit);

    public Category findByCode(String code);
    
    public Category findByName(String name);

    public Boolean checkUsed(String code);

}
