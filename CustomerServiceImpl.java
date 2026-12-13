package com.key_stone.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.key_stone.DTO.CustomerDTO;
import com.key_stone.Entity.Customer;
import com.key_stone.Repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
	
	@Autowired
	private CustomerRepository customerRepo;

	public CustomerDTO createCustomer(CustomerDTO cus) {
		
		if(customerRepo.existsByUserEmail(cus.customerEmail)) {
			throw new RuntimeException("Customer alreadtyty exist");
		}
		
		
		if(customerRepo.existsByPhone(cus.customerPhone)) {
			throw new RuntimeException("Customer alreadtyty exist");
		}
		
		Customer customer=new Customer();
		customer.setUserEmail(cus.customerEmail);
		customer.setPhone(cus.customerPhone);
		customer.setAddress(cus.address);
		//customer.setActive(true);
		customer.setActive(Boolean.parseBoolean(cus.getActive()));
		customer.setCreatedAt(LocalDateTime.now());
		
		
		customerRepo.save(customer);
		return  mapDTO(customer);
		
	}
	
	@Override
	public CustomerDTO 	UpdateCustomer(Long id,CustomerDTO cust) {
		Customer customer=customerRepo.findById(id)
				.orElseThrow(()->new RuntimeException("Customer not Found"));
		customer.setContactPerson(cust.contactPerson);
		customer.setPhone(cust.customerPhone);
		customer.setAddress(cust.address);
		customerRepo.save(customer);
		return mapDTO(customer);
	}
	
	
	public List<CustomerDTO>getAlCustomer(){
		return customerRepo.findAll().stream().map(this::mapDTO).collect(Collectors.toList());
	}

	private CustomerDTO mapDTO(Customer customers) {
		CustomerDTO dto= new CustomerDTO();
		dto.setCustomerEmail(customers.getUserEmail());
		dto.setCustomerPhone(customers.getPhone());
		dto.setAddress(customers.getAddress());
		dto.setContactPerson(customers.getContactPerson());
		dto.setActive(String.valueOf(customers.isActive()));
		
		return dto;
	
	}

//	@Override
//	public CustomerDTO UpdateCustomer(Long id, CustomerDTO cust) {
//		// TODO Auto-generated method stub
//		return null;
//	}

	@Override
	public CustomerDTO getCustomer(Long id) {
		// TODO Auto-generated method stub
		Customer customer = customerRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Customer not Found"));

	    return mapDTO(customer);
		//return null;
	}

	@Override
	public void deleteCustomer(Long id) {
		// TODO Auto-generated method stub
		Customer customer = customerRepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Customer not Found"));

	    customerRepo.delete(customer);
		
	}

	@Override
	public List<CustomerDTO> getAllCustomer() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
