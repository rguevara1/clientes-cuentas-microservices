
package com.demo.cliente.service;

import com.demo.cliente.entity.Cliente;
import com.demo.cliente.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;

    public Page<Cliente> listar(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Cliente crear(Cliente cliente) {
        return repository.save(cliente);
    }
}
