package com.example.qlsp_BTJ2EE5.reponsitory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.qlsp_BTJ2EE5.model.Category;

@Repository
public interface CategoryReponsitory extends JpaRepository<Category, Integer> {
}
