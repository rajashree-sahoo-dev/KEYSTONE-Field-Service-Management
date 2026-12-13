package com.key_stone.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.key_stone.Entity.Customer;
import com.key_stone.Entity.Notification;
import com.key_stone.Entity.Site;

@Repository
public interface SiteRepository  extends JpaRepository<Site,Long>{

	List<Site>findByCustomerId(Long customerId);
}


//public class CustomerRepository extends JpaRepository<Customer,Long>{
//	
//	Optional<Customer>findByUserEmail(String userEmail);
//	boolean existByUserEmail(String userEmail);
//	Optional<Customer>findByUserPhoned(String userPhone);
//
//	
//}
//
//@Repository
//public class NotificationRepository extends JpaRepository<Notification,Long> {
//
//}