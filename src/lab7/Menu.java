package lab7;

import package.student
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Menu{
	 private static final String Student = null;
	 Set<Menu> set = new HashSet<>();
	 public void addStudent1(Student s) {
     set.add(Student);
     System.out.println("Set contents: " + set);
     public void removeStudent1(String studentId) {
     set.remove(Student);
     System.out.println("After removing Student: " + set);
 }
     }
	 }

	
	//public Student findStudent(String studentId) {
	//	} // оюутан хайх
	//public void printAllStudents() {
	//	} // бүх оюутны мэдээллийг хэвлэх
	//public void sortByName() {
	//	} // нэрээр эрэмбэлэх
public static void main(String[] args) {
    Student mystudentname = new Student("Tergel");
    Student mystudentage= new Student("20");
    Student mystudentId= new Student("20");
    System.out.println(mystudentname); 
    System.out.println(mystudentage); 
    System.out.println(mystudentId); 
}