package kr.co.greendae.controller.admin.operation;

import kr.co.greendae.dto.department.PageLectureResponseDTO;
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
@RequestMapping("/admin/operation")
public class OperationController {

    private final AdminService adminService;

    // 교육 운영 검색
    @GetMapping("/search")
    public String operationSearch(PageRequestDTO pageRequestDTO, Model model){

        // 서비스 호출
        PageLectureResponseDTO pageResponseDTO = adminService.searchAllLecture(pageRequestDTO);
        model.addAttribute("pageResponseDTO",pageResponseDTO);

        return "/admin/list/operationSearch";
    }

    // 교육 운영 현황 리스트
    @GetMapping("/list")
    public String  operation(Model model, PageRequestDTO pageRequestDTO){

        PageLectureResponseDTO pageResponseDTO = adminService.allLecture(pageRequestDTO);
        model.addAttribute("pageResponseDTO",pageResponseDTO);

        return "/admin/list/operation";
    }

}
