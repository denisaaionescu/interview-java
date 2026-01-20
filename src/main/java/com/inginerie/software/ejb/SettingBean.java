package com.inginerie.software.ejb;

import com.inginerie.software.common.SettingDto;
import com.inginerie.software.entities.Setting;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class SettingBean {
    private static final Logger LOG = Logger.getLogger(SettingBean.class.getName());

    @PersistenceContext
    private EntityManager entityManager;

    public List<SettingDto> getAllSettings() {
        List<SettingDto> settingDtos = new ArrayList<>();
        List<Setting> settings = entityManager.createQuery("SELECT s FROM Setting s", Setting.class).getResultList();
        for (Setting setting : settings) {
            settingDtos.add(new SettingDto(
                    setting.getId(),
                    setting.getKey(),
                    setting.getValue()
            ));
        }
        return settingDtos;
    }
}
