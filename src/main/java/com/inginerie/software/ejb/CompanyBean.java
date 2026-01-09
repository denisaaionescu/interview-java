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

    public List<CompanyProfile> findAllCompanyProfiles() {
        try {
            TypedQuery<CompanyProfile> query = entityManager.createQuery("SELECT c FROM CompanyProfile c", CompanyProfile.class);
            return query.getResultList();
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public CompanyProfileDto copyCompanyProfileToDto(CompanyProfile cp) {
        return new CompanyProfileDto(
                cp.getId(),
                cp.getName(),
                cp.getDomain(),
                cp.getWebsite(),
                cp.getDescription()
        );
    }

    public List<CompanyProfileDto> copyCompanyProfilesToDto(List<CompanyProfile> companies) {
        List<CompanyProfileDto> dtos = new ArrayList<>();
        for (CompanyProfile cp : companies) {
            dtos.add(copyCompanyProfileToDto(cp));
        }
        return dtos;
    }

    public void createCompanyProfile(CompanyProfile companyProfile) {
        try {
            entityManager.persist(companyProfile);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updateCompanyProfile(CompanyProfile companyProfile) {
        try {
            entityManager.merge(companyProfile);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void deleteCompanyProfile(Long id) {
        try {
            CompanyProfile cp = entityManager.find(CompanyProfile.class, id);
            if (cp != null) {
                entityManager.remove(cp);
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public CompanyProfile findCompanyProfileById(Long id) {
        try {
            return entityManager.find(CompanyProfile.class, id);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }


}
