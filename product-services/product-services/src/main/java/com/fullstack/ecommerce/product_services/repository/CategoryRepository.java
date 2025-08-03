package com.fullstack.ecommerce.product_services.repository;

import com.fullstack.ecommerce.product_services.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Category findByName(String firstLevelCategory);


    @Query("SELECT c FROM Category c WHERE (c.name = :categoryName OR :categoryName IS NULL) " +
            "AND (c.parent_category.name = :parentName OR :parentName IS NULL)")
    Category findByNameAndParent(@Param("categoryName") String categoryName,
                                 @Param("parentName") String parentName);

    @Query("SELECT c FROM Category c WHERE (c.name = :categoryName OR :categoryName IS NULL) " +
            "AND (c.parent_category.name = :parentCategoryName OR :parentCategoryName IS NULL)" +
            "AND (c.parent_category.parent_category.name =:topParentCategoryName OR :topParentCategoryName IS NULL)"
    )
    Category findByNameAndParentNameAndTopParentName(@Param("categoryName") String categoryName,
                                                     @Param("parentCategoryName") String parentCategoryName,
                                                     @Param("topParentCategoryName") String topParentCategoryName);

    @Query("SELECT c.name FROM Category c WHERE c.id = :categoryId")
    String getCategoryName(@Param("categoryId") Long categoryId);



}
