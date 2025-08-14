/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2.dao;

import com.Gabriel.Caso2.domain.Constante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConstanteDao extends JpaRepository<Constante,Long> {
    
    public Constante findByAtributo(String stributo);
}

