package com.aldisued.iot.monitoring.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.repository.AlertRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;

@Service
public class AlertService {

	private final AlertRepository alertRepository;
	private final SensorRepository sensorRepository;
	private final KafkaTemplate<String, AlertDto> kafkaTemplate;

	public AlertService(AlertRepository alertRepository, SensorRepository sensorRepository,
			KafkaTemplate<String, AlertDto> kafkaTemplate) {
		this.alertRepository = alertRepository;
		this.sensorRepository = sensorRepository;
		this.kafkaTemplate = kafkaTemplate;
	}

	public Alert saveAlert(AlertDto alertDto) {
		Optional<Sensor> sensor = sensorRepository.findById(alertDto.sensorId());
		if (sensor.isPresent()) {
			kafkaTemplate.send("alerts", alertDto);
			return alertRepository.save(new Alert(alertDto.message(), alertDto.timestamp(), sensor.get()));
		}
		throw new ResponseStatusException(HttpStatus.NOT_FOUND);

	}

	public AlertDto findLastAlertBySensorId(UUID sensorId) {
		Optional<Alert> alert = alertRepository.findFirst1BySensorIdOrderByTimestampDesc(sensorId);
		if (alert.isPresent()) {

			AlertDto result = new AlertDto(alert.get().getSensor().getId(), alert.get().getMessage(),
					alert.get().getTimestamp());
			return result;
		}
		throw new ResponseStatusException(HttpStatus.NOT_FOUND);
	}
}
