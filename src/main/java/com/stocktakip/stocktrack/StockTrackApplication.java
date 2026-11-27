package com.stocktakip.stocktrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
    info = @Info(
        title = "Stok Takip API",
        version = "1.0",
        description = "Ürün, kategori ve stok hareketlerini yöneten CRUD API"
    )
)




@SpringBootApplication
public class StockTrackApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockTrackApplication.class, args);
	}

}
