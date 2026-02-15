package com.repo4ka.budgetplanner;

import org.springframework.boot.SpringApplication;

public class TestHouseholdBudgetPlannerApplication {

	public static void main(String[] args) {
		SpringApplication.from(HouseholdBudgetPlannerApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
