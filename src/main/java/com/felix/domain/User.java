package com.felix.domain;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import org.neo4j.graphdb.Direction;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;
import org.springframework.data.neo4j.annotation.RelatedToVia;
import org.springframework.data.neo4j.support.index.IndexType;

@NodeEntity
public class User extends TrackingEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Indexed(unique = true)
    private String code;
    @NotNull
    private String password;
    @NotNull
    private String fullName;
    @Indexed(indexType = IndexType.FULLTEXT, indexName = "FullNameUnsigned")
    private String nameUnsigned; // Xu ly khong dau de toi uu tim kiem theo ten
    private String email;
    private String phone;
    private String rememberToken ;
    private boolean system;
    private boolean locked;
    private int type; //0 admin, 1 Factory, 2 Zone, 3 support, 4 staff
    private String urlAvatar;
    @RelatedToVia(type = "REL_USER_GROUP", direction = Direction.INCOMING)
    private Iterable<RelUserGroup> groups;

    public boolean isAdmin() {
        return type == 0;
    }

    /* getter and setter method */
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUrlAvatar() {
        return urlAvatar;
    }

    public void setUrlAvatar(String urlAvatar) {
        this.urlAvatar = urlAvatar;
    }

    public boolean isSystem() {
        return system;
    }

    public void setSystem(boolean system) {
        this.system = system;
    }

    public boolean isLocked() {
        return locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Iterable<RelUserGroup> getGroups() {
        return groups;
    }

    public void setGroups(Iterable<RelUserGroup> groups) {
        this.groups = groups;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getRememberToken() {
        return rememberToken;
    }

    public void setRememberToken(String rememberToken) {
        this.rememberToken = rememberToken;
    }

    public String getNameUnsigned() {
        return nameUnsigned;
    }

    public void setNameUnsigned(String nameUnsigned) {
        this.nameUnsigned = nameUnsigned;
    }

}
