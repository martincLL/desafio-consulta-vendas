package com.devsuperior.dsmeta.services;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Optional;

import com.devsuperior.dsmeta.dto.SaleSuccessDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.devsuperior.dsmeta.dto.SaleMinDTO;
import com.devsuperior.dsmeta.entities.Sale;
import com.devsuperior.dsmeta.repositories.SaleRepository;

@Service
public class SaleService {

	@Autowired
	private SaleRepository repository;
	
	public SaleMinDTO findById(Long id) {
		Optional<Sale> result = repository.findById(id);
		Sale entity = result.get();
		return new SaleMinDTO(entity);
	}

	private LocalDate maxDate(String maxDateStr) {
		if(maxDateStr == null || maxDateStr.isEmpty()) {
			return LocalDate.ofInstant(Instant.now(), ZoneId.systemDefault());
		}
		return LocalDate.parse(maxDateStr);
	}

	private LocalDate minDate (String minDateStr, LocalDate maxDate) {
		if(minDateStr == null || minDateStr.isEmpty()) {
			return maxDate.minusYears(1L);
		}
		return LocalDate.parse(minDateStr);
	}

	private String sellerName(String nameStr) {
		return (nameStr == null || nameStr.isEmpty() ? "" : nameStr.toLowerCase());
	}

	public Page<SaleMinDTO> findSalesReport(String minDateStr, String maxDateStr, String nameStr , Pageable pageable) {
		LocalDate maxDate = maxDate(maxDateStr);
		LocalDate minDate = minDate(minDateStr, maxDate);
		String name = sellerName(nameStr);
		return repository.findReport(minDate, maxDate, name, pageable);
	}

	public Page<SaleSuccessDTO> findSaleSummary(String minDateStr, String maxDateStr, Pageable pageable) {
		LocalDate maxDate = maxDate(maxDateStr);
		LocalDate minDate = minDate(minDateStr, maxDate);
		return repository.findSummary(minDate, maxDate, pageable);
	}
}
