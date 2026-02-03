package com.example.demo;

<<<<<<< HEAD
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
=======
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
>>>>>>> 65eddf7145d40b78c6b84c2738379e2bb897d20a

@Controller
public class HelloController {

<<<<<<< HEAD
    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        // 初期化
        if (session.getAttribute("total") == null) {
            session.setAttribute("total", 0);
        }

        model.addAttribute("msg", "合計は " + session.getAttribute("total") + " です");
        return "index";
    }

    @GetMapping("/result")
    public String result(@RequestParam("number") int number, Model model, HttpSession session) {
        // セッションから現在の合計を取得
        Integer total = (Integer) session.getAttribute("total");
        if (total == null) {
            total = 0;
        }

        // 合計に入力値を加算
        total += number;

        // セッションに保存
        session.setAttribute("total", total);

        model.addAttribute("msg", "合計は " + total + " です");
        return "index";
    }

    @GetMapping("/reset")
    public String reset(HttpSession session) {
        session.setAttribute("total", 0);
        return "redirect:/";
    }
}
=======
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
>>>>>>> 65eddf7145d40b78c6b84c2738379e2bb897d20a
