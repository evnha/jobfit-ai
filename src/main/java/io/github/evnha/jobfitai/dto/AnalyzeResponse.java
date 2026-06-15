package io.github.evnha.jobfitai.dto;

import java.util.List;

public record AnalyzeResponse(
        List<String> strengths,
        List<String> missingSkills,
        List<String> interviewQuestions
) {
}