package com.fastmarket.analytics_service.repository;

import com.fastmarket.analytics_service.entity.Analytics;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalyticsRepository extends JpaRepository<Analytics, Long> {
}