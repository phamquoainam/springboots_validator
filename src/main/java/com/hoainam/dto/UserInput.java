package com.hoainam.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;

public record UserInput(
	    @NotBlank(message = "Họ tên không được để trống")
	    String fullname,

	    @NotBlank(message = "Email là bắt buộc")
	    // @Email(message = "Email không hợp lệ") // Có thể mở comment nếu muốn check format
	    String email,

	    String password, // Lưu ý: Password có thể null khi Update nên tùy logic mà validate
	    String phone,
	    List<String> categoryIds
	) {}
