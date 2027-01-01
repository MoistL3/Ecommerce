package com.example.ecommerceapplication.PayLoad.Response;

import com.example.ecommerceapplication.PayLoad.Dto.CategoryDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class CategoryResponse {
    private List<CategoryDto> content ;
    private Integer pageNumber ;
    private Integer pageSize ;
    private Long totalElements ;
    private Integer totalPages ;
    private boolean lastPage ;


}
