package com.aldisued.iot.monitoring.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aldisued.iot.monitoring.entity.Alert;

public interface AlertRepository extends JpaRepository<Alert, String> {

	Optional<Alert> findFirst1BySensorIdOrderByTimestampDesc(UUID sensorId);

}
