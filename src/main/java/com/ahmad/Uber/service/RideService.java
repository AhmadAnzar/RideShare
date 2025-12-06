package com.ahmad.Uber.service;

import com.ahmad.Uber.dto.RideRequest;
import com.ahmad.Uber.exception.BadRequestException;
import com.ahmad.Uber.exception.NotFoundException;
import com.ahmad.Uber.model.Ride;
import com.ahmad.Uber.model.User;
import com.ahmad.Uber.repository.RideRepository;
import com.ahmad.Uber.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RideService {

    @Autowired
    private RideRepository rideRepository;

    @Autowired
    private UserRepository userRepository;

    // Helper to get currently logged in user ID
    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    public Ride requestRide(RideRequest request) {
        User user = getCurrentUser();
        Ride ride = new Ride();
        ride.setUserId(user.getId());
        ride.setPickupLocation(request.getPickupLocation());
        ride.setDropLocation(request.getDropLocation());
        ride.setStatus("REQUESTED");
        return rideRepository.save(ride);
    }

    public List<Ride> getMyRides() {
        User user = getCurrentUser();
        return rideRepository.findByUserId(user.getId());
    }

    public List<Ride> getAvailableRides() {
        return rideRepository.findByStatus("REQUESTED");
    }

    public Ride acceptRide(String rideId) {
        User driver = getCurrentUser();
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!"REQUESTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride is not available");
        }

        ride.setDriverId(driver.getId());
        ride.setStatus("ACCEPTED");
        return rideRepository.save(ride);
    }

    public Ride completeRide(String rideId) {
        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new NotFoundException("Ride not found"));

        if (!"ACCEPTED".equals(ride.getStatus())) {
            throw new BadRequestException("Ride cannot be completed unless accepted");
        }

        ride.setStatus("COMPLETED");
        return rideRepository.save(ride);
    }
}