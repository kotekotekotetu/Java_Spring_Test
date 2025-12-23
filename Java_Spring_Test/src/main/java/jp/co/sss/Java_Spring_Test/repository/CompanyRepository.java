package jp.co.sss.Java_Spring_Test.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import jp.co.sss.Java_Spring_Test.entity.Company;

/**
 * 会社リポジトリ
 */
public interface CompanyRepository extends JpaRepository<Company, Integer> {
}
