package Biy_daalt;

public class GPA_calculate {
	    private String name;
	    private String studentID;
	    private int totalCredits;
	    private double totalPoints;
	    private double gpa;

	    public GPA_calculate(String name, String studentID) {
	        this.name = name;
	        this.studentID = studentID;
	        this.totalCredits = 0;
	        this.totalPoints = 0.0;
	        this.gpa = 0.0;
	    }
	    public GPA_calculate(String name, String studentID, int totalCredits, double totalPoints) {
	        this.name = name;
	        this.studentID = studentID;
	        this.totalCredits = totalCredits;
	        this.totalPoints = totalPoints;
	        calculateGPA();
	    }

	    public void calculateGPA() {
	        if (totalCredits > 0) {
	            this.gpa = this.totalPoints / this.totalCredits;
	        } else {
	            this.gpa = 0.0;
	        }
	    }
	    public void displayInfo() {
	        System.out.println("--- Оюутны мэдээлэл ---");
	        System.out.println("Нэр: " + name);
	        System.out.println("ID: " + studentID);
	        System.out.println("Нийт кредит: " + totalCredits);
	        System.out.println("GPA: " + String.format("%.2f", gpa));
	    }
	}