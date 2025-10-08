package com.example.demo.Controller;

import com.example.demo.Model.Cliente;
import com.example.demo.Model.Conto;
import com.example.demo.Service.ContoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/conti")
public class ContoController {

    @Autowired
    private ContoService contoService;

    @GetMapping
    public List<Conto> getAllConti() {
        return contoService.getAllConti();
    }

    @GetMapping("/{id}")
    public Optional<Conto> getContoById(@PathVariable Integer id) {
        return contoService.getContoById(id);
    }

    @PostMapping
    public Conto openConto(@RequestBody Conto conto) {
        return contoService.openConto(conto);
    }

    @PutMapping("/{id}")
    public Conto updateConto(@PathVariable Integer id, @RequestBody Conto conto) {
        return contoService.updateConto(id, conto);
    }

    @DeleteMapping("/{id}")
    public void closeConto(@PathVariable Integer id) {
        contoService.closeConto(id);
    }

    @GetMapping("/{id}/cliente")
    public Cliente getClienteByContoId(@PathVariable Integer id) {
        return contoService.getClienteByContoId(id);
    }
}
