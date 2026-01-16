package com.supnum.supnum_api.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.supnum.supnum_api.model.Server;
import com.supnum.supnum_api.repository.ServerRepository;
import com.supnum.supnum_api.service.ServerService;

@Service
public class ServerServiceImpl implements ServerService {

    @Autowired
    private ServerRepository repo;

    @Override
    public Server create(Server server) {
        server.setStatus(false);
        return repo.save(server);
    }

    @Override
    public List<Server> getAll() {
        return repo.findAll();
    }

    @Override
    public Server rename(Long id, String newName) {
        Server s = repo.findById(id).orElseThrow();
        s.setName(newName);
        return repo.save(s);
    }

    @Override
    public boolean getStatus(Long id) {
        return repo.findById(id).orElseThrow().getStatus();
    }

    @Override
    public Server start(Long id) {
        Server s = repo.findById(id).orElseThrow();
        s.setStatus(true);
        return repo.save(s);
    }

    @Override
    public Server stop(Long id) {
        Server s = repo.findById(id).orElseThrow();
        s.setStatus(false);
        return repo.save(s);
    }

    @Override
    public void delete(Long id) {
        Server s = repo.findById(id).orElseThrow();
        if (s.getStatus())
            throw new RuntimeException("Impossible de supprimer un serveur en cours de fonctionnement !");
        repo.delete(s);
    }
}
