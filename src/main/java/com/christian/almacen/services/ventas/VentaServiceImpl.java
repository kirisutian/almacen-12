package com.christian.almacen.services.ventas;

import com.christian.almacen.dto.ventas.VentaRequest;
import com.christian.almacen.dto.ventas.VentaResponse;
import com.christian.almacen.repositories.VentaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;

    @Override
    public List<VentaResponse> listar() {
        return List.of();
    }

    @Override
    public VentaResponse obtenerPorIdActiva(Long id) {
        return null;
    }

    @Override
    public VentaResponse registrar(VentaRequest request) {
        return null;
    }

    @Override
    public void cancelar(Long id) {

    }
}
