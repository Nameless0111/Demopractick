package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.HashMap;
import java.util.Map;

@Controller
public class CurrencyController {
	private static final Map<String, Double> ratesToUsd = new HashMap<>();
	static {
		ratesToUsd.put("USD", 1.0);
		ratesToUsd.put("EUR", 1.10); // 1 EUR = 1.10 USD (example)
		ratesToUsd.put("RUB", 0.011); // 1 RUB = 0.011 USD (example)
		ratesToUsd.put("GBP", 1.25);
	}

	@GetMapping("/currency")
	public String showCurrency(Model model) {
		model.addAttribute("currencies", ratesToUsd.keySet());
		return "currency";
	}

	@PostMapping("/convert")
	public String convert(
			@RequestParam("from") String from,
			@RequestParam("to") String to,
			@RequestParam("amount") double amount,
			RedirectAttributes redirectAttributes
	) {
		if (!ratesToUsd.containsKey(from) || !ratesToUsd.containsKey(to)) {
			redirectAttributes.addFlashAttribute("error", "Unknown currency");
			return "redirect:/currency";
		}

		double usdAmount = amount * ratesToUsd.get(from);
		double result = usdAmount / ratesToUsd.get(to);

		redirectAttributes.addAttribute("result", result);
		redirectAttributes.addAttribute("from", from);
		redirectAttributes.addAttribute("to", to);
		redirectAttributes.addAttribute("amount", amount);
		return "redirect:/currency/result";
	}

	@GetMapping("/currency/result")
	public String showCurrencyResult(
			@RequestParam("result") double result,
			@RequestParam("from") String from,
			@RequestParam("to") String to,
			@RequestParam("amount") double amount,
			Model model
	) {
		model.addAttribute("result", result);
		model.addAttribute("from", from);
		model.addAttribute("to", to);
		model.addAttribute("amount", amount);
		return "currency-result";
	}
} 