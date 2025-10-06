package com.zosh;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zosh.model.Category;

@Repository
public interface CategoryRepository  extends JpaRepository<Category, Long>{

	Set<Category>findBysalonId(Long SalonId);
}
