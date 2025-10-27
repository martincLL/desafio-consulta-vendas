package com.devsuperior.dsmeta.repositories;

import com.devsuperior.dsmeta.dto.SaleMinDTO;
import com.devsuperior.dsmeta.dto.SaleSuccessDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.devsuperior.dsmeta.entities.Sale;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    @Query(value = "SELECT new com.devsuperior.dsmeta.dto.SaleMinDTO(obj.id, obj.date, obj.amount, obj.seller.name) "
            + "FROM Sale obj "
            + "WHERE obj.date BETWEEN :minDate AND :maxDate "
            + "AND LOWER(obj.seller.name) LIKE CONCAT('%', LOWER(:name), '%')",

            countQuery = "SELECT COUNT(obj) "
                    + "FROM Sale obj "
                    + "WHERE obj.date BETWEEN :minDate AND :maxDate "
                    + "AND LOWER(obj.seller.name) LIKE CONCAT('%', LOWER(:name), '%')")
    Page<SaleMinDTO> findReport(LocalDate minDate, LocalDate maxDate ,String name, Pageable pageable);


    @Query(value = "SELECT new com.devsuperior.dsmeta.dto.SaleSuccessDTO(obj.seller.name, SUM(obj.amount)) "
            + "FROM Sale obj "
            + "WHERE obj.date BETWEEN :minDate AND :maxDate "
            + "GROUP BY obj.seller.name",

            countQuery = "SELECT COUNT(obj.seller) "
                    + "FROM Sale obj "
                    + "WHERE obj.date BETWEEN :minDate AND :maxDate "
                    + "GROUP BY obj.seller")
    Page<SaleSuccessDTO> findSummary(LocalDate minDate, LocalDate maxDate, Pageable pageable);
}
