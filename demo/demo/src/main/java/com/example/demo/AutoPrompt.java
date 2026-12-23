package com.example.demo;

import java.sql.SQLException;
import java.util.ArrayList;

public class AutoPrompt {
	public static String searchAutoPrompt(String search, String search_type) throws SQLException {
		String sql_select = "";
		search = sanitiseSearch(search);
		if(search_type.equals("object_search")) {
			sql_select = "SELECT name FROM object WHERE name iLIKE '%" + search + "%' LIMIT 5";
		} else if(search_type.equals("queue_manager_search")) {
			sql_select = "SELECT name FROM queue_manager WHERE name iLIKE '%" + search + "%' LIMIT 5";
		} else if(search_type.equals("host_search")) {
			sql_select = "SELECT name FROM host WHERE name iLIKE '%" + search + "%' LIMIT 5";
		} else if(search_type.equals("ip_search")) {
			sql_select = "SELECT ip_address FROM host WHERE ip_address iLIKE '%" + search + "%' LIMIT 5";
		} else if(search_type.equals("application_search")) {
			sql_select = "SELECT name FROM application WHERE name iLIKE '%" + search + "%' LIMIT 5";
		} else if(search_type.equals("app_id_search")) {
			sql_select = "SELECT app_id FROM application WHERE app_id iLIKE '%" + search + "%' LIMIT 5";
		}
		
		ArrayList<String> auto_prompt_search_query = new ArrayList();
		auto_prompt_search_query.add(sql_select);
		ArrayList<String> auto_prompt_search_result_arraylist = PostgresqlConnector.runSelectQueries(auto_prompt_search_query);
		String[] auto_prompt_search_results = new String[5];
		for(int i = 0; i < auto_prompt_search_result_arraylist.size(); i++) {
			auto_prompt_search_results[i] = auto_prompt_search_result_arraylist.get(i);
		}
		
		return resultsToString(auto_prompt_search_results);
	}
	
	private static String resultsToString(String[] object_name_search_results) {
		String result = "[";
		
		for(int i = 0; i < object_name_search_results.length; i++) {
			result += "{\"result\":\"" + object_name_search_results[i] + "\"";
			result += "},";
		}
		
		if(result.length() > 1) {
			result = result.substring(0, result.length()-1);
		}
		result += "]";
		return result;
	}
	
	private static String sanitiseSearch(String search) {
		for(int i = 0; i < search.length(); i++) {
			if(search.charAt(i) == ' ') {
				String first_part = search.substring(0, i);
				String last_part = search.substring(i+1, search.length());
				i--;
				search = first_part + last_part;
			}
		}
		return search;
	}
}
