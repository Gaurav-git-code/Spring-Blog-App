package com.darknightcoder.blogging.repository;

import com.darknightcoder.blogging.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
