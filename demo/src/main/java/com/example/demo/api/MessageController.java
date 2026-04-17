package com.example.demo.api;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

	@GetMapping("/preview")
	public Map<String, Object> preview(@RequestBody MessageRequest request) {
		return response(null, "preview", request.author(), text(request));
	}

	@PostMapping
	public Map<String, Object> create(@RequestBody MessageRequest request) {
		return response(UUID.randomUUID().toString(), "created", request.author(), text(request));
	}

	@PostMapping("/uppercase")
	public Map<String, Object> uppercase(@RequestBody MessageRequest request) {
		return response(UUID.randomUUID().toString(), "uppercased", request.author(), text(request).toUpperCase(Locale.ROOT));
	}

	private String text(MessageRequest request) {
		return request.text() == null ? "" : request.text();
	}

	private Map<String, Object> response(String id, String status, String author, String text) {
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("id", id);
		body.put("status", status);
		body.put("author", author);
		body.put("text", text);
		body.put("processedAt", Instant.now());
		return body;
	}
}
