package com.scm.smartcontactmanager.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.scm.smartcontactmanager.entities.User;
import com.scm.smartcontactmanager.form.UserForm;
import com.scm.smartcontactmanager.helpers.Message;
import com.scm.smartcontactmanager.helpers.MessageType;
import com.scm.smartcontactmanager.services.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class PageController {

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index(){
        return "redirect:/home";
    }
  
    @GetMapping("/home")
    public String homePage(Model model){
        return "home";
    }
    
    @GetMapping("/about")
    public String aboutPage(){
        return "about";
    }

    @GetMapping("/services")
    public String servicesPage(){
        return "services";
    }

     @GetMapping("/contact")
    public String contact(){
        return "contact";
    }

     @GetMapping("/login")
    public String login(){
        return "login";
    }

     @GetMapping("/register")
    public String register(Model model){
        UserForm userForm = new UserForm();
        model.addAttribute("userForm",userForm);
        return "register";
    }


    @PostMapping("/do-register")
        public String processRegister(@Valid @ModelAttribute UserForm userForm,BindingResult rBindingResult ,HttpSession session){
            System.out.println("Processing Registration");
            System.out.println(userForm);

            //validate form data
            if(rBindingResult.hasErrors()){
                return "register";
            }
            
        //    User user =User.builder()
        //    .name(userForm.getName())
        //    .email(userForm.getEmail())
        //    .password(userForm.getPassword())
        //    .about(userForm.getAbout())
        //    .phoneNumber(userForm.getPhoneNumber())
        //    .profilePic("https://www.google.com/search?vsrid=COaJlYjNwaLqIxACGAEiJDU2OTE5YzAwLTM0ZGYtNGNmMS1iN2EwLTg2NzBlYTA0ZmQ5ZjIGIgJzbCgnOMuX_-aW3ZED&vsint=CAIqDAoCCAcSAggKGAEgATojChYNAAAAPxUAAAA_HQAAgD8lAACAPzABEOEBGOEBJQAAgD8&udm=26&lns_mode=un&source=lns.web.gisivli&vsdim=225,225&gsessionid=BpOzNxYl9d4EElZ60TKBtUZ2HwincNm2Vd7I-4WpajFYrfjAiUvwAA&lsessionid=rPe_D_ar21vy3gw6QX78w7t5IA8-qMGG86edb9oQIl0Lj6WT_6pYBQ&lns_surface=19&authuser=0&lns_vfs=e&qsubts=1766818237596&biw=772&bih=730&ved=0CBcQh6cGahcKEwjAg_u3lt2RAxUAAAAAHQAAAAAQIw&tbnid=0SoNYzOkobRPWM&ictx=2")
        //    .build();


            
        User user = new User();
        user.setName(userForm.getName());
           user.setEmail(userForm.getEmail());
           user.setPassword(userForm.getPassword());
           user.setAbout(userForm.getAbout());
           user.setPhoneNumber(userForm.getPhoneNumber());
           user.setEnabled(false);
           user.setProfilePic("https://www.google.com/search?vsrid=COaJlYjNwaLqIxACGAEiJDU2OTE5YzAwLTM0ZGYtNGNmMS1iN2EwLTg2NzBlYTA0ZmQ5ZjIGIgJzbCgnOMuX_-aW3ZED&vsint=CAIqDAoCCAcSAggKGAEgATojChYNAAAAPxUAAAA_HQAAgD8lAACAPzABEOEBGOEBJQAAgD8&udm=26&lns_mode=un&source=lns.web.gisivli&vsdim=225,225&gsessionid=BpOzNxYl9d4EElZ60TKBtUZ2HwincNm2Vd7I-4WpajFYrfjAiUvwAA&lsessionid=rPe_D_ar21vy3gw6QX78w7t5IA8-qMGG86edb9oQIl0Lj6WT_6pYBQ&lns_surface=19&authuser=0&lns_vfs=e&qsubts=1766818237596&biw=772&bih=730&ved=0CBcQh6cGahcKEwjAg_u3lt2RAxUAAAAAHQAAAAAQIw&tbnid=0SoNYzOkobRPWM&ictx=2");


           User savedUser = userService.saveUser(user);
            
           System.out.println("user saved");
           Message message = Message.builder().content("Registration Successful").type(MessageType.green).build();
           session.setAttribute("message", message);






            return"redirect:/register";
    }
}

