package com.ty.Collagemaagement.Controller;


import com.ty.Collagemaagement.entity.Department;
import com.ty.Collagemaagement.repository.Departmentrepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
    @RequestMapping("/departments")
    public class DepartmentController {

        private final Departmentrepository departmentRepository;

        public DepartmentController(Departmentrepository departmentRepository) {
            this.departmentRepository = departmentRepository;
        }

        @PostMapping
        public Department addDepartment(@RequestBody Department department) {
            return departmentRepository.save(department);
        }
    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }
    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable int id) {
        return departmentRepository.findById((long)id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }
    @PutMapping("/{id}")
    public Department updateDepartment(@PathVariable int id,
                                       @RequestBody Department department) {

        Department existing = departmentRepository.findById((long)id)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        existing.setDepartmentName(department.getDepartmentName());
        return departmentRepository.save(existing);
    }
    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable int id) {

        if (!departmentRepository.existsById((long)id)) {
            throw new RuntimeException("Department not found");
        }

        departmentRepository.deleteById((long)id);
        return "Department deleted successfully";
    }
    }


