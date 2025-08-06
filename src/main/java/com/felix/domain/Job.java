package com.felix.domain;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import org.neo4j.graphdb.Direction;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;
import org.springframework.data.neo4j.annotation.RelatedTo;

@NodeEntity
public class Job extends AbstractEntity implements Serializable {
    // cong viec
    private static final long serialVersionUID = 1L;
    @NotNull
    @Indexed(unique = true)
    private String code;
    @Indexed
    private String orderCode; // ma don hang
    private String description;
    private int quantity; // so luong phan bo
    private int cquantity; // so luong hoan thanh
    @RelatedTo(type = "JOB_CUSTOMER", direction = Direction.OUTGOING)
    protected Customer customer;
    @RelatedTo(type = "JOB_PRODUCTCODE", direction = Direction.OUTGOING)
    protected ProductCode productCode;
    @RelatedTo(type = "JOB_FACTORY", direction = Direction.OUTGOING)
    protected Factory factory;
    @RelatedTo(type = "JOB_USER", direction = Direction.OUTGOING)
    protected User user;
    @RelatedTo(type = "JOBDETAIL_JOB", direction = Direction.INCOMING)
    private Iterable<JobDetail> jobDetail;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public int getCquantity() {
        return cquantity;
    }

    public void setCquantity(int cquantity) {
        this.cquantity = cquantity;
    }

    public String getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(String orderCode) {
        this.orderCode = orderCode;
    }

    public ProductCode getProductCode() {
        return productCode;
    }

    public void setProductCode(ProductCode productCode) {
        this.productCode = productCode;
    }

    public Factory getFactory() {
        return factory;
    }

    public void setFactory(Factory factory) {
        this.factory = factory;
    }

    public Iterable<JobDetail> getJobDetail() {
        return jobDetail;
    }

    public void setJobDetail(Iterable<JobDetail> jobDetail) {
        this.jobDetail = jobDetail;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

}
