package com.Sanika;
class Students {
	private String name;
	private String age;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAge() {
		return age;
	}
	public void setAge(String age) {
		this.age = age;
	}
}

public class Encapsulation {
Students s= new Students();
s.setName("Sanika");
s.setAge(21);
System.out.println(s.getName());
System.out.println(s.getAge());

}
w