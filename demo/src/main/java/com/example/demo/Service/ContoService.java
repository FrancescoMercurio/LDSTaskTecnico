package com.example.demo.Service;

import com.example.demo.Model.Cliente;
import com.example.demo.Model.Conto;
import com.example.demo.Repository.ContoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class ContoService {

    @Autowired
    private ContoRepository contoRepository;

    @Autowired
    private RestTemplate restTemplate;

    private final String CLIENTI_SERVICE_URL = "http://localhost:8081/api/clienti/"; // URL del microservizio Clienti

    public List<Conto> getAllConti() {
        return contoRepository.findAll();
    }

    public Optional<Conto> getContoById(Integer id) {
        return contoRepository.findById(id);
    }

    public Conto openConto(Conto conto) {
        return contoRepository.save(conto);
    }

    public Conto updateConto(Integer id, Conto conto) {
        if (contoRepository.existsById(id)) {
            conto.setId(id);
            return contoRepository.save(conto);
        }
        return null;
    }

    public void closeConto(Integer id) {
        contoRepository.deleteById(id);
    }

    public Cliente getClienteByContoId(Integer contoId) {
        // Recupera il cliente associato al conto tramite RestTemplate
        Optional<Conto> conto = contoRepository.findById(contoId);
        if (conto.isPresent()) {
            Integer clienteId = conto.get().getClienteId();
            return restTemplate.getForObject(CLIENTI_SERVICE_URL + clienteId, Cliente.class);
        }
        return null;
    }
}
