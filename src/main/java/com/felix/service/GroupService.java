package com.felix.service;

import java.util.List;
import com.felix.domain.Group;

public interface GroupService extends GenericService<Group> {

    public List<Group> find(String keyword);

    public List<Group> find(String code, String name);

    public List<Group> findByUserCode(String userCode);

}
