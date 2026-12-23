package kr.co.greendae.controller.admin.term;

import kr.co.greendae.dto.term.TermDTO;
import kr.co.greendae.dto.user.TermsDTO;
import kr.co.greendae.service.TermsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequiredArgsConstructor
@RequestMapping("/admin/terms")
public class TermsController {

    private final TermsService service;

    //약관 페이지
    @GetMapping("/update")
    public String editTermsPage(Model model){
        log.info("약관 페이지로 이동");
        TermsDTO terms = service.findTerms();
        model.addAttribute("terms", terms);
        return "/admin/term/termsUpdate";
    }

    // 약관 변경
    @PostMapping("/update")
    public String updateTerms(TermDTO termDTO){

        log.info("약관에 대한 내용을 변경합니다.");
        log.info("약관 변경 : {}", termDTO);

        service.updateTerms(termDTO);

        return "redirect:/admin/terms/update";
    }


}
