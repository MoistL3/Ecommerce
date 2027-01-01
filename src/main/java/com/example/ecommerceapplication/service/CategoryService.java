package com.example.ecommerceapplication.service;

import com.example.ecommerceapplication.PayLoad.Dto.CategoryDto;
import com.example.ecommerceapplication.PayLoad.Request.PageRequestDto;
import com.example.ecommerceapplication.PayLoad.Response.PageResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface CategoryService {
    PageResponseDto<Object> getAllCategories(PageRequestDto PageRequestDto);
    CategoryDto addCategory(CategoryDto categoryDto);
    CategoryDto deleteCategory(Long categoryId);
    CategoryDto updateCategory(CategoryDto categoryDto, Long categoryId);
}
