package com.example.springkadaiform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.springkadaiform.form.ContactForm;

@Controller
public class ContactFormController {
	   @GetMapping("/form")
	    public String showForm(Model model) {
		// RedirectAttributesで渡されたフォームデータがなければ新規作成 if (!model.containsAttribute("userRegisterForm")) {
		   if (!model.containsAttribute("contactForm")) {
	            model.addAttribute("contactForm", new ContactForm());
	        }    
		   
		   return "contactFormView";
	    }
	   
	// フォーム送信処理・確認画面の表示（/confirm）
	   @PostMapping("/confirm")
	   public String confirm(@Validated ContactForm contactForm,
               BindingResult result,
               RedirectAttributes redirectAttributes,
               Model model) {
		   
		// バリデーションエラーがある場合、/form へリダイレクトする
	        if (result.hasErrors()) {
	            // エラー情報と入力されたフォームオブジェクトをリダイレクト先に引き継ぐ
	            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.contactForm", result);
	            redirectAttributes.addFlashAttribute("contactForm", contactForm);
	            return "redirect:/form";
	        }

	        // バリデーションOKの場合、確認画面（confirmView.html）を表示
	        model.addAttribute("contactForm", contactForm);
	        return "confirmView";
	    }
	   }
	   
	   
	 
