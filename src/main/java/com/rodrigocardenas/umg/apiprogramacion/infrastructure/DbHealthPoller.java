package com.rodrigocardenas.umg.apiprogramacion.infrastructure;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DbHealthPoller {

	private final JdbcTemplate jdbcTemplate;

	public DbHealthPoller(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	// Poll cada 30 segundos: simple query a Oracle
	@Scheduled(fixedDelay = 30000)
	public void pollDatabase() {
		try {
			Integer one = jdbcTemplate.queryForObject("SELECT 1 FROM dual", Integer.class);
			System.out.println("[DB-POLL] Conexión OK, SELECT 1 -> " + one);
		} catch (Exception ex) {
			System.out.println("[DB-POLL] Error verificando conexión a la BD: " + ex.getMessage());
		}
	}
}





