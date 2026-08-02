package com.example.springkadaiform.form;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class ContactForm {
	  // お名前（未入力NG）
	@NotBlank(message = "ユーザー名を入力してください。")
    private String name;

    // メールアドレス
	@NotBlank(message = "メールアドレスを入力してください。")
	@Email(message = "正しいメールアドレス形式で入力してください。")
	private String email;

    // お問合せ内容
	@NotBlank(message = "お問合せ内容を入力してください。")
    private String message;
}
