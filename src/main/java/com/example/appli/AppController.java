package com.example.appli;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AppController {

	@GetMapping("/")
	public String home() { return "index"; }

	@PostMapping("/calculate")
	public String calculate(@RequestParam double num1, @RequestParam double num2,
							@org.jetbrains.annotations.NotNull @RequestParam String operation, Model model) {
		double res = switch (operation) {
            case "add" -> num1 + num2;
            case "subtract" -> num1 - num2;
            case "multiply" -> num1 * num2;
            case "divide" -> (num2 != 0) ? num1 / num2 : 0;
            default -> 0;
        };
        model.addAttribute("result", res);
		return "index";
	}
}