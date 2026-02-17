package com.toolslending.service;

import com.toolslending.model.Tool;
import com.toolslending.repository.ToolRepository;

import java.util.List;

public class ToolService {

    private ToolRepository repository = new ToolRepository();


    public void addTool(Tool tool) {

        if (tool.getToolName() == null || tool.getToolName().isEmpty()) {
            System.out.println("Tool name cannot be empty!");
            return;
        }

        repository.addTool(tool);
    }


    public List<Tool> getAllTools() {
        return repository.getAllTools();
    }


    public Tool getToolById(int id) {
        return repository.getToolById(id);
    }


    public void updateTool(Tool tool) {
        repository.updateTool(tool);
    }


    public void deleteTool(int id) {
        repository.deleteTool(id);
    }
}
