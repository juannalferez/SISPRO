package com.sispro.sispro.controller.inventario;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.sispro.sispro.model.inventario.Material;
import com.sispro.sispro.service.inventario.MaterialService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/materiales")
@RequiredArgsConstructor
public class MaterialController {

    private final MaterialService materialService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Material crear(@RequestBody Material material) {
        return materialService.crear(material);
    }

    @GetMapping
    public List<Material> listar() {
        return materialService.listar();
    }

    @GetMapping("/{id}")
    public Material obtener(@PathVariable Long id) {
        return materialService.obtener(id);
    }

    @PutMapping("/{id}")
    public Material actualizar(@PathVariable Long id, @RequestBody Material material) {
        return materialService.actualizar(id, material);
    }
}