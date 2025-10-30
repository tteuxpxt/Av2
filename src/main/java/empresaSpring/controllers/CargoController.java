package empresaSpring.controllers;

import empresaSpring.entities.Cargo;
import empresaSpring.services.CargoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class CargoController {

private CargoService cargoService;

    @GetMapping
    public ResponseEntity<List<Cargo>> findAll(){
        List<Cargo> list = cargoService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @PostMapping
    public ResponseEntity<Cargo> insert(@RequestBody Cargo obj){
        obj = cargoService.insert(obj);
        return ResponseEntity.ok().body(obj);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Cargo> update(@PathVariable Long id, @RequestBody Cargo obj){
        obj = cargoService.update(id, obj);
        return ResponseEntity.ok().body(obj);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        cargoService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
}
