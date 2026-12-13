package com.key_stone.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.key_stone.DTO.SiteDTO;
import com.key_stone.Entity.Customer;
import com.key_stone.Entity.Site;
import com.key_stone.Repository.CustomerRepository;
import com.key_stone.Repository.SiteRepository;

@Service
public class SiteServiceImpl implements SiteService {
	
	@Autowired
	private SiteRepository siteRepo;
	@Autowired
	private CustomerRepository customerRepo;
	
	@Override
	public SiteDTO createSite(SiteDTO site) {
		Customer customer=customerRepo.findById(site.getCustomerId())
				.orElseThrow(()->new RuntimeException("Customer not found"));
		
		Site entity = new Site();
		entity.setLanNo(site.getLanNo());
		entity.setSiteName(site.getSiteName());
		entity.setBuildingName(site.getBuildingName());
		entity.setBuildingNo(site.getBuildingNo());
		entity.setFloorNo(site.getFloorNo());
		entity.setRoomNo(site.getRoomNo());
		entity.setCityName(site.getCityName());
		entity.setStateName(site.getStateName());
		entity.setLandMark(site.getLandMark());
		entity.setCountryName(site.getCountryName());
		entity.setZipCode(site.getZipCode());
		entity.setCustomer(customer);
		
		Site saved = siteRepo.save(entity);
		return mapToDTO(saved);
	}
	
	@Override
	public SiteDTO updateSite(Long id,SiteDTO dtos) {
		Site site=siteRepo.findById(id).orElseThrow(()->new RuntimeException("Site not found"));
		
		if(dtos.getLanNo()!=null) {
			site.setLanNo(dtos.getLanNo());
		}
		if(dtos.getSiteName()!=null) {
			site.setSiteName(dtos.getSiteName());
		}
		if(dtos.getBuildingName()!=null) {
			site.setBuildingName(dtos.getBuildingName());
		}
		if(dtos.getBuildingNo()!=null) {
			site.setBuildingNo(dtos.getBuildingNo());
		}
		if(dtos.getFloorNo()!=null) {
			site.setFloorNo(dtos.getFloorNo());
		}
		if(dtos.getRoomNo()!=null) {
			site.setRoomNo(dtos.getRoomNo());
		}
		if(dtos.getCityName()!=null) {
			site.setCityName(dtos.getCityName());
		}
		if(dtos.getStateName()!=null) {
			site.setStateName(dtos.getStateName());
		}
		if(dtos.getLandMark()!=null) {
			site.setLandMark(dtos.getLandMark());
		}
		if(dtos.getCountryName()!=null) {
			site.setCountryName(dtos.getCountryName());
		}
		if(dtos.getZipCode()!=null) {
			site.setZipCode(dtos.getZipCode());
		}
		
		Site updated = siteRepo.save(site);
		return mapToDTO(updated);
	}
	
	@Override
	public SiteDTO getSite(Long id) {
		Site site=siteRepo.findById(id).orElseThrow(()->new RuntimeException("Site Not Found"));
		return mapToDTO(site);
	}
	
	@Override
	public List<SiteDTO>getAllSite(Long customerId){
		return siteRepo.findByCustomerId(customerId)
				.stream()
				.map(this::mapToDTO)
				.collect(Collectors.toList());
	}
	
	@Override
	public void deleteSite(Long id) {
		siteRepo.deleteById(id);
	}

	private SiteDTO mapToDTO(Site site) {
		SiteDTO dto=new SiteDTO();
		dto.setId(site.getId());
		dto.setLanNo(site.getLanNo());
		dto.setSiteName(site.getSiteName());
		dto.setBuildingName(site.getBuildingName());
		dto.setBuildingNo(site.getBuildingNo());
		dto.setFloorNo(site.getFloorNo());
		dto.setRoomNo(site.getRoomNo());
		dto.setCityName(site.getCityName());
		dto.setStateName(site.getStateName());
		dto.setLandMark(site.getLandMark());
		dto.setCountryName(site.getCountryName());
		dto.setZipCode(site.getZipCode());
		if(site.getCustomer()!=null) {
			dto.setCustomerId(site.getCustomer().getId());
		}
		return dto;
	}
}