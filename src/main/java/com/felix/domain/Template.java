package com.felix.domain;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import org.neo4j.graphdb.Direction;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;
import org.springframework.data.neo4j.annotation.RelatedTo;

@NodeEntity
public class Template extends AbstractEntity implements Serializable {
    // template checking (hoat dong kiem tra)
    private static final long serialVersionUID = 1L;
    @NotNull
    @Indexed(unique = true)
    private String code;
    private String name;
    private String description;
    private int position;
    @RelatedTo(type = "TEMPLATE_PRODUCTCODE", direction = Direction.OUTGOING)
    protected ProductCode productCode;
    @RelatedTo(type = "TEMPLATE_CATEGORY", direction = Direction.OUTGOING)
    protected Category category;
    @RelatedTo(type = "RELTEMPLATE_TEMPLATE", direction = Direction.INCOMING)
    private Iterable<RelTemplate> relTemplate;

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

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public ProductCode getProductCode() {
        return productCode;
    }

    public void setProductCode(ProductCode productCode) {
        this.productCode = productCode;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Iterable<RelTemplate> getRelTemplate() {
        return relTemplate;
    }

    public void setRelTemplate(Iterable<RelTemplate> relTemplate) {
        this.relTemplate = relTemplate;
    }

}
