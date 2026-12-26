package com.jsp;

import java.util.List;

public class Day {
	public static long totalFineCents(List<Integer> daysLate) {
		int totalCents=0;
		for(int days: daysLate) {
			for(int i=1;i<=days;i++) {
				if(i>2 && i<=7) {
					totalCents+=i*50;
				}else if(i>7) {
					totalCents+=i*100;
				}
			}
		}
		return totalCents;
	}

}
