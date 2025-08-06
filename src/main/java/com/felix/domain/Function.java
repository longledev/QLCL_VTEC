package com.felix.domain;

import java.io.Serializable;
import javax.validation.constraints.NotNull;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.springframework.data.neo4j.annotation.Indexed;
import org.springframework.data.neo4j.annotation.NodeEntity;

@NodeEntity
public class Function extends AbstractEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotNull
    @Indexed(unique = true)
    private String code;
    private String name;

    public Function() {
    }

    public Function(String code, String name) {
        this.code = code;
        this.name = name;
    }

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

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Function)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        Function other = (Function) obj;
        return new EqualsBuilder().
                append(getId(), other.getId()).
                append(code, other.code).
                append(name, other.name).
                isEquals();
    }

    public boolean isFetched() {
        return this.name != null;
    }

}
