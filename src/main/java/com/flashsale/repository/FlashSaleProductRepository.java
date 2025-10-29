package com.flashsale.repository;

import com.flashsale.model.FlashSaleProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FlashSaleProductRepository extends JpaRepository<FlashSaleProduct, Integer> {
    List<FlashSaleProduct> findByFlashSaleSaleId(int saleId);
}