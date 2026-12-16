package com.database;

import io.github.cdimascio.dotenv.Dotenv;

public class EnvRunner {

	public static void main(String[] args) {
		

		Dotenv dotenv = Dotenv.load();
		String DB_URL = dotenv.get("DB_URL");
		System.out.println(DB_URL);

	}

}
