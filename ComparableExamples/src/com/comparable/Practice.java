package com.comparable;

import java.util.Comparator;

public class Practice implements Comparator<Practice> {

	private String name;
	private int age;
	private int id;

	public Practice(String name, int age, int id) {
		super();
		this.name = name;
		this.age = age;
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}


	// Anonymous Inner class
	public static Comparator<Practice> NameCompare = new Comparator<Practice>() {
		@Override
		public int compare(Practice o1, Practice o2) {
			return o1.name.compareTo(o2.name);
		}
	};

	public static Comparator<Practice> Custom = new Comparator<Practice>() {
		@Override
		public int compare(Practice o1, Practice o2) {
			 if(o1.age - o2.age != 0)
				 return o1.age-o2.age;
			 return o1.name.compareTo(o2.name);
		}
	};

	@Override
	public int compare(Practice o1, Practice o2) {
		return o1.id - o2.id;
	}

	@Override
	public String toString() {
		return "Practice [name=" + name + ", age=" + age + ", id=" + id + "]";
	}

}
