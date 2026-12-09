package com.tallercore.backend.repository;

import com.tallercore.backend.model.Taller;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TallerRepository extends JpaRepository<Taller, UUID> {}
