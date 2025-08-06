package com.felix.domain;

import java.io.Serializable;
import java.util.Date;

import javax.validation.constraints.NotNull;

import org.springframework.data.neo4j.annotation.GraphProperty;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;
import org.springframework.data.neo4j.support.index.IndexType;

@NodeEntity
public class History extends AbstractEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Indexed(unique = true)
    private String code;
    private String name;
    private int month;
    private int caredNo;

    public History() {
    }

    public History(String code, String name, int month, Date purchaseDate) {
        this.code = code;
        this.name = name;
        this.month = month;
        this.purchaseDate = purchaseDate;
    }
    @GraphProperty(propertyType = Long.class)
    private Date purchaseDate;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public int getCaredNo() {
        return caredNo;
    }

    public void setCaredNo(int caredNo) {
        this.caredNo = caredNo;
    }

}
