package com.felix.domain;

import org.springframework.data.neo4j.annotation.RelatedTo;

public abstract class TrackingEntity extends AbstractEntity {

    @RelatedTo(type = "CREATED_BY")
    protected User createdBy;
    @RelatedTo(type = "DELETED_BY")
    protected User deletedBy;
    @RelatedTo(type = "MODIFIED_BY")
    protected User modifiedBy;

    public User getDeletedBy() {
        return deletedBy;
    }

    public void setDeletedBy(User deletedBy) {
        this.deletedBy = deletedBy;
    }

    public User getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(User modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }

}
