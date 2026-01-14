//package com.inginerie.software.ejb;
//
//import com.inginerie.software.common.Status;
//import com.inginerie.software.entities.CompanyProfile;
//import com.inginerie.software.entities.Role;
//import com.inginerie.software.entities.User;
//import jakarta.annotation.PostConstruct;
//import jakarta.ejb.EJBException;
//import jakarta.ejb.Singleton;
//import jakarta.ejb.Startup;
//import jakarta.inject.Inject;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.NoResultException;
//import jakarta.persistence.PersistenceContext;
//
//import java.util.logging.Logger;
//
//@Singleton
//@Startup
//public class CompanyDataSeeder {
//    private static final Logger LOG = Logger.getLogger(CompanyDataSeeder.class.getName());
//
//    @Inject
//    CompanyBean companyBean;
//
//    @Inject
//    UserBean userBean;
//
//    @PersistenceContext
//    EntityManager em;
//
//    @PostConstruct
//    public void init() {
//        try {
//            LOG.info("Starting company data seeding...");
//
//            // Check if companies already exist to prevent duplicates
//            if (findCompanyByName("Microsoft") != null) {
//                LOG.info("Companies already seeded, skipping...");
//                return;
//            }
//
//            // Create 15 NEW company profiles (different from DataSeeder: Google, Continental, Bitdefender, Adobe, TechCorp)
//            createCompanyWithRepresentative(
//                    "Microsoft", "Technology", "https://microsoft.com",
//                    "Leading technology company specializing in software, services, and solutions.",
//                    "John", "Smith", "john.smith@microsoft.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Amazon", "E-commerce & Cloud Computing", "https://amazon.com",
//                    "Global leader in e-commerce and cloud computing services through AWS.",
//                    "Sarah", "Johnson", "sarah.johnson@amazon.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Meta", "Social Media & Technology", "https://meta.com",
//                    "Technology company focused on building the future of connection and community.",
//                    "David", "Williams", "david.williams@meta.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Apple", "Consumer Electronics", "https://apple.com",
//                    "Innovative company creating cutting-edge consumer electronics and software.",
//                    "Emily", "Brown", "emily.brown@apple.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Netflix", "Streaming & Entertainment", "https://netflix.com",
//                    "World's leading streaming entertainment service with award-winning content.",
//                    "Michael", "Davis", "michael.davis@netflix.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Tesla", "Automotive & Energy", "https://tesla.com",
//                    "Revolutionary company in electric vehicles and sustainable energy solutions.",
//                    "Jessica", "Martinez", "jessica.martinez@tesla.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "IBM", "Technology & Consulting", "https://ibm.com",
//                    "Global technology and innovation company providing integrated solutions.",
//                    "Robert", "Garcia", "robert.garcia@ibm.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Oracle", "Database & Cloud Solutions", "https://oracle.com",
//                    "Enterprise software company specializing in database and cloud technologies.",
//                    "Lisa", "Rodriguez", "lisa.rodriguez@oracle.com", Status.PENDING
//            );
//
//            createCompanyWithRepresentative(
//                    "SAP", "Enterprise Software", "https://sap.com",
//                    "Leading provider of enterprise application software and business solutions.",
//                    "Daniel", "Wilson", "daniel.wilson@sap.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Salesforce", "CRM & Cloud Services", "https://salesforce.com",
//                    "Cloud-based customer relationship management platform leader.",
//                    "Jennifer", "Moore", "jennifer.moore@salesforce.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Intel", "Semiconductor Manufacturing", "https://intel.com",
//                    "World leader in semiconductor chip manufacturing and computing innovation.",
//                    "Christopher", "Taylor", "christopher.taylor@intel.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "NVIDIA", "Graphics & AI Technology", "https://nvidia.com",
//                    "Pioneer in GPU technology and artificial intelligence computing platforms.",
//                    "Amanda", "Anderson", "amanda.anderson@nvidia.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Cisco", "Networking & Communications", "https://cisco.com",
//                    "Global leader in networking hardware, software, and telecommunications.",
//                    "Matthew", "Thomas", "matthew.thomas@cisco.com", Status.PENDING
//            );
//
//            createCompanyWithRepresentative(
//                    "Spotify", "Music Streaming", "https://spotify.com",
//                    "Leading audio streaming platform with millions of songs and podcasts.",
//                    "Ashley", "Jackson", "ashley.jackson@spotify.com", Status.APPROVED
//            );
//
//            createCompanyWithRepresentative(
//                    "Ubisoft", "Game Development", "https://ubisoft.com",
//                    "International video game publisher and developer of popular franchises.",
//                    "Ryan", "White", "ryan.white@ubisoft.com", Status.APPROVED
//            );
//
//            LOG.info("Company data seeding finished successfully. Added 15 companies.");
//        } catch (Exception ex) {
//            LOG.severe("Error during company data seeding: " + ex.getMessage());
//            throw new EJBException(ex);
//        }
//    }
//
//    private void createCompanyWithRepresentative(String companyName, String domain, String website,
//                                                  String description, String firstName, String lastName,
//                                                  String email, Status status) {
//        try {
//            // Create user representative first (without company profile)
//            userBean.createUser(firstName, lastName, email, "password123", null, status);
//
//            // Find the created user
//            User user = findUserByEmail(email);
//            if (user == null) {
//                LOG.warning("Failed to create user for company: " + companyName);
//                return;
//            }
//
//            // Create company profile with the user's ID
//            companyBean.createCompanyProfile(companyName, domain, website, description, user.getId());
//
//            // Create role for the user
//            Role role = new Role();
//            role.setRoleName("COMPANY_REPRESENTATIVE");
//            role.setUserEmail(user.getEmail());
//            em.persist(role);
//
//            LOG.info("Created company: " + companyName + " with representative: " + firstName + " " + lastName);
//        } catch (Exception ex) {
//            LOG.warning("Error creating company " + companyName + ": " + ex.getMessage());
//            // Continue with next company instead of failing completely
//        }
//    }
//
//    private CompanyProfile findCompanyByName(String name) {
//        try {
//            return em.createQuery("SELECT c FROM CompanyProfile c WHERE c.name = :name", CompanyProfile.class)
//                    .setParameter("name", name)
//                    .getSingleResult();
//        } catch (NoResultException nre) {
//            return null;
//        }
//    }
//
//    private User findUserByEmail(String email) {
//        try {
//            return em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
//                    .setParameter("email", email)
//                    .getSingleResult();
//        } catch (NoResultException nre) {
//            return null;
//        }
//    }
//}
//
