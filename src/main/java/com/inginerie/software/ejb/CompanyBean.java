package com.inginerie.software.ejb;

import com.inginerie.software.common.CompanyProfile;
import com.inginerie.software.entities.User;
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
            TypedQuery<com.inginerie.software.entities.CompanyProfile> query = entityManager.createQuery("SELECT c FROM CompanyProfile c", com.inginerie.software.entities.CompanyProfile.class);
            List <com.inginerie.software.entities.CompanyProfile> companies = query.getResultList();
            return copyCompanyProfilesToDto(companies);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public com.inginerie.software.entities.CompanyProfile findCompanyProfileById(Long id) {
        try {
            return entityManager.find(com.inginerie.software.entities.CompanyProfile.class, id);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    private CompanyProfile copyCompanyProfileToDto(com.inginerie.software.entities.CompanyProfile cp) {
        return new CompanyProfile(
                cp.getName(),
                cp.getDomain(),
                cp.getWebsite(),
                cp.getDescription()
        );
    }

    private List<CompanyProfile> copyCompanyProfilesToDto(List<com.inginerie.software.entities.CompanyProfile> companies) {
        List<CompanyProfile> dtos = new ArrayList<>();

        for (com.inginerie.software.entities.CompanyProfile cp : companies) {
            dtos.add(copyCompanyProfileToDto(cp));
        }
        return dtos;
    }

    public void createCompanyProfile(String name, String domain, String website, String description,Long representativeId) {
        try {
            com.inginerie.software.entities.CompanyProfile cp = new com.inginerie.software.entities.CompanyProfile();
            cp.setName(name);
            cp.setDomain(domain);
            cp.setWebsite(website);
            cp.setDescription(description);

            User user=entityManager.find(User.class, representativeId);
            user.setCompanyProfile(cp);
            cp.setUser(user);

            entityManager.persist(cp);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updateCompanyProfile(Long id, String name, String domain, String website, String description) {
        try {
            com.inginerie.software.entities.CompanyProfile cp = entityManager.find(com.inginerie.software.entities.CompanyProfile.class, id);
            if (cp == null) return;

            cp.setName(name);
            cp.setDomain(domain);
            cp.setWebsite(website);
            cp.setDescription(description);

            entityManager.merge(cp);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void deleteCompanyProfile(Long id) {
        try {
            com.inginerie.software.entities.CompanyProfile cp = entityManager.find(com.inginerie.software.entities.CompanyProfile.class, id);
            if (cp != null) {
                entityManager.remove(cp);
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }



}
