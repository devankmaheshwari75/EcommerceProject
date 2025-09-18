package com.shopkaro.shopkaro.service;

import com.shopkaro.shopkaro.dto.ProductRequest;
import com.shopkaro.shopkaro.dto.ProductResponse;
import com.shopkaro.shopkaro.entities.Product;
import com.shopkaro.shopkaro.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper  modelMapper;


    public List<ProductResponse> getAllProducts(){
        return productRepository.findByActiveTrue().stream().map(this :: productToProductResponse).collect(Collectors.toList());
    }



    public ProductResponse  createProduct(ProductRequest productRequest){
        Product product = mapProductRequestToProduct(productRequest);

        Product savedProduct  = productRepository.save(product);

        return productToProductResponse(product);


    }
    public Optional<ProductResponse> updateProduct(ProductRequest productRequest , Long id) {
        return productRepository.findById(id)
                .map(existingProduct -> {
                    // Copy request data into existing entity
                    modelMapper.map(productRequest, existingProduct);

                    // Save updated entity
                    Product savedProduct = productRepository.save(existingProduct);

                    // Convert to response DTO
                    return productToProductResponse(savedProduct);
                });
    }
    public boolean deleteProduct(Long id) {


        return productRepository.findById(id)
                .map(product ->
                        {
                            product.setActive(false);
                            productRepository.save(product);
                            return true;
                        }
                ).orElse(false);


    }

    public List<ProductResponse> searchProducts(String keyword){
        return productRepository.searchProducts(keyword).stream().map(this :: productToProductResponse)
                .collect(Collectors.toList());

    }













//    mappers

    private Product mapProductRequestToProduct(ProductRequest productRequest) {

        Product product  = modelMapper.map(productRequest , Product.class);

        return product;
    }

    private ProductResponse productToProductResponse(Product product) {

        ProductResponse productResponse  = modelMapper.map(product , ProductResponse.class);

        return productResponse;



    }


}
