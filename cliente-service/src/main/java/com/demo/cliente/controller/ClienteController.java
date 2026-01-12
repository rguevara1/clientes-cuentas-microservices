
package com.demo.cliente.controller;

import com.demo.cliente.entity.Cliente;
import com.demo.cliente.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService service;
    private final RestTemplate restTemplate;

    @GetMapping
    public Page<Cliente> listar(Pageable pageable) {
        return service.listar(pageable);
    }

    @PostMapping
    public Cliente crear(@Valid @RequestBody Cliente cliente) {
        return service.crear(cliente);
    }

    @GetMapping("/{id}/cuentas")
    public Object cuentas(@PathVariable Long id) {
        return restTemplate.getForObject(
                "http://cuenta-service:8080/cuentas/cliente/" + id,
                Object.class
        );
    }
}
