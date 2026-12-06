package com.example.featureflags;
import org.springframework.data.jpa.repository.JpaRepository;
public interface FeatureFlagRepository extends JpaRepository<FeatureFlag, Long> {}
