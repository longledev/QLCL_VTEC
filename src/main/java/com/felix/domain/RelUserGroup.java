package com.felix.domain;

import java.io.Serializable;

import org.springframework.data.neo4j.annotation.EndNode;
import org.springframework.data.neo4j.annotation.Fetch;
import org.springframework.data.neo4j.annotation.RelationshipEntity;
import org.springframework.data.neo4j.annotation.StartNode;

@RelationshipEntity(type = "REL_USER_GROUP")
public class RelUserGroup extends AbstractEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @StartNode
    private User user;
    @Fetch
    @EndNode
    private Group group;
    private boolean full;

    public RelUserGroup() {
    }

    public RelUserGroup(User user, Group group) {
        this.user = user;
        this.group = group;
    }

    public Group getGroup() {
        return group;
    }

    public void setGroup(Group group) {
        this.group = group;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public boolean isFull() {
        return full;
    }

    public void setFull(boolean full) {
        this.full = full;
    }

}
