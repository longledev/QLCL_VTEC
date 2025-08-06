package com.felix.domain;

import java.io.Serializable;
import org.neo4j.graphdb.Direction;
import org.springframework.data.neo4j.annotation.NodeEntity;
import org.springframework.data.neo4j.annotation.RelatedTo;

@NodeEntity
public class JobDetail extends AbstractEntity implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    private String description;
    private int quantity;
    private int cquantity;
    private int status; // 0: Chua kiem tra , 1: dang kiem tra, 2: hoan thanh, 3: ngung kiem tra, 4: huy
    @RelatedTo(type = "JOBDETAIL_JOB", direction = Direction.OUTGOING)
    protected Job job;
    @RelatedTo(type = "JOBDETAIL_CHECKING", direction = Direction.OUTGOING)
    protected Checking checking;
    @RelatedTo(type = "RELCHECKING_JOBDETAIL", direction = Direction.INCOMING)
    private Iterable<RelChecking> relChecking;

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

    public int getCquantity() {
        return cquantity;
    }

    public void setCquantity(int cquantity) {
        this.cquantity = cquantity;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Job getJob() {
        return job;
    }

    public void setJob(Job job) {
        this.job = job;
    }

    public Checking getChecking() {
        return checking;
    }

    public void setChecking(Checking checking) {
        this.checking = checking;
    }

    public Iterable<RelChecking> getRelChecking() {
        return relChecking;
    }

    public void setRelChecking(Iterable<RelChecking> relChecking) {
        this.relChecking = relChecking;
    }

}
