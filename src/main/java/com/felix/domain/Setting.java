package com.felix.domain;

import java.io.Serializable;
import java.util.Date;
import javax.validation.constraints.NotNull;
import org.springframework.data.neo4j.annotation.GraphProperty;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;
import org.springframework.data.neo4j.support.index.IndexType;

@NodeEntity
public class Setting extends AbstractEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @NotNull
    @Indexed(unique = true)
    private String code;
    private int month;
    private int remainBefore; 
    private String token;
    private String publicToken;
    @GraphProperty(propertyType = Long.class)
    private Date syncDate;
    private String pbxToken;
    private String emailContent;
    private String shareContent;
    private String enEmailContent;
    private String enShareContent;
    //Server mail
    private String userEmail;
    private String password;
    
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getEmailContent() {
        return emailContent;
    }

    public void setEmailContent(String emailContent) {
        this.emailContent = emailContent;
    }

    public String getShareContent() {
        return shareContent;
    }

    public void setShareContent(String shareContent) {
        this.shareContent = shareContent;
    }

    public String getEnEmailContent() {
        return enEmailContent;
    }

    public void setEnEmailContent(String enEmailContent) {
        this.enEmailContent = enEmailContent;
    }

    public String getEnShareContent() {
        return enShareContent;
    }

    public void setEnShareContent(String enShareContent) {
        this.enShareContent = enShareContent;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getSyncDate() {
        return syncDate;
    }

    public void setSyncDate(Date syncDate) {
        this.syncDate = syncDate;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getRemainBefore() {
        return remainBefore;
    }

    public void setRemainBefore(int remainBefore) {
        this.remainBefore = remainBefore;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getPublicToken() {
        return publicToken;
    }

    public void setPublicToken(String publicToken) {
        this.publicToken = publicToken;
    }

    public String getPbxToken() {
        return pbxToken;
    }

    public void setPbxToken(String pbxToken) {
        this.pbxToken = pbxToken;
    }

}
