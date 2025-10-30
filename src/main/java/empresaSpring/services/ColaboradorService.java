package empresaSpring.services;

import empresaSpring.entities.Colaborador;
import empresaSpring.repositories.ColaboradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ColaboradorService {

    @Autowired
    private ColaboradorRepository colaboradorRepository;

    public List<Colaborador> findAll() {
        return colaboradorRepository.findAll();
    }

    public Colaborador insert(Colaborador obj){
        return colaboradorRepository.save(obj);
    }

    public Colaborador update(Long id, Colaborador obj){
        Colaborador entity = colaboradorRepository.getReferenceById(id);
        updateData(entity, obj);
        return colaboradorRepository.save(entity);
    }

    private void updateData(Colaborador entity, Colaborador obj){
        entity.setId(obj.getId());
        entity.setnome(obj.getnome());
        entity.setCPF(obj.getCPF());
        entity.setDataNascimento(obj.getDataNascimento());
    }

    public void delete(Long id){
        colaboradorRepository.deleteById(id);
    }

}
