package com.example.demo;

import java.sql.SQLException;
import java.util.ArrayList;

public class ViewApplicationSearch {
	
	public static String applicationSearch(String[] application_search_params) throws SQLException {
		String sql_select = "SELECT * FROM application";
		boolean param_exists = false;
		for(int i = 0; i < application_search_params.length; i++) {
			if(!application_search_params[i].equals("")) {
				param_exists = true;
				break;
			}
		}
		if(param_exists) {
			sql_select = "SELECT * FROM application WHERE ";
		}
		
		boolean first_param = true;
		if(!application_search_params[0].equals("")) {
			sql_select += "name = '" + application_search_params[0] + "'";
			first_param = false;
		}
		if(!application_search_params[1].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "app_id = '" + application_search_params[1] + "'";
			first_param = false;
		}
		if(!application_search_params[2].equals("")) {
			sql_select = addAndClause(first_param, sql_select);
			sql_select += "line_of_business = '" + application_search_params[2] + "'";
			first_param = false;
		}
		
		return JsonResult.createApplicationJsonResult(runApplicationSearchSelect(sql_select));
	}
	
	private static String addAndClause(boolean first_param, String sql_select) {
		if(!first_param) {
			sql_select += " AND ";
		}
		return sql_select;
	}
	
	private static String[][] runApplicationSearchSelect(String sql_select) throws SQLException {
		ArrayList<String> application_search_query = new ArrayList();
		application_search_query.add(sql_select);
		ArrayList<String> application_search_result_arraylist = PostgresqlConnector.runApplicationSearchSelectQueries(application_search_query);
		String[][] application_search_results = new String[application_search_result_arraylist.size()][4];
		for(int i = 0; i < application_search_result_arraylist.size(); i++) {
			String[] split_result = application_search_result_arraylist.get(i).split(",");
			application_search_results[i][0] = split_result[1];
			application_search_results[i][1] = split_result[2];
			application_search_results[i][2] = split_result[3];
			application_search_results[i][3] = split_result[4];
		}
		return application_search_results;
	}
}