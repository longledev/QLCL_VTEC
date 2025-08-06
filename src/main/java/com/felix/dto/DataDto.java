/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.felix.dto;

/**
 *
 * @author Phuc
 */
public class DataDto {
    private Long id;
    private String code;
        
    private String name;
    private int count;

    public DataDto() {
    }

    public DataDto(Long id, String code, String name) {
        this.id = id;
        this.code = code;
        this.name = name;
    }
    public DataDto(Long id, String code, String name, int count) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.count = count;
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
    
}
