package com.example;

import java.util.OptionalDouble;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class IntStreamCoding {
		public static void main(String a[]) {
			IntStream stream = IntStream.range(1, 5);
			
			OptionalDouble avg = stream.average();
			
			System.out.println(avg.getAsDouble());
			
			DoubleStream ds = DoubleStream.of(2.3,4.5,7.8);
			
			System.out.println(ds.average().getAsDouble());
		}
}
