package com.aldisued.iot.monitoring.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorReading;
import com.aldisued.iot.monitoring.repository.SensorReadingRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;

@Service
public class SensorReadingService {

	private final SensorReadingRepository sensorReadingRepository;
	private final SensorRepository sensorRepository;

	public SensorReadingService(SensorReadingRepository sensorReadingRepository, SensorRepository sensorRepository) {
		this.sensorReadingRepository = sensorReadingRepository;
		this.sensorRepository = sensorRepository;
	}

	public SensorReading saveSensorReading(SensorReadingDto sensorReadingDto) {

		Optional<Sensor> sensor = sensorRepository.findById(sensorReadingDto.sensorId());
		if (sensor.isPresent()) {
			SensorReading resding = sensorReadingRepository
					.save(new SensorReading(sensorReadingDto.value(), sensorReadingDto.timestamp(), sensor.get()));

			return resding;
		}
		return null;

	}

}
