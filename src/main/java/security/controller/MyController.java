package security.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {

    @GetMapping("/")
    public String getInfoForAllEmps() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        System.out.println("Current user: " + authentication.getPrincipal());

        return "view-for-all-employees";
    }

    @GetMapping("/hr_info")
    public String getInfoHR() {
        return "view-for-hr";
    }

    @GetMapping("/manager_info")
    public String getInfoManager() {
        return "view-for-manager";
    }



}
