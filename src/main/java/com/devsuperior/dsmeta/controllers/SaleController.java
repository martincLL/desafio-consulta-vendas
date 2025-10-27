package com.devsuperior.dsmeta.controllers;

import com.devsuperior.dsmeta.dto.SaleSuccessDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.devsuperior.dsmeta.dto.SaleMinDTO;
import com.devsuperior.dsmeta.services.SaleService;

@RestController
@RequestMapping(value = "/sales")
public class SaleController {

	@Autowired
	private SaleService service;
	
	@GetMapping(value = "/{id}")
	public ResponseEntity<SaleMinDTO> findById(@PathVariable Long id) {
		SaleMinDTO dto = service.findById(id);
		return ResponseEntity.ok(dto);
	}

	@GetMapping(value = "/report")
	public ResponseEntity<Page<SaleMinDTO>> getReport(@RequestParam(value = "minDate", required = false) String minDate,
													  @RequestParam(value = "maxDate", required = false) String maxDate,
													  @RequestParam(value = "name", required = false) String name,
													  Pageable pageable) {
		Page<SaleMinDTO> result = service.findSalesReport(minDate, maxDate, name, pageable);
		return ResponseEntity.ok(result);
	}

	@GetMapping(value = "/summary")
	public ResponseEntity<Page<SaleSuccessDTO>> getSummary(@RequestParam(value = "minDate", required = false) String minDate,
														   @RequestParam(value = "maxDate", required = false) String maxDate,
														   Pageable pageable) {

		Page<SaleSuccessDTO> result = service.findSaleSummary(minDate, maxDate, pageable);
		return ResponseEntity.ok(result);
	}
}
