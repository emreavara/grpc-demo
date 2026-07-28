package com.avara.grpc.service;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import com.avara.stocktrading.StockTradingServiceGrpc.StockTradingServiceBlockingStub;
import com.avara.stocktrading.StockRequest;
import com.avara.stocktrading.StockResponse;
@Service
public class StockClientService {

  @GrpcClient("stock-service")
  private StockTradingServiceBlockingStub stockTradingServiceBlockingStub;

  public StockResponse getStockPrice(String symbol) {
    var request = StockRequest.newBuilder()
            .setSymbol(symbol)
            .build();
    return stockTradingServiceBlockingStub.getStockPrice(request);
  }
}
