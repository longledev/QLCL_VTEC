package com.felix.domain;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import org.neo4j.graphdb.Direction;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;
import org.springframework.data.neo4j.annotation.RelatedTo;

@NodeEntity
public class RelChecking extends AbstractEntity implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @NotNull
    @Indexed(unique = true)
    private String code;
    private String name;
    private String description;
    private int quantity; // so luong kiem tra
    private int rquantity; // so luong dat yeu cau
    private int nquantity; // so luong khong dat yeu cau
    private int equantity; // so luong loi
    @RelatedTo(type = "RELCHECKING_JOBDETAIL", direction = Direction.OUTGOING)
    protected JobDetail jobDetail;
    @RelatedTo(type = "RELCHECKING_USER", direction = Direction.OUTGOING)
    protected  User user;
    @RelatedTo(type = "RELDEFECT_RELCHECKING", direction = Direction.INCOMING)
    private Iterable<RelDefect> relDefect;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getRquantity() {
        return rquantity;
    }

    public void setRquantity(int rquantity) {
        this.rquantity = rquantity;
    }

    public int getNquantity() {
        return nquantity;
    }

    public void setNquantity(int nquantity) {
        this.nquantity = nquantity;
    }

    public int getEquantity() {
        return equantity;
    }

    public void setEquantity(int equantity) {
        this.equantity = equantity;
    }

    public JobDetail getJobDetail() {
        return jobDetail;
    }

    public void setJobDetail(JobDetail jobDetail) {
        this.jobDetail = jobDetail;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Iterable<RelDefect> getRelDefect() {
        return relDefect;
    }

    public void setRelDefect(Iterable<RelDefect> relDefect) {
        this.relDefect = relDefect;
    }

}
