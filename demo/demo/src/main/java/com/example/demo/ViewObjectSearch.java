package com.example.demo;

import java.sql.SQLException;
import java.util.ArrayList;

public class ViewObjectSearch {
	
	public static String objectSearch(String[] object_search_params) throws SQLException {
		String sql_select = "SELECT * FROM object_search";
		boolean param_exists = false;
		for(int i = 0; i < object_search_params.length; i++) {
			if(!object_search_params[i].equals("")) {
				param_exists = true;
				break;
			}
		}
		if(param_exists) {
			sql_select = "SELECT * FROM object_search WHERE ";
		}
		
		boolean first_param = true;
		if(!object_search_params[0].equals("")) {
			sql_select += "name = '" + object_search_params[0] + "'";
			first_param = false;
		}
		if(!object_search_params[1].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "queue_manager = '" + object_search_params[1] + "'";
			first_param = false;
		}
		if(!object_search_params[2].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "host = '" + object_search_params[2] + "'";
			first_param = false;
		}
		if(!object_search_params[3].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "location = '" + object_search_params[3] + "'";
			first_param = false;
		}
		if(!object_search_params[4].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "platform = '" + object_search_params[4] + "'";
			first_param = false;
		}
		if(!object_search_params[5].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "environment = '" + object_search_params[5] + "'";
			first_param = false;
		}
		if(!object_search_params[6].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "application = '" + object_search_params[6] + "'";
			first_param = false;
		}
		if(!object_search_params[7].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "app_id = '" + object_search_params[7] + "'";
			first_param = false;
		}
		if(!object_search_params[8].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "object_type = '" + object_search_params[8] + "'";
			first_param = false;
		}
		
		return JsonResult.createJsonResult(runObjectSearchSelect(sql_select));
	}
	
	private static String addAndClause(boolean first_param, String sql_select) {
		if(!first_param) {
			sql_select += " AND ";
		}
		return sql_select;
	}
	
	private static String[][] runObjectSearchSelect(String sql_select) throws SQLException {
		ArrayList<String> object_search_query = new ArrayList();
		object_search_query.add(sql_select);
		ArrayList<String> object_search_result_arraylist = PostgresqlConnector.runObjectSearchSelectQueries(object_search_query);
		String[][] object_search_results = new String[object_search_result_arraylist.size()][10];
		for(int i = 0; i < object_search_result_arraylist.size(); i++) {
			String[] split_result = object_search_result_arraylist.get(i).split(",");
			object_search_results[i][0] = split_result[1];
			object_search_results[i][1] = split_result[2];
			object_search_results[i][2] = split_result[3];
			object_search_results[i][3] = split_result[4];
			object_search_results[i][4] = split_result[5];
			object_search_results[i][5] = split_result[6];
			object_search_results[i][6] = split_result[7];
			object_search_results[i][7] = split_result[8];
			object_search_results[i][8] = split_result[0];
			object_search_results[i][9] = split_result[9];
		}
		return object_search_results;
	}
}
