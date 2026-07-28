package com.avara.grpc.service;

import com.avara.grpc.entity.StockEntity;
import com.avara.grpc.repository.StockRepository;
import com.avara.stocktrading.StockRequest;
import com.avara.stocktrading.StockResponse;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import org.springframework.grpc.server.service.GrpcService;
import com.avara.stocktrading.StockTradingServiceGrpc.StockTradingServiceImplBase;

@GrpcService
@RequiredArgsConstructor
public class StockTradingServiceImpl extends StockTradingServiceImplBase {

  private final StockRepository stockRepository;

  @Override
  public void getStockPrice(StockRequest request, StreamObserver<StockResponse> responseObserver){
    var symbol = request.getSymbol();
    var stock = stockRepository.findBySymbol(symbol);
    if(stock == null){
      stock = new StockEntity(1L, "CHF", 10.11, java.time.LocalDateTime.now());
    }
      var stockResponse = StockResponse.newBuilder()
              .setSymbol(stock.getSymbol())
              .setPrice(stock.getPrice())
              .setTimestamp(stock.getLastUpdated().toString())
              .build();

      responseObserver.onNext(stockResponse);
      responseObserver.onCompleted();
  }

}
