package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HelloController {

   @RequestMapping("/")
    public String index(Model model) {
	   int res = 0;
	   for(int i=1; i<=num; i++) {
		   res += i;
	   }
		model.addAttribute("msg", "total" + res + "です");
		return "index";
    }
}