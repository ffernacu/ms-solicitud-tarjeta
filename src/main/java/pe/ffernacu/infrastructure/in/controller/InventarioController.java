package pe.ffernacu.infrastructure.in.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.ffernacu.domain.dto.SolicitudTarjetaDTO;

@RestController
@RequestMapping("api/v1/inventario")
public class InventarioController {

    @PostMapping
    public ResponseEntity<String> registrarSolicitudTarjeta(@RequestBody @Valid SolicitudTarjetaDTO request){
        return ResponseEntity.ok("registrado");
    }
}
