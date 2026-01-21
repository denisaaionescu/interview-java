package com.inginerie.software.ejb;

import com.inginerie.software.common.company.CompanyListViewDto;
import com.inginerie.software.common.company.CompanyProfileDto;
import com.inginerie.software.common.company.CompanyTableDto;
import com.inginerie.software.entities.CompanyProfile;
import com.inginerie.software.entities.User;
import jakarta.ejb.EJBException;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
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

    @Inject
    HelperBean helperBean;

    public List<CompanyProfileDto> findAllCompanyProfiles() {
        try {
            TypedQuery<CompanyProfile> query = entityManager.createQuery("SELECT c FROM CompanyProfile c", CompanyProfile.class);
            List<CompanyProfile> companies = query.getResultList();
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

    private CompanyProfileDto copyCompanyProfileToDto(CompanyProfile cp) {
        return new CompanyProfileDto(
                cp.getId(),
                cp.getName(),
                cp.getDomain(),
                cp.getWebsite(),
                cp.getDescription()
        );
    }

    private List<CompanyProfileDto> copyCompanyProfilesToDto(List<CompanyProfile> companies) {
        List<CompanyProfileDto> dtos = new ArrayList<>();

        for (CompanyProfile cp : companies) {
            dtos.add(copyCompanyProfileToDto(cp));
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


    public int countAllCompanies() {
        try {
            Long count = entityManager.createQuery("SELECT COUNT(c) FROM CompanyProfile c", Long.class)
                    .getSingleResult();
            return count.intValue();
        } catch (Exception ex) {
            throw new EJBException(ex);
        }
    }


    public List<CompanyTableDto> getSortedCompanyList(int currentPage, int companiesOnPage) {
        LOG.info("getSortedCompanyList - currentPage: " + currentPage + ", companiesOnPage: " + companiesOnPage);
        List<CompanyTableDto> companies = new ArrayList<>();
        try {
            TypedQuery<CompanyProfile> typedQuery =
                    entityManager.createQuery("SELECT c FROM CompanyProfile c JOIN FETCH c.user ORDER BY c.user.status, c.name", CompanyProfile.class);
            typedQuery.setFirstResult((currentPage - 1) * companiesOnPage);
            typedQuery.setMaxResults(companiesOnPage);
            List<CompanyProfile> companyProfiles = typedQuery.getResultList();

            for (CompanyProfile cp : companyProfiles) {
                User user = cp.getUser();
                CompanyTableDto companyDto = new CompanyTableDto(
                        user.getId(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getEmail(),
                        user.getStatus(),
                        cp.getName(),
                        cp.getDomain()
                );
                companies.add(companyDto);
            }

        } catch (Exception ex) {
            throw new EJBException(ex);
        }
        return companies;
    }

    public CompanyListViewDto getCompanyListView(int firstPage, int companiesOnPage, int currentPage, String searchValue) {
        int companyProfileCount = countAllCompanies();
        int totalPages = (int) Math.ceil((float) companyProfileCount / companiesOnPage);

        if (totalPages <= 0) {
            currentPage = firstPage;
        } else {
            currentPage = Math.clamp(currentPage, firstPage, totalPages);
        }

        //            logica
//            aduci toate datele
//            filtrezi in fuctie de rol
//            filtrezi dupa searchvalue
//            faci paginare

        List<CompanyTableDto> companies = getSortedCompanyList(currentPage, companiesOnPage);
        List<String> fieldsToSearch = List.of("representativeFirstName", "representativeLastName", "companyName");
        List<CompanyTableDto> filteredCompanies = helperBean.getFilteredList(companies, fieldsToSearch, searchValue);


        return new CompanyListViewDto(
                filteredCompanies,
                currentPage,
                totalPages,
                companyProfileCount
        );
    }
}
