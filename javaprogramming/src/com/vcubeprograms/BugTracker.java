package com.vcubeprograms;

public class BugTracker {
	int bugId;
	String applicationName;
	String title;
	String priority;
	String severity;
	String status;
	String developer;
	
	int getBugId() {
		return bugId;
	}
	String getApplicationName() {
		return applicationName;
	}
	String getBugTitle() {
		return title;
	}
	String getSeverity() {
		return severity;
	}
	String getPriority() {
		return priority;
	}
	String getStatus() {
		return status;
	}
	String getAssignedDeveloper() {
		return developer;
	}
    void assignToDeveloper(int bugId, String assigneddevName) {

        if (this.bugId == bugId) {
            developer=assigneddevName;
            updateStatus("In Development");
        } else {
            System.out.println("Bug ID not found");
        }
    }
    void updateStatus(String newStatus) {
    	newStatus=status;
    }
    void display() {
    	System.out.println("Bug ID              : " + getBugId());
        System.out.println("Application Name    : " + getApplicationName());
        System.out.println("Bug Title           : " + getBugTitle());
        System.out.println("Severity            : " + getSeverity());
        System.out.println("Priority            : " + getPriority());
        System.out.println("Status              : " + getStatus());
        System.out.println("Assigned Developer  : " + getAssignedDeveloper());
    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BugTracker b1=new BugTracker();
		 b1.bugId = 101;
	     b1.applicationName = "Banking Application";
	     b1.title = "Login button not working";
	     b1.severity = "High";
	     b1.priority = "Critical";
	     b1.status = "Open";
	     b1.developer = "Not Assigned";
	     b1.assignToDeveloper(101, "Ravi");
	     b1.display();
	}

}
