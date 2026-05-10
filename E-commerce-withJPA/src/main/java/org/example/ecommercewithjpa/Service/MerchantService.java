package org.example.ecommercewithjpa.Service;
import lombok.RequiredArgsConstructor;
import org.example.ecommercewithjpa.Model.MerchantModel;
import org.example.ecommercewithjpa.Repository.MerchantRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantService {
    private final MerchantRepository merchantRepository;

    public List<MerchantModel> getAllMerchants(){
        return merchantRepository.findAll();
    }

    public void addMerchant(MerchantModel merchantModel){
        merchantRepository.save(merchantModel);
    }

    public Boolean updateMerchant(Integer id, MerchantModel merchantModel){
        MerchantModel oldMerchant = merchantRepository.getById(id);

        if(oldMerchant == null){
            return false;
        }

        oldMerchant.setName(merchantModel.getName());
        merchantRepository.save(oldMerchant);
        return true;
    }

    public Boolean deleteMerchant(Integer id){
        MerchantModel target = merchantRepository.getById(id);

        if(target==null){
            return false;
        }
        merchantRepository.delete(target);
        return true;
    }
}
