package com.supnum.supnum_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.supnum.supnum_api.model.Server;

public interface ServerRepository extends JpaRepository<Server, Long> {
}
