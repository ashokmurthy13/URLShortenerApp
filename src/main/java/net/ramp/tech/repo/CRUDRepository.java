package net.ramp.tech.repo;

import net.ramp.tech.entity.UrlDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CRUDRepository extends JpaRepository<UrlDetails, Long> {

    UrlDetails findByShortCode(String shortCode);
}
