package live.qsmc.api.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/deepslate")
public class DeepslateController {


    @GetMapping(value= "/render/{id}")
    public String render(@PathVariable("id") String id, Model model) {
        model.addAttribute("id", id);
        return "deepslate/render";
    }



    //
}
