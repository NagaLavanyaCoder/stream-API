package com.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;


class SalaryComparator implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
		// TODO Auto-generated method stub
		return Double.compare(o1.getSalary(),o2.getSalary());
	}
	
}

public class ComparatorCode {
	public static void main(String args[]) {
		Employee emp1 = new Employee(1, "naga", 18, 25000);
		Employee emp2 = new Employee(5, "ajay", 19, 65000);
		Employee emp3 = new Employee(8, "surendra",11, 75000);
		Employee emp4 = new Employee(2, "lakshmi", 45,35000);
		Employee emp5 = new Employee(6, "lavanya",60, 95000);
		Employee emp6 = new Employee(10, "om", 32, 85000);
		
		
		Employee emp7 = new Employee(1, "naga", 50, 25000);
		
		List<Employee> list = new ArrayList<>();
		
		
		list.add(emp1);
		list.add(emp2);
		list.add(emp3);
		list.add(emp4);
		list.add(emp5);
		list.add(emp6);
		
//		Collections.sort(list);
//		Collections.sort(list, new SalaryComparator());
//		Collections.sort(list, new Comparator<Employee>() {
//
//			@Override
//			public int compare(Employee o1, Employee o2) {
//				return Integer.compare(o1.getAge(), o2.getAge());
//			}
//		});
		
		//Collections.sort(list, (a , b) -> Integer.compare(a.getAge(), b.getAge()));
		
//		list.sort(Comparator.comparing(ee -> ee.getSalary()));
		list.sort(Comparator.comparing((Employee ee) -> ee.getSalary()).reversed());
		
		list.sort(Comparator.comparing(ee -> ee.getName()));

		
		
		for(Employee emp : list) {
			
			System.out.println("id ::" + emp.getId() + " name ::" + emp.getName() + " Age ::" + emp.getAge() + " salary :: " + emp.getSalary());
		}
		
		
		System.out.println(emp1 == emp7);
		System.out.println(emp1.equals(emp7));
	}
}
