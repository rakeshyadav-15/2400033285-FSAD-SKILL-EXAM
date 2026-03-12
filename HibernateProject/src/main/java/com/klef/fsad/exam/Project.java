package com.klef.fsad.exam;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Project Entity Class
 * Maps to the 'projects' table in the 'fsadexam' database.
 *
 * Package : com.klef.fsad.exam
 * Author  : KLEF FSAD Student
 */

@Entity
@Table(name = "projects")
public class Project {

    // ─── Primary Key ───────────────────────────────────────────────────────────

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // Auto-increment
    @Column(name = "project_id")
    private int id;

    // ─── Core Attributes ───────────────────────────────────────────────────────

    @Column(name = "project_name", nullable = false, length = 150)
    private String name;

    @Column(name = "project_description", length = 500)
    private String description;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "status", nullable = false, length = 50)
    private String status;          // e.g. "Planned", "In Progress", "Completed", "On Hold"

    @Column(name = "budget")
    private double budget;

    @Column(name = "team_lead", length = 100)
    private String teamLead;

    @Column(name = "department", length = 100)
    private String department;

    @Column(name = "priority", length = 20)
    private String priority;        // e.g. "Low", "Medium", "High", "Critical"

    // ─── Constructors ──────────────────────────────────────────────────────────

    /** No-arg constructor required by Hibernate */
    public Project() {}

    /** Full constructor (id excluded – auto-generated) */
    public Project(String name, String description, LocalDate startDate,
                   LocalDate endDate, String status, double budget,
                   String teamLead, String department, String priority) {
        this.name        = name;
        this.description = description;
        this.startDate   = startDate;
        this.endDate     = endDate;
        this.status      = status;
        this.budget      = budget;
        this.teamLead    = teamLead;
        this.department  = department;
        this.priority    = priority;
    }

    // ─── Getters & Setters ─────────────────────────────────────────────────────

    public int getId()                      { return id; }
    public void setId(int id)               { this.id = id; }

    public String getName()                 { return name; }
    public void setName(String name)        { this.name = name; }

    public String getDescription()          { return description; }
    public void setDescription(String d)    { this.description = d; }

    public LocalDate getStartDate()         { return startDate; }
    public void setStartDate(LocalDate d)   { this.startDate = d; }

    public LocalDate getEndDate()           { return endDate; }
    public void setEndDate(LocalDate d)     { this.endDate = d; }

    public String getStatus()               { return status; }
    public void setStatus(String status)    { this.status = status; }

    public double getBudget()               { return budget; }
    public void setBudget(double budget)    { this.budget = budget; }

    public String getTeamLead()             { return teamLead; }
    public void setTeamLead(String t)       { this.teamLead = t; }

    public String getDepartment()           { return department; }
    public void setDepartment(String d)     { this.department = d; }

    public String getPriority()             { return priority; }
    public void setPriority(String p)       { this.priority = p; }

    // ─── toString ──────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        return "\n========== Project Details ==========" +
               "\n  ID          : " + id +
               "\n  Name        : " + name +
               "\n  Description : " + description +
               "\n  Start Date  : " + startDate +
               "\n  End Date    : " + endDate +
               "\n  Status      : " + status +
               "\n  Budget      : $" + budget +
               "\n  Team Lead   : " + teamLead +
               "\n  Department  : " + department +
               "\n  Priority    : " + priority +
               "\n=====================================\n";
    }
}
