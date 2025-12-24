package com.vendor.rules.repository;

import com.vendor.rules.model.Rule;
import com.vendor.rules.model.VendorEvaluation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for VendorEvaluation entity.
 * Provides database operations for vendor evaluations.
 */
@Repository
public interface VendorEvaluationRepository extends MongoRepository<VendorEvaluation, String> {
    
    /**
     * Find evaluations by vendor ID
     * @param vendorId Vendor identifier
     * @return List of evaluations for the vendor
     */
    List<VendorEvaluation> findByVendorIdOrderByEvaluatedAtDesc(String vendorId);
    
    /**
     * Find evaluations by classification
     * @param classification Vendor classification result
     * @return List of evaluations with that classification
     */
    List<VendorEvaluation> findByClassification(Rule.VendorClassification classification);
    
    /**
     * Find evaluations within a date range
     * @param startDate Start date
     * @param endDate End date
     * @return List of evaluations in the date range
     */
    List<VendorEvaluation> findByEvaluatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    /**
     * Find latest evaluation for a vendor
     * @param vendorId Vendor identifier
     * @return Latest evaluation if exists
     */
    VendorEvaluation findFirstByVendorIdOrderByEvaluatedAtDesc(String vendorId);
    
    /**
     * Count evaluations by classification
     * @param classification Vendor classification
     * @return Count of evaluations
     */
    long countByClassification(Rule.VendorClassification classification);
}
