package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.*;

@RestController
@RequestMapping("/hello")
public class HelloController {

    private final Map<String, HelloItem> db = new HashMap<>();

    public static class HelloItem {
        public String id;
        public String message;
    }

    // GET 
    @GetMapping("/get")
    public ResponseEntity<String> getHello() {
        return ResponseEntity.ok("Hello, World!");
    }

    // GET 
    @GetMapping
    public ResponseEntity<List<HelloItem>> list() {
        return ResponseEntity.ok(new ArrayList<>(db.values()));
    }

    // GET 
    @GetMapping("/{id}")
    public ResponseEntity<HelloItem> getById(@PathVariable String id) {
        HelloItem item = db.get(id);
        return (item != null) ? ResponseEntity.ok(item) : ResponseEntity.notFound().build();
    }

    // POST 
    @PostMapping
    public ResponseEntity<HelloItem> postHello(@RequestBody HelloItem body) {
        if (body.id == null || body.id.isBlank()) {
            body.id = UUID.randomUUID().toString();
        }
        db.put(body.id, body);
        return ResponseEntity
                .created(URI.create("/hello/" + body.id)) // 201 + Location
                .body(body);
    }

    // PUT 
    @PutMapping("/{id}")
    public ResponseEntity<HelloItem> putHello(@PathVariable String id, @RequestBody HelloItem body) {
        if (!db.containsKey(id)) return ResponseEntity.notFound().build();
        body.id = id;
        db.put(id, body);
        return ResponseEntity.ok(body); // 200
    }

    // DELETE 
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHello(@PathVariable String id) {
        if (!db.containsKey(id)) return ResponseEntity.notFound().build();
        db.remove(id);
        return ResponseEntity.noContent().build(); // 204
    }
}
