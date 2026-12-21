package com.example.demo;

public class JsonResult {
	public static String createJsonResult(String[][] object_search_results) {
		String result = "[";
		for(int i = 0; i < object_search_results.length; i++) {
			if(object_search_results[i][0] == "skip") {
				continue;
			}
			result += "{\"object\":\"" + object_search_results[i][0] + "\"";
			result += ", \"queue_manager\":\"" + object_search_results[i][1] + "\"";
			result += ", \"host\":\"" + object_search_results[i][2] + "\"";
			result += ", \"host_location\":\"" + object_search_results[i][3] + "\"";
			result += ", \"platform\":\"" + object_search_results[i][4] + "\"";
			result += ", \"environment\":\"" + object_search_results[i][5] + "\"";
			result += ", \"application\":\"" + object_search_results[i][6] + "\"";
			result += ", \"app_id\":\"" + object_search_results[i][7] + "\"";
			result += ", \"object_type\":\"" + object_search_results[i][8] + "\"";
			result += ", \"ip_address\":\"" + object_search_results[i][9] + "\"";
			result += "},";
		}
		if(result.length() > 1) {
			result = result.substring(0, result.length()-1);
		}
		result += "]";
		return result;
	}
	
	public static String createHostJsonResult(String[][] host_search_results) {
		String result = "[";
		for(int i = 0; i < host_search_results.length; i++) {
			if(host_search_results[i][0] == "skip") {
				continue;
			}
			result += "{\"host\":\"" + host_search_results[i][0] + "\"";
			result += ", \"ip_address\":\"" + host_search_results[i][1] + "\"";
			result += ", \"number_queue_manager\":\"" + host_search_results[i][2] + "\"";
			result += ", \"environment\":\"" + host_search_results[i][3] + "\"";
			result += ", \"platform\":\"" + host_search_results[i][4] + "\"";
			result += ", \"location\":\"" + host_search_results[i][5] + "\"";
			result += "},";
		}
		if(result.length() > 1) {
			result = result.substring(0, result.length()-1);
		}
		result += "]";
		return result;
	}
	
	public static String createQueueManagerJsonResult(String[][] queue_manager_search_results) {
		String result = "[";
		for(int i = 0; i < queue_manager_search_results.length; i++) {
			if(queue_manager_search_results[i][0] == "skip") {
				continue;
			}
			result += "{\"queue_manager\":\"" + queue_manager_search_results[i][0] + "\"";
			result += ", \"host_name\":\"" + queue_manager_search_results[i][1] + "\"";
			result += ", \"host_location\":\"" + queue_manager_search_results[i][2] + "\"";
			result += ", \"environment\":\"" + queue_manager_search_results[i][3] + "\"";
			result += ", \"platform\":\"" + queue_manager_search_results[i][4] + "\"";
			result += ", \"ip_address\":\"" + queue_manager_search_results[i][5] + "\"";
			result += "},";
		}
		if(result.length() > 1) {
			result = result.substring(0, result.length()-1);
		}
		result += "]";
		return result;
	}
	
	public static String createApplicationJsonResult(String[][] application_search_results) {
		String result = "[";
		for(int i = 0; i < application_search_results.length; i++) {
			if(application_search_results[i][0] == "skip") {
				continue;
			}
			result += "{\"name\":\"" + application_search_results[i][0] + "\"";
			result += ", \"app_id\":\"" + application_search_results[i][1] + "\"";
			result += ", \"component_name\":\"" + application_search_results[i][2] + "\"";
			result += ", \"line_of_business\":\"" + application_search_results[i][3] + "\"";
			result += "},";
		}
		if(result.length() > 1) {
			result = result.substring(0, result.length()-1);
		}
		result += "]";
		return result;
	}
	
	public static String cleanJson(String result) {
		if(result.length() == 0) {
			result = "[]";
		} else {
			result = result.substring(0, result.length()-1);
			result += "]";
		}
		return result;
	}
}
