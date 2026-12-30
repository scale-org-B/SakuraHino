package com.sakurahino.JLPTservice.module.dto.request;

import com.sakurahino.JLPTservice.enums.StatusEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddNewExamRequest {
    private Long id;
    private MultipartFile file;
    private String examName;
    private String status;
    private String audioUrl;
    private Integer examTime;
    private String textReading;
}

