package com.example.ecommerceapplication.PayLoad.Response;

import com.example.ecommerceapplication.PayLoad.Dto.ProductDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor

public class ProductResponse {
    private List<ProductDto> content ;
    private Integer pageNumber ;
    private Integer pageSize ;
    private Long totalElements ;
    private Integer totalPages ;
    private boolean lastPage ;

}
