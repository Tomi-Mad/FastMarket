package com.fastmarket.payment_service.controller;

import com.fastmarket.payment_service.entity.Payment;
import com.fastmarket.payment_service.service.PaymentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(
        name = "Payment Controller",
        description = "Operaciones relacionadas con los pagos"
)

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @Operation(
            summary = "Guardar pago",
            description = "Registra un nuevo pago"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Pago registrado correctamente"
            )
    })
    @PostMapping
    public Payment guardar(
            @RequestBody Payment payment) {

        return service.guardar(payment);
    }

    @Operation(
            summary = "Listar pagos",
            description = "Obtiene todos los pagos registrados"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Pagos obtenidos correctamente"
            )
    })
    @GetMapping
    public List<Payment> listar() {

        return service.listar();
    }

    @GetMapping("/estado/{estado}")
    public List<Payment> buscarPorEstado(
            @PathVariable String estado) {

        return service.buscarPorEstado(
                estado
        );
    }

    @GetMapping("/{id}")
    public Payment obtenerPorId(
            @PathVariable Long id) {

        return service.obtenerPorId(id);
    }

    @PutMapping("/{id}")
    public Payment actualizar(
            @PathVariable Long id,
            @RequestBody Payment payment) {

        return service.actualizar(
                id,
                payment
        );
    }

    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        service.eliminar(id);
    }
}