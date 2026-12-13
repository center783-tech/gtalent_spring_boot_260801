package charlie.gtalent_spring_boot_260801.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.beans.factory.annotation.Value;


import charlie.gtalent_spring_boot_260801.service.MemberService;


@Controller
public class PageController {

    private final MemberService memberService;

    public PageController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/page/login")
    public String loginPage(){
        return "login";
    }

    @GetMapping("/page/register")
    public String registerPage() {
        return "register";
    }

    @GetMapping("/page/books")
    public String bookPage(){
        return "books";
    }

    @GetMapping("/page/forgot-password")
    public String forgotPasswordPage() {
        return "forgot-password";
    }

    @GetMapping("/page/reset-password")
    public String resetPasswordPage(
            @RequestParam(required = false) String token,
            Model model) {
        model.addAttribute("tokenValid", memberService.isPasswordResetTokenValid(token));
        return "reset-password";
    }

    @GetMapping("/page/book-detail")
    public String bookDetail() {
       return "book-detail";
   }
   
    @GetMapping("/page/cart")
    public String cart() {
       return "cart";
   }

   @GetMapping("/page/profile")
   public String profile() { return "profile"; 
   }

   @GetMapping("/page/orders")
   public String orders() { return "orders"; 
   }

   @GetMapping("/")
   public String index() {
   return "index";
   }

   @Value("${line.liff.id}")
    private String liffId;
    
   @GetMapping("/page/liff")
    public String liffPage(Model model) {
        model.addAttribute("liffId", liffId);
        return "liff-profile";
    }
    
    @GetMapping("/page/ticket-practice")
    public String ticketPractice() {
        return "ticket-practice";
    }

    @GetMapping("/page/demo/polling")
    public String pollingPage() {
        return "polling";
    }

    @GetMapping("/page/demo/sse")
    public String ssePage() {
        return "sse";
    }

     @GetMapping("/page/demo/websocket")
    public String websocketPage() {
        return "websocket";
    }
}
