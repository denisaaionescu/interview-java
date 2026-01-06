package com.inginerie.software.ejb;

import com.inginerie.software.common.CompanyProfileDto;
import com.inginerie.software.entities.CompanyProfile;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@Stateless
public class CompanyBean {
    private static final Logger LOG = Logger.getLogger(CompanyBean.class.getName());

    @PersistenceContext
    EntityManager entityManager;

    public List<CompanyProfileDto> findAllCompanies() {
        try {
            TypedQuery<CompanyProfile> query = entityManager.createQuery(
                    "SELECT c FROM CompanyProfile c", CompanyProfile.class);
            List<CompanyProfile> companies = query.getResultList();
            List<CompanyProfileDto> dtos = new ArrayList<>();
            for (CompanyProfile c : companies) {
                dtos.add(new CompanyProfileDto(
                        c.getId(),
                        c.getName(),
                        c.getDomain(),
                        c.getStatus()
                ));
            }
            return dtos;
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public CompanyProfileDto findCompanyById(Long id) {
        try {
            CompanyProfile c = entityManager.find(CompanyProfile.class, id);
            if (c == null) return null;
            return new CompanyProfileDto(
                    c.getId(),
                    c.getName(),
                    c.getDomain(),
                    c.getStatus()
            );
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private List<CompanyProfileDto> copyCompaniesToDto(List<CompanyProfile> companies) {
        List<CompanyProfileDto> dtos = new ArrayList<>();
        for (CompanyProfile c : companies) {
            dtos.add(new CompanyProfileDto(
                    c.getId(),
                    c.getName(),
                    c.getDomain(),
                    c.getStatus()
            ));
        }
        return dtos;
    }
}
