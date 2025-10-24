package com.gyojincompany.member;

import com.gyojincompany.member.entity.User;
import com.gyojincompany.member.repository.UserRopository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRopository userRopository;

    @GetMapping
    public String getAllUsers(Model model) {
        model.addAttribute("userList",userRopository.findAll());
        return "user-list"; //user-list.html 연결
    }
    
    @GetMapping("/new")
    public String createUserForm(Model model) {
        model.addAttribute("user", new User());
        //비어 있는 새 User 객체를 만들어서 user라는 이름으로 user-form 전달
        return "user-form"; //user-form.html 연결
    }

    @PostMapping
    public String createUser(User user) {
        userRopository.save(user);
        return "redirect:/users";
    }
}
