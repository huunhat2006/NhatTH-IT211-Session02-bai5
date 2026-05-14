package com.restaurant.session02bai5.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.restaurant.session02bai5.exception.GenieException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/v1/genie")
public class GenieController {

    private static int wishCount = 0;
    private static final int MAX_WISHES = 3;
    private List<String> history = new ArrayList<>();

    private void checkWishLimit(String wishType) {
        if (wishCount >= MAX_WISHES) {
            String msg = "Thần đèn đã hết lượt ước! Bạn đã dùng hết " + MAX_WISHES + " điều ước.";
            history.add("BỊ TỪ CHỐI: " + wishType + " (Hết lượt)");
            throw new GenieException(msg, HttpStatus.FORBIDDEN);
        }
        wishCount++;
    }

    @PostMapping("/wish-job")
    public ResponseEntity<String> wishJob(@RequestBody Map<String, String> body) {
        String jobTitle = body.get("jobTitle");
        if (jobTitle == null || jobTitle.isEmpty()) {
            throw new GenieException("Bạn phải nói rõ muốn làm nghề gì!", HttpStatus.BAD_REQUEST);
        }

        checkWishLimit("Ước việc làm: " + jobTitle);

        String response = "Bùm! Bạn đã trở thành một " + jobTitle + " tài năng.";
        history.add("THÀNH CÔNG: " + response);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/wish-wisdom")
    public ResponseEntity<String> wishWisdom() {
        checkWishLimit("Ước lời khuyên");

        String[] wisdoms = {
                "Học đi đôi với hành.",
                "Muốn đi nhanh hãy đi một mình, muốn đi xa hãy đi cùng nhau.",
                "Bug hôm nay là kinh nghiệm ngày mai."
        };
        String randomWisdom = wisdoms[new Random().nextInt(wisdoms.length)];

        history.add("THÀNH CÔNG: Nhận lời khuyên thông thái");
        return ResponseEntity.ok(randomWisdom);
    }

    @GetMapping("/history")
    public List<String> getHistory() {
        return history;
    }
}