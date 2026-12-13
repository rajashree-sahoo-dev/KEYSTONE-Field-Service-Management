package com.key_stone.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.key_stone.DTO.SiteDTO;

@Service
public interface SiteService {
	
//	@Autowired
//	private SiteRepository siteRepo;
//	
	
	public SiteDTO createSite(SiteDTO site);
	public SiteDTO updateSite(Long siteId ,SiteDTO sites);
	public SiteDTO getSite(Long id);
	public List<SiteDTO>getAllSite(Long customerId);
	public void deleteSite(Long Id);
	

}