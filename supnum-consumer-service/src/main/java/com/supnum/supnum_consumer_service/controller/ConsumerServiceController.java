package com.supnum.supnum_consumer_service.controller;

import com.supnum.supnum_consumer_service.model.Server;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/api/consumer/servers")
@Tag(name = "Consumer Service - Server Operations", description = "Consumes REST endpoints from the middle-service")
public class ConsumerServiceController {

    private final String MIDDLE_SERVICE_BASE_URL = "http://localhost:8082/api/middle/servers";

    @Autowired
    private RestTemplate restTemplate;

    @Operation(summary = "Create a server via middle-service")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server created"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<Server> createServer(@RequestBody Server server) {
        Server createdServer = restTemplate.postForObject(MIDDLE_SERVICE_BASE_URL, server, Server.class);
        return ResponseEntity.ok(createdServer);
    }

    @Operation(summary = "List all servers via middle-service")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of servers"),
            @ApiResponse(responseCode = "204", description = "No servers")
    })
    @GetMapping
    public ResponseEntity<List<Server>> listServers() {
        Server[] servers = restTemplate.getForObject(MIDDLE_SERVICE_BASE_URL, Server[].class);
        if (servers == null || servers.length == 0) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(Arrays.asList(servers));
    }

    @Operation(summary = "Get server status via middle-service")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server status retrieved"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @GetMapping("/status/{id}")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        Boolean status = restTemplate.getForObject(MIDDLE_SERVICE_BASE_URL + "/status/{id}", Boolean.class, id);
        return ResponseEntity.ok(status);
    }

    @Operation(summary = "Start a server via middle-service")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server started"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @PutMapping("/start/{id}")
    public ResponseEntity<Server> startServer(@PathVariable Long id) {
        restTemplate.put(MIDDLE_SERVICE_BASE_URL + "/start/{id}", null, id);
        return ResponseEntity.ok(Objects.requireNonNull(restTemplate.getForObject(MIDDLE_SERVICE_BASE_URL + "/{id}", Server.class, id)));
    }

    @Operation(summary = "Stop a server via middle-service")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server stopped"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @PutMapping("/stop/{id}")
    public ResponseEntity<Server> stopServer(@PathVariable Long id) {
        restTemplate.put(MIDDLE_SERVICE_BASE_URL + "/stop/{id}", null, id);
        return ResponseEntity.ok(Objects.requireNonNull(restTemplate.getForObject(MIDDLE_SERVICE_BASE_URL + "/{id}", Server.class, id)));
    }

    @Operation(summary = "Rename a server via middle-service")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server renamed"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @PutMapping("/rename/{id}")
    public ResponseEntity<Server> renameServer(@PathVariable Long id, @RequestParam String newName) {
        restTemplate.put(MIDDLE_SERVICE_BASE_URL + "/rename/{id}?newName=" + newName, null, id);
        return ResponseEntity.ok(Objects.requireNonNull(restTemplate.getForObject(MIDDLE_SERVICE_BASE_URL + "/{id}", Server.class, id)));
    }

    @Operation(summary = "Delete a server via middle-service")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server deleted"),
            @ApiResponse(responseCode = "400", description = "Cannot delete running server"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteServer(@PathVariable Long id) {
        try {
            restTemplate.delete(MIDDLE_SERVICE_BASE_URL + "/{id}", id);
            return ResponseEntity.ok("Serveur supprimé via middle-service");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
