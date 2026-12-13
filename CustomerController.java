package com.key_stone.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.key_stone.DTO.CustomerDTO;
import com.key_stone.Service.CustomerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	@PostMapping("/create")
	public ResponseEntity<CustomerDTO>craeteCustomer(@RequestBody CustomerDTO cus) {
	return ResponseEntity.ok(customerService.createCustomer(cus));
	}
	
//	@PutMapping("/update")
//	public ResponseEntity<CustomerDTO>updateCustomer(@PathVariable long id, @RequestBody CustomerDTO customer){
//		return ResponseEntity.ok(customer.UpdateCustomer(id,Cust));
//		
//	}
	@PutMapping("/update/{id}")
	public ResponseEntity<CustomerDTO>updateCustomer(@PathVariable Long id,@RequestBody CustomerDTO Cust){
		return ResponseEntity.ok(customerService.UpdateCustomer(id, Cust));
	}
	
	@GetMapping("/getCus/{id}")
	public ResponseEntity<CustomerDTO>getCustomer(@PathVariable Long id){
		return ResponseEntity.ok(customerService.getCustomer(id));
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<CustomerDTO>>getAllCustoer(){
		return ResponseEntity.ok(customerService.getAllCustomer());
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String>deleteCustomer(@PathVariable Long id){
	customerService.deleteCustomer(id);
	return ResponseEntity.ok("customer deleted Successfully");
	}
}
