package com.example.demo.service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CodigoService {

    private Map<String, Integer> codigos = new ConcurrentHashMap<>();

    public void guardarCodigo(String email, int codigo) {
        codigos.put(email, codigo);
    }

    public boolean validarCodigo(String email, int codigoIngresado) {
        return codigos.containsKey(email) && codigos.get(email) == codigoIngresado;
    }

    public void eliminarCodigo(String email) {
        codigos.remove(email);
    }
}
