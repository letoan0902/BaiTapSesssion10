package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class TaskController {

    // Redirect từ trang chủ "/" về "/tasks"
    @GetMapping("/")
    public String home() {
        return "redirect:/tasks";
    }


    // Danh sách lưu tạm trong Controller (Mock data)
    private List<TaskItem> taskList = new ArrayList<>(
            Arrays.asList(
                    new TaskItem("TASK-001", "Hoàn thành báo cáo cuối kỳ", LocalDate.of(2026, 5, 15), "HIGH"),
                    new TaskItem("TASK-002", "Học bài kiểm tra giữa kỳ", LocalDate.of(2026, 5, 20), "MEDIUM"),
                    new TaskItem("TASK-003", "Dọn dẹp phòng ở ký túc xá", LocalDate.of(2026, 6, 1), "LOW")
            )
    );

    // Biến đếm để tạo ID tự động
    private int idCounter = 4;

    // Hiển thị danh sách công việc
    @GetMapping("/tasks")
    public String viewTaskList(Model model) {
        model.addAttribute("taskList", taskList);
        return "task-list";
    }

    // Hiển thị form thêm mới công việc
    @GetMapping("/tasks/add")
    public String viewAddForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());
        return "task-form";
    }

    // Xử lý khi người dùng submit form
    @PostMapping("/tasks/add")
    public String handleAddTask(
            @Valid @ModelAttribute(name = "taskItem") TaskItem taskItem,
            BindingResult result,
            Model model
    ) {
        // Nếu dữ liệu không hợp lệ -> trả về form với lỗi + giữ nguyên dữ liệu đã nhập
        if (result.hasErrors()) {
            model.addAttribute("taskItem", taskItem);
            return "task-form";
        }

        // Nếu hợp lệ -> tạo ID mới và thêm vào danh sách
        taskItem.setId("TASK-" + String.format("%03d", idCounter++));
        taskList.add(taskItem);

        // Redirect về trang danh sách (tránh lỗi duplicate khi F5)
        return "redirect:/tasks";
    }
}
