package com.supnum.supnum_api_middleservice.controller;

import com.supnum.supnum_api.server.Server;
import com.supnum.supnum_api_middleservice.soapclient.ServerClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/middle/servers")
@Tag(name = "Middle Service - Server Management", description = "API for managing servers via a SOAP backend")
public class ServerMiddleServiceController {

    @Autowired
    private ServerClient soapClient;

    private com.supnum.supnum_api_middleservice.model.Server mapSoapServerToRestServer(Server soapServer) {
        com.supnum.supnum_api_middleservice.model.Server restServer = new com.supnum.supnum_api_middleservice.model.Server();
        restServer.setId(soapServer.getId());
        restServer.setName(soapServer.getName());
        restServer.setIpAddress(soapServer.getIpAddress());
        restServer.setStatus(soapServer.isStatus());
        return restServer;
    }

    @Operation(summary = "Create a new server")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input")
    })
    @PostMapping
    public ResponseEntity<com.supnum.supnum_api_middleservice.model.Server> createServer(@RequestBody com.supnum.supnum_api_middleservice.model.Server server) {
        Server createdSoapServer = soapClient.createServer(server.getName(), server.getIpAddress()).getServer();
        return ResponseEntity.ok(mapSoapServerToRestServer(createdSoapServer));
    }

    @Operation(summary = "List all servers")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "List of servers retrieved"),
            @ApiResponse(responseCode = "204", description = "No servers found")
    })
    @GetMapping
    public ResponseEntity<List<com.supnum.supnum_api_middleservice.model.Server>> listServers() {
        List<Server> soapServers = soapClient.listServers().getServer();
        if (soapServers == null || soapServers.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        List<com.supnum.supnum_api_middleservice.model.Server> restServers = soapServers.stream()
                .map(this::mapSoapServerToRestServer)
                .collect(Collectors.toList());
        return ResponseEntity.ok(restServers);
    }

    @Operation(summary = "Get server status by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server status retrieved"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @GetMapping("/status/{id}")
    public ResponseEntity<Boolean> getServerStatus(@PathVariable Long id) {
        boolean status = soapClient.getServerStatus(id).isStatus();
        return ResponseEntity.ok(status);
    }

    @Operation(summary = "Start a server by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server started successfully"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @PutMapping("/start/{id}")
    public ResponseEntity<com.supnum.supnum_api_middleservice.model.Server> startServer(@PathVariable Long id) {
        Server startedSoapServer = soapClient.startServer(id).getServer();
        return ResponseEntity.ok(mapSoapServerToRestServer(startedSoapServer));
    }

    @Operation(summary = "Stop a server by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server stopped successfully"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @PutMapping("/stop/{id}")
    public ResponseEntity<com.supnum.supnum_api_middleservice.model.Server> stopServer(@PathVariable Long id) {
        Server stoppedSoapServer = soapClient.stopServer(id).getServer();
        return ResponseEntity.ok(mapSoapServerToRestServer(stoppedSoapServer));
    }

    @Operation(summary = "Rename a server by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server renamed successfully"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @PutMapping("/rename/{id}")
    public ResponseEntity<com.supnum.supnum_api_middleservice.model.Server> renameServer(@PathVariable Long id, @RequestParam String newName) {
        Server renamedSoapServer = soapClient.renameServer(id, newName).getServer();
        return ResponseEntity.ok(mapSoapServerToRestServer(renamedSoapServer));
    }

    @Operation(summary = "Delete a server by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Server deleted successfully"),
            @ApiResponse(responseCode = "400", description = "Cannot delete running server"),
            @ApiResponse(responseCode = "404", description = "Server not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteServer(@PathVariable Long id) {
        try {
            String message = soapClient.deleteServer(id).getMessage();
            return ResponseEntity.ok(message);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
