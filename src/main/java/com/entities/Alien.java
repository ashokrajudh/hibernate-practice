package com.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Collection;

@Entity
public class Alien {

    @Id
    private int aid;
    private String aname;

    @OneToMany(mappedBy = "alien", cascade = CascadeType.ALL, fetch= FetchType.EAGER)
    private Collection<Phones> phones = new ArrayList<>();

    public Collection<Phones> getPhones() {
        return phones;
    }

    public void setPhones(Collection<Phones> phones) {
        this.phones = phones;
    }

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }




}
