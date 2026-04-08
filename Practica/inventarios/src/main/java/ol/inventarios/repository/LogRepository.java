package ol.inventarios.repository;

import java.math.BigInteger;

import org.springframework.data.jpa.repository.JpaRepository;

import ol.inventarios.entity.LogApi;

public interface LogRepository extends JpaRepository<LogApi, BigInteger> {

}
