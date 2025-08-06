package com.felix.service;

import java.util.List;
import com.felix.domain.Template;

public interface TemplateService extends GenericService<Template> {

    public List<Template> find(String keyword);

    public List<Template> find(String code, String name);

    public Template findByCode(String code);

    public boolean checkUsed(String code);

}
