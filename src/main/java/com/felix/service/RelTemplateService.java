package com.felix.service;

import java.util.List;
import com.felix.domain.RelTemplate;

public interface RelTemplateService extends GenericService<RelTemplate> {

    public List<RelTemplate> find(String keyword);

    public List<RelTemplate> find(String code, String name);

    public RelTemplate findByCode(String code);

    public boolean checkUsed(String code);

}
