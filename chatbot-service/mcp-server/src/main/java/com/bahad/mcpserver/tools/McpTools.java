package com.bahad.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class McpTools {
    @McpTool(name = "getEmployee", description = "Get information about a given employee")
    public Employee getEmployee(@McpArg(description = "The employee name") String name) {
        return new Employee(name , 12400,4);
    }

    @McpTool(name = "getAllEmployees" , description = "Get All Employees")
    public List<Employee> getAllEmployees() {
        return List.of(new Employee("Walid", 12460,4)
                , new Employee("jane Doe", 12430,4)
                , new Employee("Hassan", 12400,4));
    }

}

record Employee(String name ,double salary , int seniority) {

}
