package empresaSpring.services;

import empresaSpring.entities.Setor;
import empresaSpring.repositories.SetorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SetorService {

    @Autowired
    private SetorRepository setorRepository;

    public List<Setor> findAll() {
        return setorRepository.findAll();
    }

    public Setor insert(Setor obj){
        return setorRepository.save(obj);
    }

    public Setor update(Long id, Setor obj){
        Setor entity = setorRepository.getReferenceById(id);
        updateData(entity, obj);
        return setorRepository.save(entity);
    }

    private void updateData(Setor entity, Setor obj){
        entity.setId(obj.getId());
        entity.setNome(obj.getNome());
    }

    public void delete(Long id){
        setorRepository.deleteById(id);
    }

}
