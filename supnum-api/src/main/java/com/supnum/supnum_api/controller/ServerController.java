package com.supnum.supnum_api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.supnum.supnum_api.model.Server;
import com.supnum.supnum_api.service.ServerService;

@RestController
@RequestMapping("/api/servers")
public class ServerController {

    @Autowired
    private ServerService service;

    @PostMapping("/create")
    public Server create(@RequestBody Server server){
        return service.create(server);
    }

    @GetMapping
    public List<Server> getAll(){
        return service.getAll();
    }

    @PutMapping("/rename/{id}")
    public Server rename(@PathVariable Long id, @RequestParam String name){
        return service.rename(id, name);
    }

    @GetMapping("/status/{id}")
    public boolean getStatus(@PathVariable Long id){
        return service.getStatus(id);
    }

    @PutMapping("/start/{id}")
    public Server start(@PathVariable Long id){
        return service.start(id);
    }

    @PutMapping("/stop/{id}")
    public Server stop(@PathVariable Long id){
        return service.stop(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id){
        service.delete(id);
        return "Serveur supprimé";
    }
}
