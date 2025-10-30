package empresaSpring.controllers;

import empresaSpring.entities.Setor;
import empresaSpring.services.SetorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class SetorController {

private SetorService setorService;

    @GetMapping
    public ResponseEntity<List<Setor>> findAll(){
        List<Setor> list = setorService.findAll();
        return ResponseEntity.ok().body(list);
    }

    @PostMapping
    public ResponseEntity<Setor> insert(@RequestBody Setor obj){
        obj = setorService.insert(obj);
        return ResponseEntity.ok().body(obj);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Setor> update(@PathVariable Long id, @RequestBody Setor obj){
        obj = setorService.update(id, obj);
        return ResponseEntity.ok().body(obj);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        setorService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
}
