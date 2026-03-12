package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import java.time.LocalDate;

/**
 * ClientDemo
 * ──────────
 * Demonstrates the two required Hibernate operations:
 *
 *   I.  Insert a new Project record into the database.
 *   II. View (retrieve) a Project record by its ID.
 *
 * Package  : com.klef.fsad.exam
 * Database : fsadexam
 * Table    : projects (auto-created by Hibernate via hbm2ddl.auto=update)
 */
public class ClientDemo {

    // ─── Entry Point ───────────────────────────────────────────────────────────

    public static void main(String[] args) {

        System.out.println("\n╔══════════════════════════════════════════════════╗");
        System.out.println("║   KLEF FSAD – Hibernate Project Demo             ║");
        System.out.println("║   Database : fsadexam                            ║");
        System.out.println("╚══════════════════════════════════════════════════╝\n");

        // ── Operation I : Insert a new Project ──────────────────────────────
        int generatedId = insertProject();

        // ── Operation II : View Project by ID ───────────────────────────────
        if (generatedId > 0) {
            viewProjectById(generatedId);
        }

        // ── Shutdown Hibernate ───────────────────────────────────────────────
        HibernateUtil.shutdown();
    }

    // ─── I. Insert Operation ───────────────────────────────────────────────────

    /**
     * Creates a new Project object, persists it to the database,
     * and returns the auto-generated primary key.
     *
     * @return the auto-generated project ID, or -1 on failure
     */
    public static int insertProject() {

        System.out.println("─────────────────────────────────────────────────");
        System.out.println(" Operation I : INSERT a new Project record");
        System.out.println("─────────────────────────────────────────────────");

        SessionFactory sf  = HibernateUtil.getSessionFactory();
        Session        session     = sf.openSession();
        Transaction    transaction = null;
        int            generatedId = -1;

        try {
            transaction = session.beginTransaction();

            // Build the Project persistent object
            Project project = new Project(
                "Smart Campus Management System",                         // name
                "An IoT-based system to automate campus infrastructure", // description
                LocalDate.of(2025, 1, 10),                               // startDate
                LocalDate.of(2025, 12, 31),                              // endDate
                "In Progress",                                           // status
                750000.00,                                               // budget (INR)
                "Dr. A. Ramesh",                                         // teamLead
                "Computer Science & Engineering",                        // department
                "High"                                                   // priority
            );

            // Persist the object – Hibernate generates the ID automatically
            session.save(project);
            transaction.commit();

            generatedId = project.getId();

            System.out.println("\n✔  Project inserted successfully!");
            System.out.println("   Auto-Generated Project ID : " + generatedId);

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            System.err.println("✘  Insert failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }

        return generatedId;
    }

    // ─── II. View / Select by ID ───────────────────────────────────────────────

    /**
     * Retrieves a Project from the database using its primary key (ID)
     * and prints the full details.
     *
     * @param projectId the auto-generated ID of the project to retrieve
     */
    public static void viewProjectById(int projectId) {

        System.out.println("\n─────────────────────────────────────────────────");
        System.out.println(" Operation II : VIEW Project record by ID = " + projectId);
        System.out.println("─────────────────────────────────────────────────");

        SessionFactory sf      = HibernateUtil.getSessionFactory();
        Session        session = sf.openSession();

        try {
            // session.get() returns the persistent object for the given ID
            // Returns null if no record is found (unlike load() which throws)
            Project project = session.get(Project.class, projectId);

            if (project != null) {
                System.out.println("\n✔  Record found:");
                System.out.println(project);          // uses Project.toString()
            } else {
                System.out.println("✘  No project found with ID: " + projectId);
            }

        } catch (Exception e) {
            System.err.println("✘  View failed: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
