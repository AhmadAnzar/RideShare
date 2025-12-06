package com.ahmad.Uber.controller;

import com.ahmad.Uber.dto.RideRequest;
import com.ahmad.Uber.model.Ride;
import com.ahmad.Uber.service.RideService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RideController {

    @Autowired
    private RideService rideService;

    // --- USER ENDPOINTS ---

    @PostMapping("/rides")
    public ResponseEntity<Ride> requestRide(@RequestBody @Valid RideRequest request) {
        return ResponseEntity.ok(rideService.requestRide(request));
    }

    @GetMapping("/user/rides")
    public ResponseEntity<List<Ride>> getMyRides() {
        return ResponseEntity.ok(rideService.getMyRides());
    }

    // --- DRIVER ENDPOINTS ---

    @GetMapping("/driver/rides/requests")
    public ResponseEntity<List<Ride>> getAvailableRides() {
        return ResponseEntity.ok(rideService.getAvailableRides());
    }

    @PostMapping("/driver/rides/{rideId}/accept")
    public ResponseEntity<Ride> acceptRide(@PathVariable String rideId) {
        return ResponseEntity.ok(rideService.acceptRide(rideId));
    }

    // --- SHARED ENDPOINT ---

    @PostMapping("/rides/{rideId}/complete")
    public ResponseEntity<Ride> completeRide(@PathVariable String rideId) {
        return ResponseEntity.ok(rideService.completeRide(rideId));
    }
}