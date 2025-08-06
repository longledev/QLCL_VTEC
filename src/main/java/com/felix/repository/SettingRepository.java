package com.felix.repository;

import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;

import com.felix.domain.Setting;


@Lazy
public interface SettingRepository extends GraphRepository<Setting> {
	@Query("MATCH (n:Setting) WHERE "
            + "(LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name!) =~ LOWER({0})"
            + " ) RETURN n")
	List<Setting> find(String keyword);
	
	@Query("MATCH (n:Setting) WHERE n.code={0} RETURN n limit 1")
	Setting findByCode(String code);
	
}
