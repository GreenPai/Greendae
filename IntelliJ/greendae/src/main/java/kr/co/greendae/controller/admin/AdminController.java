package kr.co.greendae.controller.admin;

import jakarta.servlet.http.HttpServletRequest;
import kr.co.greendae.dto.college.CollegeDTO;
import kr.co.greendae.dto.department.*;
import kr.co.greendae.dto.page.PageRequestDTO;
import kr.co.greendae.dto.support.LectureDTO;
import kr.co.greendae.dto.user.PageProfessorResponseDTO;
import kr.co.greendae.dto.user.PageStudentResponseDTO;
import kr.co.greendae.dto.user.ProfessorDTO;
import kr.co.greendae.dto.user.UserDTO;
import kr.co.greendae.entity.user.Role;
import kr.co.greendae.service.admin.AdminService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

// 관리자
@Slf4j
@RequiredArgsConstructor
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    // 메인 페이지
    @GetMapping("/main")
    public String main(){
        return "/admin/main";
    }

    /*
     * 목록
     * */

    // 학과 검색
    @GetMapping("/departments/search")
    public String search(PageDepartmentRequestDTO pageRequestDTO, Model model){

        // 서비스 호출
        PageDepartmentResponseDTO pageResponseDTO = adminService.searchAllDepartment(pageRequestDTO);
        model.addAttribute("pageResponseDTO",pageResponseDTO);

        return "/admin/list/departmentSearch";
    }

    // 교수 리스트 출력
    @GetMapping("/professors/list")
    public String professorList(Model model, PageRequestDTO pageRequestDTO){

        PageProfessorResponseDTO pageProfessorResponseDTO = adminService.findAllProfessor(pageRequestDTO);
        model.addAttribute("pageResponseDTO",pageProfessorResponseDTO);

        return "/admin/list/professor";
    }

}