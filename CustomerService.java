package com.key_stone.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.key_stone.DTO.CustomerDTO;

public interface CustomerService {
	
	
	public CustomerDTO createCustomer(CustomerDTO cus);
	public CustomerDTO UpdateCustomer(Long id,CustomerDTO cust);
	public CustomerDTO getCustomer(Long id);
	public List<CustomerDTO> getAllCustomer();
	public void deleteCustomer(Long id);
	

}
