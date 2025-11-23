package sn.master1.springboot.repository;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import sn.master1.springboot.entity.Document;
import sn.master1.springboot.entity.Employee;

import java.util.List;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Integer> , JpaSpecificationExecutor<Document> {

}
