package com.key_stone.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.key_stone.Entity.EmailLogs;

@Repository
public interface EmailLogRepository extends JpaRepository<EmailLogs,Long> {
	
}
