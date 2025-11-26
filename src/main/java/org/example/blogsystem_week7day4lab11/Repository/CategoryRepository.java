package org.example.blogsystem_week7day4lab11.Repository;

import org.example.blogsystem_week7day4lab11.Model.Category;
import org.example.blogsystem_week7day4lab11.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Integer> {

    Category findCategoryById(Integer id);

    @Query("SELECT c FROM Category c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Category> searchCategoriesByNameKeyword(String name);

}
