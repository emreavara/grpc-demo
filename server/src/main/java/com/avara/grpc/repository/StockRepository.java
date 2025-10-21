package com.avara.grpc.repository;

import com.avara.grpc.entity.StockEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockRepository extends JpaRepository<StockEntity, Long> {

  StockEntity findBySymbol(String symbol);}
