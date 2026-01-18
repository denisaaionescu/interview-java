package com.inginerie.software.ejb;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.logging.Logger;

@Stateless
public class SettingBean {
    private static Logger logger = Logger.getLogger(SettingBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

}
