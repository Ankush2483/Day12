package com.example.MyApplication.Controller;
import com.example.MyApplication.Entity.Entities;
import org.springframework.web.bind.annotation.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/starts")
public class EntitiesController {

    private Map<Long,Entities> myEntities = new HashMap<>();//its a table and here store our entries

    @GetMapping
    public List<Entities>getAll(){
        return new ArrayList<>(myEntities.values());
    }

    @PostMapping
    public Boolean createEntry(@RequestBody Entities myEntry){
        myEntities.put(myEntry.getId(),myEntry);
        return true;

    }
}
