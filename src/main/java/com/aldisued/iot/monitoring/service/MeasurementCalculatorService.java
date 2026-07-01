package com.aldisued.iot.monitoring.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MeasurementCalculatorService {

	public List<Double> filterByAverageDeviation(List<Double> values, Double deviation) {

		if ((deviation < 0.0) || (1.0 < deviation)) {
			throw new IllegalArgumentException();
		}

		Double average = getAverage(values);

		Double high = average + average * deviation;
		Double low = average - average * deviation;

		List<Double> result = new ArrayList<>();

		for (Double d : values) {
			if ((low <= d) && (d <= high)) {
				result.add(d);
			}
		}

		return result;
	}

	public List<Double> getMovingAverage(List<Double> data, int windowSize) {

		if ((windowSize <= 0) || (data.size() < windowSize)) {
			throw new IllegalArgumentException();
		}

		List<Double> result = new ArrayList<>();

		for (int i = 0; i < (data.size() - windowSize + 1); i++) {
			List<Double> sublist = data.subList(i, i + windowSize);
			Double average = getAverage(sublist);
			result.add(average);
		}

		return result;
	}

	private Double getAverage(List<Double> values) {

		Double average = 0.0;

		for (Double d : values) {
			average = average + d;
		}
		average = average / values.size();

		return average;

	}

}
