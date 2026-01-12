
package com.demo.cuenta.controller;

import com.demo.cuenta.entity.Cuenta;
import com.demo.cuenta.repository.CuentaRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuentas")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaRepository repository;

    @PostMapping
    public Cuenta crear(@Valid @RequestBody Cuenta cuenta) {
        return repository.save(cuenta);
    }

    @GetMapping("/cliente/{clienteId}")
    public List<Cuenta> porCliente(@PathVariable Long clienteId) {
        return repository.findByClienteId(clienteId);
    }
}
