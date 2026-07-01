package com.aldisued.iot.monitoring.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.aldisued.iot.monitoring.entity.SensorReading;
import com.aldisued.iot.monitoring.entity.SensorType;

public interface SensorReadingRepository extends JpaRepository<SensorReading, String> {

	@Query("SELECT AVG(value) "
			+ "FROM SensorReading sr, Sensor s WHERE s = sr.sensor AND s.type = 'TEMPERATURE' AND sr.timestamp BETWEEN ?1 AND ?2")
	Optional<Double> getAverageTemperature(LocalDateTime from, LocalDateTime to);

	@Query("SELECT value FROM SensorReading sr, Sensor s WHERE s = sr.sensor AND s.type = ?1 AND sr.timestamp BETWEEN ?2 AND ?3 ORDER BY sr.timestamp")
	List<Double> getReadingsByTypeAndDate(SensorType sensorType, LocalDateTime from, LocalDateTime to);
}
