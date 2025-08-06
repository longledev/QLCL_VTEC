package com.felix.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.felix.domain.RelUserGroup;
import com.felix.repository.RelUserGroupRepository;
import com.felix.service.RelUserGroupService;

@Service(value = "relUserGroupService")
public class RelUserGroupServiceImpl extends AbstractServiceImpl<RelUserGroup> implements RelUserGroupService {

    private final RelUserGroupRepository repository;

    @Autowired
    public RelUserGroupServiceImpl(RelUserGroupRepository repository) {
        super(repository);
        this.repository = repository;
    }

}
