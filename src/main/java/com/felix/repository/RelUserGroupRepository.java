package com.felix.repository;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.repository.GraphRepository;

import com.felix.domain.RelUserGroup;

@Lazy
public interface RelUserGroupRepository extends GraphRepository<RelUserGroup> {
		
}
