package com.exa.idk.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class VocUser {
    @Id
    private int id;
    private String name;
    private Long phone ;

    public VocUser() {
    }

    public VocUser(int id, String name, Long phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public Long getPhone() {
        return phone;
    }

    public void setPhone(Long phone) {
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
