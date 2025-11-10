package com.example.demoapp.entity;

import java.io.Serializable;

// Класс PersonPK необходим для поддержки составного первичного ключа
public class PersonPK implements Serializable {
    private String name;
    private String surname;
    private Integer age;

    public PersonPK(Integer age, String surname, String name) {
        this.age = age;
        this.surname = surname;
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getSurname() {
        return surname;
    }

    public Integer getAge() {
        return age;
    }

    public String getName() {
        return name;
    }
}
