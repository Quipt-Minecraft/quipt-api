package live.qsmc.api.spring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/deepslate")
public class DeepslateController {


    @GetMapping(value= "/render")
    public String render(@RequestParam("path") String path, Model model) {
        model.addAttribute("id", path);
        return "deepslate/render";
    }



    //
}
