package br.com.giovannafiuza.cadastrospring.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.giovannafiuza.cadastrospring.domain.Car;

public interface CarRepository extends JpaRepository<Car, Long> {
}
