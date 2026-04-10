package com.ejemplo.demo.domain.service;

import com.ejemplo.demo.api.dto.PrestamoRequest;
import com.ejemplo.demo.api.dto.PrestamoResponse;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PrestamoService {

    public PrestamoResponse calcularPrestamo(PrestamoRequest request) {
        double p = request.monto().doubleValue();
        double r = request.tasaAnual().doubleValue() / 12 / 100;
        int n = request.meses();

        
        double cuota = (p * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
        
        BigDecimal cuotaMensual = BigDecimal.valueOf(cuota).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalPagar = cuotaMensual.multiply(BigDecimal.valueOf(n)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal interesTotal = totalPagar.subtract(request.monto()).setScale(2, RoundingMode.HALF_UP);

        return new PrestamoResponse(cuotaMensual, interesTotal, totalPagar);
    }
}