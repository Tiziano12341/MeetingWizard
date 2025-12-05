package de.training;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TierService {

    @Autowired
    public final TierRepository tierRepository;

    public TierService(TierRepository tierRepository) {
        this.tierRepository = tierRepository;
    }

    public void saveInDatabase(TierDto tierDto) {
        TierEntity tierEntity = dtoToEntity(tierDto);
        tierRepository.save(tierEntity);
    }

    public TierDto entityToDto(TierEntity tierEntity){
        TierDto tierDto = new TierDto();
        tierDto.setId(tierEntity.getId());
        tierDto.setTiername(tierEntity.getTiername());
        tierDto.setTieralter(tierEntity.getTieralter());
        tierDto.setKrankheit(tierEntity.getKrankheit());
        tierDto.setRasse(tierEntity.getRasse());

        return tierDto;
    }

    public TierEntity dtoToEntity(TierDto tierDto){
        TierEntity tierEntity = new TierEntity();
        tierEntity.setId(tierDto.getId());
        tierEntity.setTiername(tierDto.getTiername());
        tierEntity.setTieralter(tierDto.getTieralter());
        tierEntity.setKrankheit(tierDto.getKrankheit());
        tierEntity.setRasse(tierDto.getRasse());

        return tierEntity;
    }
}
