package com.felix.domain;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;

@NodeEntity
public class Materials extends AbstractEntity implements Serializable {
    // vat tu nguyen phu lieu
    private static final long serialVersionUID = 1L;
    @NotNull
    @Indexed
    private String code;
    private String name;
    private String description;
    private int position;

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

}
