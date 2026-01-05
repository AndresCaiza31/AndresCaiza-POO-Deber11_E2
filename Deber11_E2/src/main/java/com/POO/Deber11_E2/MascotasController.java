package com.POO.Deber11_E2;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/mascotas")
public class MascotasController {
    private List<Mascotas> mascotas = new ArrayList<>();

    @GetMapping
    public ResponseEntity<List<Mascotas>> obtenerTodas() {
        return new ResponseEntity<>(mascotas, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Mascotas> obtenerPorId(@PathVariable Long id) {
        return mascotas.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .map(mascota -> new ResponseEntity<>(mascota, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/menores")
    public ResponseEntity<List<Mascotas>> obtenerMenores(@RequestParam int edad) {
        LocalDate hoy = LocalDate.now();
        List<Mascotas> filtradas = mascotas.stream()
                .filter(m -> Period.between(m.getFechaNacimiento(), hoy).getYears() < edad)
                .collect(Collectors.toList());

        return new ResponseEntity<>(filtradas, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Mascotas> registrar(@RequestBody Mascotas mascota) {
        mascotas.add(mascota);
        return new ResponseEntity<>(mascota, HttpStatus.CREATED);
    }
}