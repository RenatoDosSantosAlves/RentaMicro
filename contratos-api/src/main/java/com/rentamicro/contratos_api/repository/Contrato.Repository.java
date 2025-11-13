package com.rentamicro.contratos_api.repository;

import com.rentamicro.contratos_api.model.Contrato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long>{

    //Metodo customizado JPA/SQL
    Contrato findByNumeroContrato(String numeroContrato);
}


