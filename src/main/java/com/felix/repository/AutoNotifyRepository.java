package com.felix.repository;

import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;

import com.felix.domain.AutoNotify;


@Lazy
public interface AutoNotifyRepository extends GraphRepository<AutoNotify> {
	
	@Query("START n=node({0}) MATCH n<-[:AUTONOTIFY_CONSUMER]-r RETURN r")
	List<AutoNotify> findAllByConsumer(Long consumerId);
	@Query("MATCH (n:AutoNotify) WHERE n.notifyDate >= {0} AND n.notifyDate <= {1} AND n.sent = false RETURN n")
	List<AutoNotify> findForSchedule(Long from, Long to);
	
}
