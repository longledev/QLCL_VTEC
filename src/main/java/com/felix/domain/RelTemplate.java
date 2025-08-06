package com.felix.domain;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import org.neo4j.graphdb.Direction;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;
import org.springframework.data.neo4j.annotation.RelatedTo;

@NodeEntity
public class RelTemplate extends AbstractEntity implements Serializable {
    
    private static final long serialVersionUID = 1L;
    @NotNull
    @Indexed(unique = true)
    private String code;
    private String name;
    private String description;
    private int position;
    @RelatedTo(type = "RELTEMPLATE_CHECKING", direction = Direction.OUTGOING)
    protected Checking checking;
    @RelatedTo(type = "RELTEMPLATE_TEMPLATE", direction = Direction.OUTGOING)
    protected Template template;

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

    public Checking getChecking() {
        return checking;
    }

    public void setChecking(Checking checking) {
        this.checking = checking;
    }

    public Template getTemplate() {
        return template;
    }

    public void setTemplate(Template template) {
        this.template = template;
    }

    

}
