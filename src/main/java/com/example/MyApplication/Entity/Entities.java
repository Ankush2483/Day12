package com.example.MyApplication.Entity;
import jakarta.persistence.*;
import lombok.*;
@Data
@Getter
@Setter
public class Entities {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String address;
    private String email;



}

