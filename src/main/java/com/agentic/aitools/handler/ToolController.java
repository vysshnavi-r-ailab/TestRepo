package com.agentic.aitools.handler;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/tools")
public class ToolController {

    @GetMapping("/time")
    public Map<String, String> getTime() {
        return Map.of("time", LocalDateTime.now().toString());
    }

    @PostMapping("/add")
    public Map<String, Integer> add(@RequestBody Map<String, Integer> body) {
        int a = body.getOrDefault("a", 0);
        int b = body.getOrDefault("b", 0);
        return Map.of("result", a + b);
    }

    @PostMapping("/echo")
    public Map<String, String> echo(@RequestBody Map<String, String> body) {
        return Map.of("response", body.getOrDefault("message", ""));
    }
}
