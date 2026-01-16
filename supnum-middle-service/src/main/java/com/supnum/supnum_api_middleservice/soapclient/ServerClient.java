package com.supnum.supnum_api_middleservice.soapclient;

import com.supnum.supnum_api.server.*;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;

public class ServerClient extends WebServiceGatewaySupport {

    public CreateServerResponse createServer(String name, String ipAddress) {
        CreateServerRequest request = new CreateServerRequest();
        request.setName(name);
        request.setIpAddress(ipAddress);
        return (CreateServerResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, new SoapActionCallback("http://www.supnum.com/supnum_api/server/createServer"));
    }

    public ListServersResponse listServers() {
        ListServersRequest request = new ListServersRequest();
        return (ListServersResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, new SoapActionCallback("http://www.supnum.com/supnum_api/server/listServers"));
    }

    public GetServerStatusResponse getServerStatus(Long id) {
        GetServerStatusRequest request = new GetServerStatusRequest();
        request.setId(id);
        return (GetServerStatusResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, new SoapActionCallback("http://www.supnum.com/supnum_api/server/getServerStatus"));
    }

    public StartServerResponse startServer(Long id) {
        StartServerRequest request = new StartServerRequest();
        request.setId(id);
        return (StartServerResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, new SoapActionCallback("http://www.supnum.com/supnum_api/server/startServer"));
    }

    public StopServerResponse stopServer(Long id) {
        StopServerRequest request = new StopServerRequest();
        request.setId(id);
        return (StopServerResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, new SoapActionCallback("http://www.supnum.com/supnum_api/server/stopServer"));
    }

    public RenameServerResponse renameServer(Long id, String newName) {
        RenameServerRequest request = new RenameServerRequest();
        request.setId(id);
        request.setNewName(newName);
        return (RenameServerResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, new SoapActionCallback("http://www.supnum.com/supnum_api/server/renameServer"));
    }

    public DeleteServerResponse deleteServer(Long id) {
        DeleteServerRequest request = new DeleteServerRequest();
        request.setId(id);
        return (DeleteServerResponse) getWebServiceTemplate()
                .marshalSendAndReceive(request, new SoapActionCallback("http://www.supnum.com/supnum_api/server/deleteServer"));
    }
}
