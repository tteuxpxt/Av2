package empresaSpring.services;

import empresaSpring.entities.Cargo;
import empresaSpring.repositories.CargoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CargoService {

    @Autowired
    private CargoRepository cargoRepository;

    public List<Cargo>findAll()
    {return cargoRepository.findAll();
    }

    public Cargo insert(Cargo obj){
        return cargoRepository.save(obj);
    }

    public Cargo update(Long id, Cargo obj){
        Cargo entity = cargoRepository.getReferenceById(id);
        updateData(entity, obj);
        return cargoRepository.save(entity);
    }

    private void updateData(Cargo entity, Cargo obj){
        entity.setId(obj.getId());
        entity.setnome(obj.getnome());
        entity.setFuncao(obj.getFuncao());
    }

    public void delete(Long id){
        cargoRepository.deleteById(id);
    }
}
