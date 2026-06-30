package com.aldisued.iot.monitoring.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aldisued.iot.monitoring.entity.Sensor;

public interface SensorRepository extends JpaRepository<Sensor, UUID> {
	Optional<Sensor> findByName(String name);
}
