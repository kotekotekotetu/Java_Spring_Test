package jp.co.sss.Java_Spring_Test.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.Java_Spring_Test.entity.Category;

/**
 * カテゴリーリポジトリ
 */
public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
