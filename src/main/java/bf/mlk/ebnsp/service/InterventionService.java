package bf.mlk.ebnsp.service;


import bf.mlk.ebnsp.model.Intervention;
import bf.mlk.ebnsp.repository.InterventionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterventionService {

    @Autowired
    private InterventionRepository interventionRepository;

    public List<Intervention> findAll() {
        return interventionRepository.findAll();
    }
}
