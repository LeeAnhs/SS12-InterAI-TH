package com.example.demo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.ai.mcp.annotation.McpToolParam;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class MovieRequestDto {
    @McpToolParam(description = "Title of the movie", required = true)
    private String title;
    @McpToolParam(description = "Description of the movie", required = true)
    private String description;
}
