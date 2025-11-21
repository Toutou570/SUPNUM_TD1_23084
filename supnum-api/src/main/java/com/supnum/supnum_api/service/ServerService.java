package com.supnum.supnum_api.service;

import java.util.List;
import com.supnum.supnum_api.model.Server;

public interface ServerService {
    Server create(Server server);
    List<Server> getAll();
    Server rename(Long id, String newName);
    boolean getStatus(Long id);
    Server start(Long id);
    Server stop(Long id);
    void delete(Long id);
}
