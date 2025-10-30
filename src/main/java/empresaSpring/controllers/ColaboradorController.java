package empresaSpring.controllers;

import empresaSpring.entities.Colaborador;
import empresaSpring.services.ColaboradorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public class ColaboradorController {

private ColaboradorService colaboradorService;

    @GetMapping
    public ResponseEntity<List<Colaborador>> findAll(){
        List<Colaborador> list = colaboradorService.findAll();
        return ResponseEntity.ok().body(list);
    }
    
    @PostMapping
    public ResponseEntity<Colaborador> insert(@RequestBody Colaborador obj){
        obj = colaboradorService.insert(obj);
        return ResponseEntity.ok().body(obj);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<Colaborador> update(@PathVariable Long id, @RequestBody Colaborador obj){
        obj = colaboradorService.update(id, obj);
        return ResponseEntity.ok().body(obj);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        colaboradorService.delete(id);
        return ResponseEntity.noContent().build();
    }
    
}
