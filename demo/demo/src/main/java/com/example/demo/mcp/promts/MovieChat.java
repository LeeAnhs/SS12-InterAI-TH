package com.example.demo.mcp.promts;

import org.springframework.ai.mcp.annotation.McpPrompt;
import org.springframework.stereotype.Component;

@Component
public class MovieChat {
    @McpPrompt(
            name = "inventoryAssistant",
            description = "Answer questions about inventory"
    )
    public String queryInventory() {

        return """
        You are an inventory assistant.
        Answer questions about movies in the warehouse.
        Use the available MCP tools to retrieve
        real data from MySQL.
        Never invent the number of movies.
        """;
    }
}
