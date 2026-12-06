package com.example.demo;

import java.sql.SQLException;
import java.util.ArrayList;

public class ViewHostSearch {
	
	public static String hostSearch(String[] host_search_params) throws SQLException {
		String sql_select = "SELECT * FROM host_search";
		boolean param_exists = false;
		for(int i = 0; i < host_search_params.length; i++) {
			if(!host_search_params[i].equals("")) {
				param_exists = true;
				break;
			}
		}
		if(param_exists) {
			sql_select = "SELECT * FROM host_search WHERE ";
		}
		
		boolean first_param = true;
		if(!host_search_params[0].equals("")) {
			sql_select += "host = '" + host_search_params[0] + "'";
			first_param = false;
		}
		if(!host_search_params[1].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "host_location = '" + host_search_params[1] + "'";
			first_param = false;
		}
		if(!host_search_params[2].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "platform = '" + host_search_params[2] + "'";
			first_param = false;
		}
		if(!host_search_params[3].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "ip_address = '" + host_search_params[3] + "'";
			first_param = false;
		}
		if(!host_search_params[4].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "environment = '" + host_search_params[4] + "'";
			first_param = false;
		}
		
		return JsonResult.createHostJsonResult(runHostSearchSelect(sql_select));
	}
	
	private static String addAndClause(boolean first_param, String sql_select) {
		if(!first_param) {
			sql_select += " AND ";
		}
		return sql_select;
	}
	
	private static String[][] runHostSearchSelect(String sql_select) throws SQLException {
		ArrayList<String> host_search_query = new ArrayList();
		host_search_query.add(sql_select);
		ArrayList<String> host_search_result_arraylist = PostgresqlConnector.runHostSearchSelectQueries(host_search_query);
		String[][] host_search_results = new String[host_search_result_arraylist.size()][6];
		for(int i = 0; i < host_search_result_arraylist.size(); i++) {
			String[] split_result = host_search_result_arraylist.get(i).split(",");
			host_search_results[i][0] = split_result[0];
			host_search_results[i][1] = split_result[1];
			host_search_results[i][2] = split_result[2];
			host_search_results[i][3] = split_result[3];
			host_search_results[i][4] = split_result[4];
			host_search_results[i][5] = split_result[5];
		}
		return host_search_results;
	}
}