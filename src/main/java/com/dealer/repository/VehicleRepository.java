package com.dealer.repository;

import com.dealer.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    List<Vehicle> findByDealerId(Long dealerId);
    
    @Query("SELECT v FROM Vehicle v JOIN Dealer d ON v.dealerId = d.id WHERE d.subscriptionType = 'PREMIUM'")
    List<Vehicle> findVehiclesByPremiumDealers();
}