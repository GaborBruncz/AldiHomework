package com.aldisued.iot.monitoring.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.aldisued.iot.monitoring.entity.SensorType;
import com.aldisued.iot.monitoring.repository.SensorReadingRepository;

@Service
public class MeasurementService {

	private final SensorReadingRepository sensorReadingRepository;

	public MeasurementService(SensorReadingRepository sensorReadingRepository) {
		this.sensorReadingRepository = sensorReadingRepository;
	}

	public List<Double> getMeasurementValuesBySensorType(SensorType sensorType, LocalDateTime from, LocalDateTime to) {
		return sensorReadingRepository.getReadingsByTypeAndDate(sensorType, from, to);
	}

	public Optional<Double> getAverageTemperature(LocalDateTime from, LocalDateTime to) {

		Optional<Double> result = sensorReadingRepository.getAverageTemperature(from, to);
		return result;
	}

}
