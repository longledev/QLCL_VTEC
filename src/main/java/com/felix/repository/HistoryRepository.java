package com.felix.repository;

import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;

import com.felix.domain.History;

@Lazy
public interface HistoryRepository extends GraphRepository<History> {

    @Query("MATCH (n:History) WHERE  "
            + "(LOWER(n.code) =~ LOWER({0}) OR LOWER(n.name!) =~ LOWER({0})"
            + " ) RETURN n")
    List<History> find(String keyword);

    @Query("MATCH (n:History), n<-[:HISTORY_CONSUMER]-h WHERE n.code={0} AND n.deleted = false RETURN h")
    List<History> findByConsumerCode(String consumerCode);

    @Query("MATCH (n:History), n<-[:HISTORY_CONSUMER]-h WHERE ID(n) = {0}  n.deleted = false RETURN h")
    List<History> findByConsumerId(Long id);

    @Query("MATCH (n:History) WHERE n.code={0}  WHERE  n.deleted = false RETURN n limit 1")
    History findByCode(String code);

}
