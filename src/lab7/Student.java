package lab7;

class Student {
	
	private String name;
	private int age;
	private String Id;
	
	public Student(String name, int age, String Id){
		 this.name = name ;
         this.age = age;
         this.Id = Id ;
	}
	public String toString() {
		 return "Oyutni data: {'StudentCode':'" + Id + "', 'age': '" + String.valueOf(age) + "', 'name':'" + name +"'}" ;
	}
	//"Oyutni data: {'StudentCode':'B251940127','age':'22','name':'Nomin-Erdene'}"
}
	