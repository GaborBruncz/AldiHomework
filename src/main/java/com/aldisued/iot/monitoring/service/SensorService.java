package com.aldisued.iot.monitoring.service;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.aldisued.iot.monitoring.dto.SensorDto;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.repository.SensorRepository;

@Service
public class SensorService {

	private final SensorRepository sensorRepository;

	public SensorService(SensorRepository sensorRepository) {
		this.sensorRepository = sensorRepository;
	}

	public Sensor saveSensor(SensorDto sensor) {

		if (sensor.name() == null || sensor.name().isEmpty()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
		}

		Optional<Sensor> stored = sensorRepository.findByName(sensor.name());

		if (stored.isPresent()) {
			throw new ResponseStatusException(HttpStatus.CONFLICT);
		}

		return sensorRepository.save(new Sensor(sensor.name(), sensor.type()));
	}
}
