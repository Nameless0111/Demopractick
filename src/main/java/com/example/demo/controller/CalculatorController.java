package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CalculatorController {
	@GetMapping("/calculator")
	public String showCalculator() {
		return "calculator";
	}

	@PostMapping("/calculate")
	public String calculate(
			@RequestParam("a") double a,
			@RequestParam("b") double b,
			@RequestParam("op") String operation,
			RedirectAttributes redirectAttributes
	) {
		double result;
		switch (operation) {
			case "add":
				result = a + b;
				break;
			case "sub":
				result = a - b;
				break;
			case "mul":
				result = a * b;
				break;
			case "div":
				if (b == 0) {
					redirectAttributes.addFlashAttribute("error", "Division by zero is not allowed");
					return "redirect:/calculator";
				}
				result = a / b;
				break;
			default:
				redirectAttributes.addFlashAttribute("error", "Unknown operation");
				return "redirect:/calculator";
		}

		redirectAttributes.addAttribute("result", result);
		return "redirect:/calc/result";
	}

	@GetMapping("/calc/result")
	public String showCalcResult(@RequestParam("result") double result, Model model) {
		model.addAttribute("result", result);
		return "calc-result";
	}
} 