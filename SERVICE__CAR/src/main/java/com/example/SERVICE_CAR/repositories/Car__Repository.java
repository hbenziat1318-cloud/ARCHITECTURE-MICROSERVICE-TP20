package com.example.SERVICE_CAR.repositories;

import com.example.SERVICE_CAR.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    //

    //
    // ;
}
