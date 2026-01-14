package com.inginerie.software.ejb;

import com.inginerie.software.common.CompanyProfileDto;
import com.inginerie.software.entities.CompanyProfile;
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

    public List<CompanyProfileDto> findAllCompanyProfiles() {
        try {
            TypedQuery<CompanyProfile> query = entityManager.createQuery("SELECT c FROM CompanyProfile c", CompanyProfile.class);
            List <CompanyProfile> companies = query.getResultList();
            return copyCompanyProfilesToDto(companies);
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

    public CompanyProfile findCompanyProfileByName(String name) {
        try {
            return entityManager.createQuery("Select c.id from CompanyProfile c where c.name = :name", CompanyProfile.class)
                    .setParameter("name", name)
                    .getSingleResult();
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
            CompanyProfileDto dto = new CompanyProfileDto(
                    cp.getId(),
                    cp.getName(),
                    cp.getDomain(),
                    cp.getWebsite(),
                    cp.getDescription()
            );
            dtos.add(dto);
        }
        return dtos;
    }

    public void createCompanyProfile(String name, String domain, String website, String description, Long representativeId) {
        try {
            CompanyProfile cp = new CompanyProfile();
            cp.setName(name);
            cp.setDomain(domain);
            cp.setWebsite(website);
            cp.setDescription(description);

            User user = entityManager.find(User.class, representativeId);
            user.setCompanyProfile(cp);
            cp.setUser(user);

            entityManager.persist(cp);
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }

    public void updateCompanyProfile(Long id, String name, String domain, String website, String description) {
        try {
            CompanyProfile cp = entityManager.find(CompanyProfile.class, id);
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
            CompanyProfile cp = entityManager.find(CompanyProfile.class, id);
            if (cp != null) {
                entityManager.remove(cp);
            }
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }



}
