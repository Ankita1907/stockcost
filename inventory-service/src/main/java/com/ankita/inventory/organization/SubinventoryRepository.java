package com.ankita.inventory.organization;
import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SubinventoryRepository extends JpaRepository<Subinventory,Long> {

    boolean existsByOrganizationIdAndCode(Long organization_id, String code);
    List<Subinventory> findByOrganizationId(Long organization_id);
    Optional<Subinventory> findByIdAndOrganizationId(Long id, Long organization_id);
    
}
