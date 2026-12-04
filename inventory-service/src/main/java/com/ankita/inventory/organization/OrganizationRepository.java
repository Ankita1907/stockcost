package com.ankita.inventory.organization;


import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationRepository extends JpaRepository<Organization,Long> {

    boolean existsByCode(String code);
    Optional<Organization> findByCode(String code);
    
}
