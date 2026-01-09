//package com.inginerie.software.ejb;
//
//import com.inginerie.software.common.Status;
//import com.inginerie.software.entities.CompanyProfile;
//import com.inginerie.software.entities.Role;
//import com.inginerie.software.entities.Student;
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
//import java.util.Calendar;
//import java.util.Date;
//import java.util.List;
//import java.util.logging.Logger;
//
//@Singleton
//@Startup
//public class DataSeeder {
//    private static final Logger LOG = Logger.getLogger(DataSeeder.class.getName());
//
//    @Inject
//    CompanyBean companyBean;
//
//    @Inject
//    UserBean userBean;
//
//    @Inject
//    StudentBean studentBean;
//
//    @Inject
//    PositionBean positionBean;
//
//    @Inject
//    ApplicationBean applicationBean;
//
//    @PersistenceContext
//    EntityManager em;
//
//    @PostConstruct
//    public void init() {
//        try {
//            LOG.info("Starting data seeding...");
//
//            // 1) Create some company profiles
//            companyBean.createCompanyProfile("Google", "Technology", "https://google.com", "Google description");
//            companyBean.createCompanyProfile("Continental", "Automotive", "https://continental.com", "Continental description");
//            companyBean.createCompanyProfile("Bitdefender", "Cybersecurity", "https://bitdefender.ro", "Bitdefender description");
//            companyBean.createCompanyProfile("Adobe", "Design Software", "https://adobe.com", "Adobe description");
//            companyBean.createCompanyProfile("TechCorp Solutions", "Software Development", "www.techcorp.com", "TechCorp profile description");
//
//            // Helper to fetch company profile by name
//            CompanyProfile google = findCompanyByName("Google");
//            CompanyProfile continental = findCompanyByName("Continental");
//            CompanyProfile bitdefender = findCompanyByName("Bitdefender");
//            CompanyProfile adobe = findCompanyByName("Adobe");
//            CompanyProfile techcorp = findCompanyByName("TechCorp Solutions");
//
//            // 2) Create company representative users (using UserBean.createUser)
//            userBean.createUser("Andrei", "Ionescu", "andrei.i@google.com", "pass", google != null ? google.getId() : null, Status.APPROVED);
//            userBean.createUser("Elena", "Popescu", "elena.p@continental.ro", "pass", continental != null ? continental.getId() : null, Status.APPROVED);
//            userBean.createUser("Mihai", "Dumitru", "mihai.d@bitdefender.com", "pass", bitdefender != null ? bitdefender.getId() : null, Status.PENDING);
//            userBean.createUser("Laura", "Georgescu", "laura.g@adobe.com", "pass", adobe != null ? adobe.getId() : null, Status.APPROVED);
//            userBean.createUser("Ana", "Ionescu", "ana.ionescu@techcorp.com", "pass", techcorp != null ? techcorp.getId() : null, Status.APPROVED);
//
//            // Fetch users by email to get their IDs (roles will be assigned by the security realm but we persist role records with email)
//            User andrei = findUserByEmail("andrei.i@google.com");
//            User elena = findUserByEmail("elena.p@continental.ro");
//            User mihai = findUserByEmail("mihai.d@bitdefender.com");
//            User laura = findUserByEmail("laura.g@adobe.com");
//            User ana = findUserByEmail("ana.ionescu@techcorp.com");
//
//            // Persist simple Role records referencing user emails so the DB has roles table entries
//            if (andrei != null) {
//                Role r = new Role(); r.setRoleName("COMPANY_REPRESENTATIVE"); r.setUserEmail(andrei.getEmail()); em.persist(r);
//            }
//            if (elena != null) {
//                Role r = new Role(); r.setRoleName("COMPANY_REPRESENTATIVE"); r.setUserEmail(elena.getEmail()); em.persist(r);
//            }
//            if (mihai != null) {
//                Role r = new Role(); r.setRoleName("COMPANY_REPRESENTATIVE"); r.setUserEmail(mihai.getEmail()); em.persist(r);
//            }
//            if (laura != null) {
//                Role r = new Role(); r.setRoleName("COMPANY_REPRESENTATIVE"); r.setUserEmail(laura.getEmail()); em.persist(r);
//            }
//
//            // 4) Create a student (based on Profile servlet sample)
//            // Create student via StudentBean (use field-based create)
//            studentBean.createStudent(
//                    "Maria",
//                    "Popescu",
//                    "maria.popescu@student.upt.ro",
//                    "Computer Science",
//                    2,
//                    "Passionate about software development and eager to learn new technologies.",
//                    null,
//                    null
//            );
//
//            // persist role for Maria student
//            com.inginerie.software.entities.Student persistedStudent = findStudentByEmail("maria.popescu@student.upt.ro");
//            if (persistedStudent != null) {
//                Role r = new Role(); r.setRoleName("STUDENT"); r.setUserEmail(persistedStudent.getEmail()); em.persist(r);
//            }
//
//            // 5) Create positions for TechCorp (using PositionBean.createPosition)
//            Calendar cal = Calendar.getInstance();
//            cal.set(2025, Calendar.DECEMBER, 31);
//            Date d1 = cal.getTime();
//            cal.set(2026, Calendar.JANUARY, 15);
//            Date d2 = cal.getTime();
//            cal.set(2025, Calendar.NOVEMBER, 30);
//            Date d3 = cal.getTime();
//            cal.set(2025, Calendar.OCTOBER, 20);
//            Date d4 = cal.getTime();
//            cal.set(2026, Calendar.FEBRUARY, 28);
//            Date d5 = cal.getTime();
//
//            if (ana != null) {
//                positionBean.createPosition(Status.APPROVED, "Software Engineering Intern", "", "", 3, d1, null, ana.getId());
//                positionBean.createPosition(Status.APPROVED, "Backend Developer Intern", "", "", 2, d2, null, ana.getId());
//                positionBean.createPosition(Status.PENDING, "Frontend Developer Intern", "", "", 1, d3, null, ana.getId());
//                positionBean.createPosition(Status.REJECTED, "Full Stack Developer Intern", "", "", 1, d4, null, ana.getId());
//                positionBean.createPosition(Status.APPROVED, "DevOps Engineer Intern", "", "", 1, d5, null, ana.getId());
//            }
//
//            // 6) Optionally create applications linking Maria to one of the positions
//            // Find a position created above
//            List<com.inginerie.software.entities.Position> positions = em.createQuery("SELECT p FROM Position p WHERE p.user.id = :uid", com.inginerie.software.entities.Position.class)
//                    .setParameter("uid", ana != null ? ana.getId() : -1L)
//                    .getResultList();
//            if (!positions.isEmpty()) {
//                Long positionId = positions.get(0).getId();
//                // find persisted Student entity to get student id
//                com.inginerie.software.entities.Student persistedStudent2 = findStudentByEmail("maria.popescu@student.upt.ro");
//                if (persistedStudent2 != null) {
//                    Long studentId = persistedStudent2.getId();
//                    applicationBean.createApplication(positionId, studentId, null, null, Status.PENDING, new Date(), null);
//                }
//            }
//
//            LOG.info("Data seeding finished.");
//        } catch (Exception ex) {
//            throw new EJBException(ex);
//        }
//    }
//
//    private com.inginerie.software.entities.Student findStudentByEmail(String email) {
//        try {
//            return em.createQuery("SELECT s FROM Student s WHERE s.email = :email", com.inginerie.software.entities.Student.class)
//                    .setParameter("email", email)
//                    .getSingleResult();
//        } catch (NoResultException nre) {
//            return null;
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
