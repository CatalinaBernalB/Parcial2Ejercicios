package edu.co.icesi.examjpatemplate.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.co.icesi.examjpatemplate.entity.Bus;

@Repository
public interface IBusRepository extends JpaRepository<Bus, Integer>{
    List<Bus> findByRouteRouteName(String routeName);
    
}
