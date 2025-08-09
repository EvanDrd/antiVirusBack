package com.example.models;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class Antivirus extends PanacheEntity {
    public String name;
    public double price;
    public String description; // Une courte description de l'antivirus
    public String features; // Une liste de fonctionnalités sous forme de texte
}

