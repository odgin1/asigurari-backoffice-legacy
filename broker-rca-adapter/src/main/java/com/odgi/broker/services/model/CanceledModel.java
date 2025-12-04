package com.odgi.broker.services.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CanceledModel(LocalDateTime canceledDate, BigDecimal canceledSum, BigDecimal canceledSumLei, Integer canceledCoefficient) {

}
