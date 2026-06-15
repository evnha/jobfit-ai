package io.github.evnha.jobfitai.controller;

import io.github.evnha.jobfitai.dto.AnalyzeRequest;
import io.github.evnha.jobfitai.dto.AnalyzeResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AnalyzeController {

    @PostMapping("/analyze")
    public AnalyzeResponse analyze(
            @RequestBody AnalyzeRequest request
    ) {

        return new AnalyzeResponse(
                List.of("Java", "Spring"),
                List.of("AWS", "Docker"),
                List.of(
                        "Spring Bean 생명주기를 설명해주세요.",
                        "JPA N+1 문제를 설명해주세요."
                )
        );
    }
}
