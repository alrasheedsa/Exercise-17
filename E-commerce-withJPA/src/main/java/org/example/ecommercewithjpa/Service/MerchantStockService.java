package org.example.ecommercewithjpa.Service;
import lombok.RequiredArgsConstructor;
import org.example.ecommercewithjpa.Model.MerchantStockModel;
import org.example.ecommercewithjpa.Repository.MerchantStockRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    public List<MerchantStockModel> getAllMerchantStock() {
        return merchantStockRepository.findAll();
    }

    public void addMerchantStock(MerchantStockModel stockModel) {
        merchantStockRepository.save(stockModel);
    }

    public Boolean updateMerchantStock(Integer id, MerchantStockModel merchantStockModel){
        MerchantStockModel oldMerchantStock = merchantStockRepository.getById(id);

        if(oldMerchantStock == null){
            return false;
        }
        oldMerchantStock.setProductId(merchantStockModel.getProductId());
        oldMerchantStock.setMerchantId(merchantStockModel.getMerchantId());
        oldMerchantStock.setStock(merchantStockModel.getStock());

        merchantStockRepository.save(oldMerchantStock);
        return true;
    }
    public Boolean deleteMerchantStock(Integer id) {
        MerchantStockModel targetStock = merchantStockRepository.getById(id);

        if (targetStock == null) {
            return false;
        }

        merchantStockRepository.delete(targetStock);
        return true;
    }
    public Boolean addStock(Integer productId, Integer merchantId, Integer amount) {
        List<MerchantStockModel> stocks = merchantStockRepository.findAll();

        for (MerchantStockModel s : stocks) {
            if (s.getProductId().equals(productId) && s.getMerchantId().equals(merchantId)) {
                s.setStock(s.getStock() + amount);
                merchantStockRepository.save(s);
                return true;
            }
        }return false;
    }



    // 1. Low Stock
    public List<MerchantStockModel> lowStock(Integer limit) {
        List<MerchantStockModel> stocks = merchantStockRepository.findAll();
        List<MerchantStockModel> list = new ArrayList<>();

        for (MerchantStockModel s : stocks) {
            if (s.getStock() <= limit) {
                list.add(s);
            }
        }return list;
    }

    // 2. Merchant Products
    public List<Integer> merchantProducts(Integer merchantId) {
        List<MerchantStockModel> stocks = merchantStockRepository.findAll();
        List<Integer> list = new ArrayList<>();

        for (MerchantStockModel s : stocks) {
            if (s.getMerchantId().equals(merchantId)) {
                list.add(s.getProductId());
            }
        }return list;
    }
}
