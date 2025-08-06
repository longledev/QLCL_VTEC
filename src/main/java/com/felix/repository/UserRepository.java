package com.felix.repository;

import java.util.List;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.neo4j.annotation.Query;
import org.springframework.data.neo4j.repository.GraphRepository;
import org.springframework.data.neo4j.repository.RelationshipOperationsRepository;

import com.felix.domain.User;

@Lazy
public interface UserRepository extends GraphRepository<User>,
        RelationshipOperationsRepository<User> {

    @Query("MATCH(n:User) WHERE  n.system = false AND n.code <> 'root' RETURN DISTINCT n ORDER BY n.createdDate DESC")
    List<User> findAllNormalUser();

    @Query("MATCH(n:User) WHERE  n.system = true AND n.code <> 'root' RETURN n")
    List<User> findAllSystemUser();

    @Query("MATCH(n:User) WHERE  n.system = true AND n.code <> 'root' RETURN n.code")
    List<String> findAllSystemUserCode();

    @Query("MATCH(n:User) WHERE  n.system = false AND  "
            + "(LOWER(n.code) =~ LOWER({0}) OR LOWER(n.fullName) =~ LOWER({0})"
            + " OR LOWER(n.email) =~ LOWER({0})) RETURN n")
    List<User> find(String keyword);

    @Query("MATCH(n:User) WHERE n.code = {0}  RETURN n LIMIT 1")
    User findByCode(String code);

    @Query("MATCH(n:User) WHERE n.phone = {0}  RETURN n LIMIT 1")
    User findByPhone(String code);

    @Query("MATCH(n:User) WHERE n.code = {0} AND HAS(n.password) AND n.password = {1} AND n.locked = false  RETURN n LIMIT 1")
    User login(String code, String password);

    @Query("MATCH(n:User) WHERE n.code = {0} AND HAS(n.password) AND n.locked = false  RETURN n LIMIT 1")
    User loginUsername(String username);

    @Query("MATCH (n) WHERE id(n) = {0} "
            + "MATCH (n)<-[:REL_NOTIFICATION_USER]-(:NotificationUser)-[:REL_USER_NOTIFICATION]->(u:User) "
            + "WHERE u.system = false "
            + "RETURN DISTINCT u")
    List<User> searchByNotificationID(Long notificationId);

    @Query("MATCH (n:Group), u-[:REL_USER_GROUP]->n WHERE n.code = {0} RETURN u")
    List<User> findByGroup(String code);
}
