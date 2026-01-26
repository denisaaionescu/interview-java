package com.inginerie.software.ejb;

import com.inginerie.software.common.Status;
import com.inginerie.software.common.pagination.ItemsPerPage;
import com.inginerie.software.common.pagination.Pagination;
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

    @Inject
    RoleBean roleBean;

    @Inject
    UserBean userBean;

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

            entityManager.persist(cp);
            entityManager.flush();
            entityManager.refresh(cp);
            entityManager.refresh(user);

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


    public List<CompanyTableDto> getSortedCompanyList() {
        LOG.info("getSortedCompanyList");
        List<CompanyTableDto> companies = new ArrayList<>();
        try {
            TypedQuery<CompanyProfile> typedQuery =
                    entityManager.createQuery("SELECT c FROM CompanyProfile c JOIN FETCH c.user ORDER BY c.user.status, c.name", CompanyProfile.class);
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

    public CompanyListViewDto getCompanyListView(int currentPage, String searchValue, String userEmail) {

//        get company list
        List<CompanyTableDto> companies = getSortedCompanyList();

//        filter
        List<String> fieldsToSearch = List.of("representativeFirstName", "representativeLastName", "companyName");
        List<CompanyTableDto> filteredCompanies = helperBean.getFilteredList(companies, fieldsToSearch, searchValue);

//        filter by role
        String userRole = roleBean.getRoleByEmail(userEmail);
        List<CompanyTableDto> filteredCompaniesByUserRole = filterCompaniesByRole(filteredCompanies, userRole);

//        paginate
        List<CompanyTableDto> paginatedCompanies = helperBean.getPaginatedList(filteredCompaniesByUserRole, currentPage, ItemsPerPage.COMPANIES_ON_PAGE);

        return new CompanyListViewDto(
                paginatedCompanies,
                new Pagination(
                        currentPage,
                        helperBean.calculateTotalPages(filteredCompanies.size(), ItemsPerPage.COMPANIES_ON_PAGE)
                )
        );
    }

    public List<CompanyTableDto> filterCompaniesByRole(List<CompanyTableDto> companies, String userRole) {
        if (userRole.equals("ADMIN") || userRole.equals("DEPARTMENT_REPRESENTATIVE")) {
            return companies;
        }

//        companies can't see any other company
        if (userRole.equals("COMPANY_REPRESENTATIVE")) {
            return new ArrayList<>();
        }

        List<CompanyTableDto> filteredCompanies = new ArrayList<>();

        for (CompanyTableDto company : companies) {
//            students can see only approved companies
            if (userRole.equals("STUDENT")) {
                if (company.getCompanyStatus() == Status.APPROVED) {
                    filteredCompanies.add(company);
                }
            }
        }

        return filteredCompanies;
    }

    public void deleteAllCompanies() {
        try {
            List<Long> companyIds = entityManager.createQuery(
                            "SELECT u.id FROM User u WHERE u.email IN (" +
                                    "SELECT r.userEmail FROM Role r WHERE r.roleName = 'COMPANY_REPRESENTATIVE')", Long.class)
                    .getResultList();

            LOG.info("Found " + companyIds.size() + " companies to delete.");

            for (Long id : companyIds) {
                userBean.deleteUserAccount(id);
            }

            entityManager.flush();
            LOG.info("All companies deleted successfully.");
        } catch (Exception ex) {
            LOG.severe("Error deleting companies: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }

    public void deleteAllDepartments(String currentAdminEmail) {
        LOG.info("Starting deleteAllDepartments...");
        try {
            List<Long> depIds = entityManager.createQuery(
                            "SELECT u.id FROM User u WHERE u.email IN " +
                                    "(SELECT r.userEmail FROM Role r WHERE r.roleName = 'DEPARTMENT_REPRESENTATIVE') " +
                                    "AND u.email <> :email", Long.class)
                    .setParameter("email", currentAdminEmail)
                    .getResultList();

            for (Long id : depIds) {
                userBean.deleteUserAccount(id);
            }
            LOG.info("Deleted " + depIds.size() + " department representatives.");
        } catch (Exception ex) {
            LOG.severe("Error deleting departments: " + ex.getMessage());
            throw new EJBException(ex);
        }
    }
}
