package kr.co.greendae.controller.admin.lecture;

import kr.co.greendae.dto.department.PageRegisterResponseDTO;
import kr.co.greendae.dto.page.PageRequestDTO;
import kr.co.greendae.service.admin.AdminService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/admin/register")
public class RegisterController {

    private final AdminService adminService;

    // 수강 현황 리스트
    @GetMapping("/list")
    public String  register(Model model, PageRequestDTO pageRequestDTO){

        PageRegisterResponseDTO pageResponseDTO = adminService.allRegister(pageRequestDTO);
        model.addAttribute("pageResponseDTO",pageResponseDTO);

        return "/admin/list/register";
    }


    @GetMapping("/search")
    public String registerSearch(PageRequestDTO pageRequestDTO, Model model){

        // 서비스 호출
        PageRegisterResponseDTO pageResponseDTO = adminService.searchAllRegister(pageRequestDTO);
        model.addAttribute("pageResponseDTO",pageResponseDTO);

        return "/admin/list/registerSearch";
    }
}
