package com.felix.domain;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import org.neo4j.graphdb.Direction;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;
import org.springframework.data.neo4j.annotation.RelatedTo;

@NodeEntity
public class RelDefect extends AbstractEntity implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @NotNull
    @Indexed(unique = true)
    private String code;
    private String name;
    private String description;
    private int quantity; // so luong loi
    @RelatedTo(type = "RELDEFECT_RELCHECKING", direction = Direction.OUTGOING)
    protected RelChecking relChecking;
    @RelatedTo(type = "RELDEFECT_DEFECTCATALOG", direction = Direction.OUTGOING)
    protected DefectCatalog defectCatalog;
    @RelatedTo(type = "RELDEFECT_USER", direction = Direction.OUTGOING)
    protected  User user;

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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public RelChecking getRelChecking() {
        return relChecking;
    }

    public void setRelChecking(RelChecking relChecking) {
        this.relChecking = relChecking;
    }

    public DefectCatalog getDefectCatalog() {
        return defectCatalog;
    }

    public void setDefectCatalog(DefectCatalog defectCatalog) {
        this.defectCatalog = defectCatalog;
    }

}
