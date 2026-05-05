package br.com.supermarket.v1.repository;

import br.com.supermarket.v1.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BranchRepository extends JpaRepository<Branch, Long> {
}
