package com.example.demo;

import java.sql.SQLException;
import java.util.ArrayList;

public class ViewQueueManagerSearch {
	
	public static String queueManagerSearch(String[] queue_manager_search_params) throws SQLException {
		String sql_select = "SELECT * FROM queue_manager_search";
		boolean param_exists = false;
		for(int i = 0; i < queue_manager_search_params.length; i++) {
			if(!queue_manager_search_params[i].equals("")) {
				param_exists = true;
				break;
			}
		}
		if(param_exists) {
			sql_select = "SELECT * FROM queue_manager_search WHERE ";
		}
		
		boolean first_param = true;
		if(!queue_manager_search_params[0].equals("")) {
			sql_select += "queue_manager = '" + queue_manager_search_params[0] + "'";
			first_param = false;
		}
		if(!queue_manager_search_params[1].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "host_name = '" + queue_manager_search_params[1] + "'";
			first_param = false;
		}
		if(!queue_manager_search_params[2].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "host_location = '" + queue_manager_search_params[2] + "'";
			first_param = false;
		}
		if(!queue_manager_search_params[3].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "environment = '" + queue_manager_search_params[3] + "'";
			first_param = false;
		}
		if(!queue_manager_search_params[4].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "platform = '" + queue_manager_search_params[4] + "'";
			first_param = false;
		}
		
		return JsonResult.createQueueManagerJsonResult(runQueueManagerSearchSelect(sql_select));
	}
	
	
	private static String addAndClause(boolean first_param, String sql_select) {
		if(!first_param) {
			sql_select += " AND ";
		}
		return sql_select;
	}
	
	private static String[][] runQueueManagerSearchSelect(String sql_select) throws SQLException {
		ArrayList<String> queue_manager_search_query = new ArrayList();
		queue_manager_search_query.add(sql_select);
		ArrayList<String> queue_manager_search_result_arraylist = PostgresqlConnector.runQueueManagerSearchSelectQueries(queue_manager_search_query);
		String[][] queue_manager_search_results = new String[queue_manager_search_result_arraylist.size()][6];
		for(int i = 0; i < queue_manager_search_result_arraylist.size(); i++) {
			String[] split_result = queue_manager_search_result_arraylist.get(i).split(",");
			queue_manager_search_results[i][0] = split_result[0];
			queue_manager_search_results[i][1] = split_result[1];
			queue_manager_search_results[i][2] = split_result[2];
			queue_manager_search_results[i][3] = split_result[3];
			queue_manager_search_results[i][4] = split_result[4];
			queue_manager_search_results[i][5] = split_result[5];
		}
		return queue_manager_search_results;
	}
}