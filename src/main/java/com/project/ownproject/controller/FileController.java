package com.project.ownproject.controller;

import com.project.ownproject.controller.response.ResponseEnvelope;
import com.project.ownproject.service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/file")
@AllArgsConstructor
public class FileController {

    private final EmployeeService employeeService;

    @GetMapping("/upload")
    public ResponseEntity<ResponseEnvelope<String>> uploadFile(@RequestPart("file") MultipartFile file){
        return ResponseEntity.ok(new ResponseEnvelope<>(HttpStatus.OK.value(),"file uploaded successfully",employeeService.uploadFile(file)));
    }
}
