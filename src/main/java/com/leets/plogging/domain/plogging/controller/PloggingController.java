package com.leets.plogging.domain.plogging.controller;

import com.leets.plogging.domain.plogging.dto.request.EndPloggingRequest;
import com.leets.plogging.domain.plogging.dto.request.StartCoursePloggingRequest;
import com.leets.plogging.domain.plogging.dto.request.StartFreePloggingRequest;
import com.leets.plogging.domain.plogging.dto.response.*;
import com.leets.plogging.domain.plogging.service.PloggingService;
import com.leets.plogging.global.auth.CurrentUserId;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/plogging")
@RequiredArgsConstructor
public class PloggingController {

    private final PloggingService ploggingService;

    @GetMapping
    public ResponseEntity<HomeResponse> getHome(@CurrentUserId Long userId) {
        return ResponseEntity.ok(ploggingService.getHome(userId));
    }

    @PostMapping
    public ResponseEntity<StartFreePloggingResponse> startFree(
            @Valid @RequestBody StartFreePloggingRequest request) {
        return ResponseEntity.ok(ploggingService.startFree(request));
    }

    @PostMapping("/{courseId}")
    public ResponseEntity<StartCoursePloggingResponse> startCourse(
            @PathVariable Long courseId,
            @Valid @RequestBody StartCoursePloggingRequest request) {
        return ResponseEntity.ok(ploggingService.startCourse(courseId, request));
    }

    @PostMapping("/{courseId}/{ploggingId}")
    public ResponseEntity<EndPloggingResponse> endPlogging(
            @PathVariable Long courseId,
            @PathVariable Long ploggingId,
            @Valid @RequestBody EndPloggingRequest request) {
        return ResponseEntity.ok(ploggingService.endPlogging(ploggingId, request));
    }

    @GetMapping("/history/{userId}")
    public ResponseEntity<PloggingHistoryResponse> getHistory(@PathVariable Long userId) {
        return ResponseEntity.ok(ploggingService.getHistory(userId));
    }
}
