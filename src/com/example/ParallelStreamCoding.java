package com.example;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class ParallelStreamCoding {
	public static void main(String a[]) {

		List<String> names = new ArrayList<>(
				Arrays.asList("naga", "lavanya", "metla", "Ajay", "Raj", "Aman", "on" ,"Arha" ));


		names.parallelStream().filter(name -> name.startsWith("A"))
		.forEach(ele -> System.out.println(ele));


		//Given a list of integers, remove duplicates and sort them in desc order

		List<Integer> data = new ArrayList<>(Arrays.asList(5,3,1,3,2,5,4));



		List<Integer> dup = data.stream()
				.distinct()
				.sorted(Comparator.reverseOrder())
				.collect(Collectors.toList());

		System.out.println(dup);


		//find all odd numbes and return their squares

		List<Integer> numbers = new ArrayList<>(Arrays.asList(1,2,3,4,5));

		List<Integer> oddSquares = numbers.stream()
				.filter(num -> num % 2 != 0)
				.map(num -> num * num)
				.collect(Collectors.toList());

		System.out.println(oddSquares);



		//Get 2nd and 3rd elements from it and return them in a list
		List<Integer> numbers1 = new ArrayList<>(Arrays.asList(10,20,30,40,50));

		List<Integer> result = numbers1.stream()
				.skip(1)
				.limit(2)
				.collect(Collectors.toList());
		System.out.println(result);


		//Second Highest
		List<Integer> numbers2 = new ArrayList<>(Arrays.asList(20, 10, 10,45,30,45,5, 20));

		Optional<Integer> secondHighest = numbers2.stream()
				.distinct()
				.sorted(Comparator.reverseOrder())
				.skip(1)
				.findFirst();

		if(secondHighest.isPresent()) {
			System.out.println(secondHighest.get());
		}

		// divide numbers into even and odd
		List<Integer> numbers3 = new ArrayList<>(Arrays.asList(1,2,3,4,5));


		Map<Boolean, List<Integer>> res = numbers3.stream().collect(Collectors.partitioningBy(ele -> ele % 2 == 0));

		System.out.println(res);


		//longest String - max method
		List<String> strs = new ArrayList<>(Arrays.asList("java","SpringBoot", "RestAPI"));

		Optional<String> str = strs.stream()
				.max(Comparator.comparing(ele -> ele.length()));

		if(str.isPresent()) {
			System.out.println(str.get());
		}


		//employees whose sal is greater than 50000.
		Employee emp1 = new Employee(1, "naga", 18, 25000);
		Employee emp2 = new Employee(5, "ajay", 19, 65000);
		Employee emp3 = new Employee(8, "surendra",11, 75000);
		Employee emp4 = new Employee(2, "lakshmi", 45,35000);
		Employee emp5 = new Employee(6, "lavanya",60, 95000);
		Employee emp6 = new Employee(7, "om", 32, 85000);
		Employee emp8 = new Employee(8, "aman", 32, 85000);
		Employee emp9 = new Employee(9, "nithi", 32, 85000);
		Employee emp10 = new Employee(10, "katthi", 32, 85000);


		Employee emp7 = new Employee(11, "naga", 50, 25000);

		List<Employee> list = new ArrayList<>();


		list.add(emp1);
		list.add(emp2);
		list.add(emp3);
		list.add(emp4);
		list.add(emp5);
		list.add(emp6);
		list.add(emp7);
		list.add(emp8);
		list.add(emp9);
		list.add(emp10);

		List<String> nameslist = list.stream().filter(emp -> emp.getSalary() > 50000)
				.map(emp -> emp.getName())
				.collect(Collectors.toList());

		System.out.println(nameslist);


		//top two maest paid employees
		System.out.println("top two highest paid employees");

		List<Employee> emplists = list.stream()
				.sorted(Comparator.comparingDouble(emp -> ((Employee) emp).getSalary()).reversed())
				.limit(2)
				.collect(Collectors.toList());

		System.out.println(emplists);

		//sort basis on salary and name
		System.out.println("sort basis on salary and name");

		List<Employee> aftersorting = list.stream().sorted((emp11, emp21) -> {
			if(emp11.getSalary() > emp21.getSalary()) {
				return 1;
			} else if(emp11.getSalary() < emp21.getSalary()) {
				return -1;
			} else {
				return emp11.getName().compareTo(emp21.getName());
			}
		}).collect(Collectors.toList());

		System.out.println(aftersorting);
		//		
		//		List<Employee> aftersorting = list.stream()
		//		        .sorted(Comparator.comparing(
		//		                (Employee emp) -> emp.getSalary()
		//		        ).thenComparing(emp -> emp.getName()))
		//		        .collect(Collectors.toList());


		//frequency of each element in a list
		List<Integer> elementsdata = Arrays.asList(3,2,3,4,4,1,2,1,1,1,5,6,5);

		
		
		Map<Object, Long> mappp = elementsdata.stream()
				.collect(Collectors.groupingBy(
						ele -> ele, Collectors.counting()
						));

		System.out.println(mappp);
		
		
		

		//count how many employees are present in each department
		List<Employee1> empdata = Arrays.asList(
				new Employee1(1, "Naga", "Tech"),
				new Employee1(2, "venkata", "HR"),
				new Employee1(3, "ajay", "HR"),
				new Employee1(4, "surendra", "Finance"),
				new Employee1(5, "lakshmi", "HR"),
				new Employee1(6, "lavanya", "Marketing"),
				new Employee1(7, "raj", "IT"),
				new Employee1(1, "chandana", "Tech")
				);


		Map<String, Long> ress = empdata.stream()
		.collect(Collectors.groupingBy(emp -> emp.tech(),Collectors.counting()));
		
		System.out.println(ress);
		
		//group by cat and sum them
		List<Transaction> transactions = Arrays.asList(new Transaction("Food", 100)
				,new Transaction("Food", 100),
				new Transaction("Food", 200),
				new Transaction("Food", 100),
				new Transaction("Food", 150),
				new Transaction("Shopping", 250),
				new Transaction("Shopping", 250),
				new Transaction("Utilities", 400),
				new Transaction("Utilities", 300),
				new Transaction("Enterntainment", 500),
				new Transaction("Travel", 700),
				new Transaction("Travel", 300)
				);
		
		
	Map<String, Integer> results =	transactions.stream().collect(Collectors.groupingBy(tra -> tra.cat(), Collectors.summingInt(tra -> tra.amount())));
		
		System.out.println(results);
		
		
		//find avg sal of emp in each dep
		Map<String, Double> avg = transactions.stream().collect(Collectors.groupingBy(t -> t.cat(), Collectors.averagingInt(t -> t.amount())));
		System.out.println(avg);

		
		//find highest paid emp in each dep
		List<Employee2> employees = new ArrayList<>
		(Arrays.asList(new Employee2(1,"Abhishek", 50000, "IT"),
				new Employee2(1,"Abhishek", 50000, "IT"),
				new Employee2(1,"Ankit", 70000, "IT"),
				new Employee2(1,"Rahul", 40000, "HR"),
				new Employee2(1,"Tina", 45000, "HR"),
				new Employee2(1,"Esha", 60000, "Finance"),
				new Employee2(1,"Aman", 50000, "Finance"),
				new Employee2(1,"Ajay", 50000, "IT"),
				new Employee2(1,"sachit", 50000, "Marketing"),
				new Employee2(1,"pushpa", 98000, "Marketing"),
				new Employee2(1,"sumit", 50000, "Content")));
		
		
		Map<String, Optional<Employee2>> mapdata =  employees.stream()
					.collect(Collectors.groupingBy(e -> e.tech(), Collectors.maxBy(Comparator.comparingInt(e -> e.sal()))));
	
		System.out.println(mapdata);
		
		
		//pring names with comma sepereated
		String resultingnames = employees.stream().map(emp -> emp.name())
		.collect(Collectors.joining(","));
		
		System.out.println(resultingnames);
		
		//common element between two lists
		List<Integer> list1 = Arrays.asList(2,3,4,5);
		List<Integer> list2 = Arrays.asList(3, 4, 5 ,6);
		
		List<Integer> output = list2.stream().filter(ele -> list1.contains(ele))
		.collect(Collectors.toList());
		
		System.out.println(output);
		
		//common element between two lists optimized
		
		Set<Integer> set = new HashSet<Integer>(list1);
		
		List<Integer> resultingdataa = list2.stream()
											.filter(ele -> set.contains(ele))
											.collect(Collectors.toList());
		
		System.out.println(resultingdataa);
		
		
		
		//list ofl ists , convert into single list
		
		List<List<Integer>> listUsers = Arrays.asList(
				Arrays.asList(1, 2, 3, 4),
				Arrays.asList(3,4,5,6),
				Arrays.asList(7, 8 ,1 ,2),
				Arrays.asList(9, 10, 5, 6),
				Arrays.asList(11, 12, 7, 8)
				);
				
		List<Integer> flatdata = listUsers.stream()
				.flatMap(innerList -> innerList.stream())
				.distinct()
				.collect(Collectors.toList());
		
		System.out.println(flatdata);
		
		
		//print names with less time complesity useing parallel streamig
		//multiple threads
		 employees.parallelStream().map(e -> e.name())
					.forEach(emp -> System.out.println(emp));
		
		Integer total =  employees.parallelStream().map(e -> e.sal())
		 					.reduce(0, (a1, b) -> a1 + b);
		 System.out.println(total);
		 
		 
		 List<Integer> digitss = Arrays.asList(10, 20, 50, 40, 50, 30);
		 
		 Optional<Integer> maximum_number = digitss.stream()
				                      .distinct()
				                      .sorted(Comparator.reverseOrder())
				                      .skip(1)
				                      .findFirst();
		 
		 
		 System.out.println("maximum number" +  maximum_number);
		 
		 Integer max_num = digitss.stream()
				 		.max((aa, b) -> aa.compareTo(b))
				 		.orElseThrow();
		 System.out.println("max mummber using compareTo :: " + max_num);
		 
		 Integer min_num = digitss.stream()
				 				  .min((a1, b1) -> a1.compareTo(b1))
				 				  .orElseThrow();
		 System.out.println("min mumber"+ min_num);
		 
		 
		 
		 
		 
	}
	
	
}
