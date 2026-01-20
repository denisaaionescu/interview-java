package com.inginerie.software.ejb;

import com.inginerie.software.common.SettingDto;
import com.inginerie.software.entities.Setting;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class SettingBean {
    private static final Logger LOG = Logger.getLogger(SettingBean.class.getName());
    private static final DateTimeFormatter DISPLAY_DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    private static final DateTimeFormatter STORAGE_DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    @PersistenceContext
    private EntityManager entityManager;

    public List<SettingDto> getAllSettingsFormated() {
        LOG.info("Fetching all settings from database.");
        List<SettingDto> settingDtos = new ArrayList<>();

        List<Setting> settings = entityManager.createQuery("SELECT s FROM Setting s", Setting.class).getResultList();
        for (Setting setting : settings) {
            String formattedValue = formatValueForDisplay(setting.getKey(), setting.getValue());
            settingDtos.add(new SettingDto(
                    setting.getId(),
                    setting.getKey(),
                    formattedValue
            ));
        }
        return settingDtos;
    }

    private String formatValueForDisplay(String key, String value) {
        LOG.info("Formatting value for key: " + key + " with value: " + value);
        if (key.toLowerCase().contains("deadline")) {
            LocalDate date = LocalDate.parse(value, STORAGE_DATE_FORMAT);
            return date.format(DISPLAY_DATE_FORMAT);
        } else {
            return value;
        }
    }

    public void updateSetting(String key, String displayValue) {
        String storageValue = formatValueForStorage(key, displayValue);
        try {
            Setting setting = entityManager.createQuery(
                    "SELECT s FROM Setting s WHERE s.key = :key", Setting.class)
                    .setParameter("key", key)
                    .getSingleResult();
            setting.setValue(storageValue);
        } catch (Exception e) {
            LOG.warning("Setting with key " + key + " not found for update.");
        }
    }

    private String formatValueForStorage(String key, String displayValue) {
//        TODO
        return null;
    }
}
