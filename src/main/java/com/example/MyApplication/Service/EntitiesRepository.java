package com.example.MyApplication.Service;

import com.example.MyApplication.Entity.Entities;

import java.util.List;

public interface EntitiesRepository {
    List<Entities>findMyEntities();
    Entities findById(Long id);

}
