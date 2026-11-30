package com.example.demo;

import java.sql.SQLException;
import java.util.ArrayList;

public class ObjectTypeSearch {
	public static String objectTypeSearch(String[] object_search_params) throws SQLException {
		String[][] object_search_results = getObjects(object_search_params);
		object_search_results = getQueueManagers(object_search_results);
		object_search_results = ObjectSearch.getHosts(object_search_results);
		object_search_results = ObjectSearch.getLocations(object_search_results);
		object_search_results = ObjectSearch.getPlatform(object_search_results);
		object_search_results = ObjectSearch.getEnvironment(object_search_results);
		object_search_results = ObjectSearch.getApplication(object_search_results);
		object_search_results = ObjectSearch.filterResults(object_search_results, object_search_params);
		return JsonResult.createJsonResult(object_search_results);
	}
	
	public static String[][] getObjects(String[] object_search_params) throws SQLException {
		ArrayList<String> queries = new ArrayList<String>();
		queries.add("SELECT object_id FROM object_object_type WHERE object_type_id = "
				+ "(SELECT id from object_type WHERE name = '" + object_search_params[8] + "')");
		
		ArrayList<String> search_result = PostgresqlConnector.runSelectQueries(queries);
		String[][] object_search_results = new String[search_result.size()][9];
		for(int i = 0; i < search_result.size(); i++) {
			object_search_results[i][0] = search_result.get(i);
			object_search_results[i][8] = object_search_params[8];
		}
		
		queries.clear();
		for(int i = 0; i < object_search_results.length; i++) {
			queries.add("SELECT name FROM object WHERE id = " + object_search_results[i][0]);
		}
		
		search_result = PostgresqlConnector.runSelectQueries(queries);
		for(int i = 0; i < search_result.size(); i++) {
			object_search_results[i][0] = search_result.get(i);
		}
		
		return object_search_results;
	}
	
	public static String[][] getQueueManagers(String[][] object_search_results) throws SQLException {
		String object_type = object_search_results[0][8];
		ArrayList<String[]> object_search_results_alist = new ArrayList<String[]>();
		ArrayList<String[]> object_search_results_alist_final = new ArrayList<String[]>();
		for(int i = 0; i < object_search_results.length; i++) {
			ArrayList<String> queries = new ArrayList<String>();
			queries.add("SELECT queue_manager_id FROM object_queue_manager WHERE object_id = "
					+ "(SELECT id from object WHERE name = '" + object_search_results[i][0] + "')");
			
			ArrayList<String> search_result = PostgresqlConnector.runSelectQueries(queries);
			for(int j = 0; j < search_result.size(); j++) {
				String[] object_search_results_to_alist = new String[2];
				object_search_results_to_alist[0] = object_search_results[i][0];
				object_search_results_to_alist[1] = search_result.get(j);
				object_search_results_alist.add(object_search_results_to_alist);
			}
		}
		
		ArrayList<String> queries = new ArrayList<String>();
		for(int i = 0; i < object_search_results_alist.size(); i++) {
			queries.add("SELECT name FROM queue_manager WHERE id = " + object_search_results_alist.get(i)[1]);
		}
		
		ArrayList<String> search_result = PostgresqlConnector.runSelectQueries(queries);
		for(int i = 0; i < search_result.size(); i++) {
			String[] object_search_results_to_alist = new String[2];
			object_search_results_to_alist[1] = search_result.get(i);
			object_search_results_alist_final.add(object_search_results_to_alist);
		}
		
		String[][] object_search_results_new = new String[object_search_results_alist_final.size()][9];
		for(int i = 0; i < object_search_results_new.length; i++) {
			object_search_results_new[i][0] = object_search_results_alist.get(i)[0];
			object_search_results_new[i][1] = object_search_results_alist_final.get(i)[1];
			object_search_results_new[i][8] = object_type;
		}
		
		return object_search_results_new;
	}
}
