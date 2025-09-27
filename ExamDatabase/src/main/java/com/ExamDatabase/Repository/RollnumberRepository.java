package com.ExamDatabase.Repository;

import com.ExamDatabase.Entity.RollNumber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RollnumberRepository extends JpaRepository<RollNumber, Long> {
}
