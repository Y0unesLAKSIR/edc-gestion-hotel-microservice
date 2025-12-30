package org.example.service;

import org.example.dto.ClientRequest;
import org.example.dto.ClientResponse;

import java.util.List;

public interface ClientService {
    List<ClientResponse> getAllClients();
    ClientResponse getClientById(Long id);
    ClientResponse createClient(ClientRequest clientRequest);
    ClientResponse updateClient(Long id, ClientRequest clientRequest);
    void deleteClient(Long id);
}
