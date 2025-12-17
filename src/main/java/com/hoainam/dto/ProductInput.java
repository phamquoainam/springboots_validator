package com.hoainam.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductInput(
		@NotBlank(message = "Tên sản phẩm không được để trống")
	    String title,
	    
	    @NotNull(message = "Giá không được để trống")
	    @Min(value = 1000, message = "Giá phải lớn hơn 1000")
	    Double price,
	    
	    @Min(value = 1, message = "Số lượng phải ít nhất là 1")
	    Integer quantity,
	    
	    String description,
	    String userId,     // ID của User đăng sản phẩm
	    String categoryId  // ID của Category
	) {}
