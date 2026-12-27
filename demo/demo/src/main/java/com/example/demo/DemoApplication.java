package com.example.demo;
import java.sql.SQLException;
import java.util.ArrayList;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

//@CrossOrigin(origins = "*")
@CrossOrigin(origins = "http://10.54.9.82:8080")
@SpringBootApplication
@RestController
public class DemoApplication {
    public static void main(String[] args) {
      SpringApplication.run(DemoApplication.class, args);
    }
    
    @GetMapping("/objectSearch")
    public String objectSearch(@RequestParam(value = "object", defaultValue = "") String object, 
							@RequestParam(value = "queue_manager", defaultValue = "") String queue_manager,
							@RequestParam(value = "host", defaultValue = "") String host,
							@RequestParam(value = "host_location", defaultValue = "") String host_location,
							@RequestParam(value = "platform", defaultValue = "") String platform,
							@RequestParam(value = "environment", defaultValue = "") String environment,
							@RequestParam(value = "application", defaultValue = "") String application,
							@RequestParam(value = "app_id", defaultValue = "") String app_id,
							@RequestParam(value = "object_type", defaultValue = "") String object_type) throws SQLException {
    	String[] object_search_params = new String[9];
    	object_search_params[0] = object;
    	object_search_params[1] = queue_manager;
    	object_search_params[2] = host;
    	object_search_params[3] = host_location;
    	object_search_params[4] = platform;
    	object_search_params[5] = environment;
    	object_search_params[6] = application;
    	object_search_params[7] = app_id;
    	object_search_params[8] = object_type;
    	
    	String object_search_results = ViewObjectSearch.objectSearch(object_search_params);
		
		return object_search_results;
    }
    
    @GetMapping("/hostSearch")
    public String objectSearch(@RequestParam(value = "host", defaultValue = "") String host,
							@RequestParam(value = "host_location", defaultValue = "") String host_location,
							@RequestParam(value = "platform", defaultValue = "") String platform,
							@RequestParam(value = "ip_address", defaultValue = "") String ip_address,
							@RequestParam(value = "environment", defaultValue = "") String environment) throws SQLException {
    	String[] host_search_params = new String[5];
    	host_search_params[0] = host;
    	host_search_params[1] = host_location;
    	host_search_params[2] = platform;
    	host_search_params[3] = ip_address;
    	host_search_params[4] = environment;
    	
    	String host_search_results = ViewHostSearch.hostSearch(host_search_params);
		
		return host_search_results;
    }
    
    @GetMapping("/queueManagerSearch")
    public String queueManagerSearch(@RequestParam(value = "queue_manager", defaultValue = "") String queue_manager,
							@RequestParam(value = "host_name", defaultValue = "") String host_name,
							@RequestParam(value = "host_location", defaultValue = "") String host_location,
							@RequestParam(value = "environment", defaultValue = "") String environment,
							@RequestParam(value = "platform", defaultValue = "") String platform) throws SQLException {
    	String[] queue_manager_search_params = new String[5];
    	queue_manager_search_params[0] = queue_manager;
    	queue_manager_search_params[1] = host_name;
    	queue_manager_search_params[2] = host_location;
    	queue_manager_search_params[3] = environment;
    	queue_manager_search_params[4] = platform;
    	
    	String queue_manager_search_results = ViewQueueManagerSearch.queueManagerSearch(queue_manager_search_params);
		
		return queue_manager_search_results;
    }
    
    @GetMapping("/applicationSearch")
    public String applicationSearch(@RequestParam(value = "application", defaultValue = "") String application,
							@RequestParam(value = "app_id", defaultValue = "") String app_id,
							@RequestParam(value = "line_of_business", defaultValue = "") String line_of_business) throws SQLException {
    	String[] application_search_params = new String[3];
    	application_search_params[0] = application;
    	application_search_params[1] = app_id;
    	application_search_params[2] = line_of_business;
    	
    	String application_search_results = ViewApplicationSearch.applicationSearch(application_search_params);
		
		return application_search_results;
    }
    
    @GetMapping("/autoPrompt")
    public String objectSearch(@RequestParam(value = "search", defaultValue = "") String search,
    		@RequestParam(value = "search_type", defaultValue = "") String search_type) throws SQLException {
    	String auto_prompt_results = AutoPrompt.searchAutoPrompt(search, search_type);
		return auto_prompt_results;
    }
    
    @GetMapping("/test")
    public String objectSearch(@RequestParam(value = "search", defaultValue = "") String search) throws SQLException {
		return "what's up";
    }
    
    @GetMapping("/objectSearchOld")
    public String objectSearchOld(@RequestParam(value = "object", defaultValue = "") String object, 
							@RequestParam(value = "queue_manager", defaultValue = "") String queue_manager,
							@RequestParam(value = "host", defaultValue = "") String host,
							@RequestParam(value = "host_location", defaultValue = "") String host_location,
							@RequestParam(value = "platform", defaultValue = "") String platform,
							@RequestParam(value = "environment", defaultValue = "") String environment,
							@RequestParam(value = "application", defaultValue = "") String application,
							@RequestParam(value = "app_id", defaultValue = "") String app_id,
							@RequestParam(value = "object_type", defaultValue = "") String object_type) {
    	String[] object_search_params = new String[9];
    	object_search_params[0] = object;
    	object_search_params[1] = queue_manager;
    	object_search_params[2] = host;
    	object_search_params[3] = host_location;
    	object_search_params[4] = platform;
    	object_search_params[5] = environment;
    	object_search_params[6] = application;
    	object_search_params[7] = app_id;
    	object_search_params[8] = object_type;
    	String result = "";
		try {
			if(!object.equals("")) {
				result = ObjectSearch.objectSearch(object_search_params);
			} else if(!queue_manager.equals("")) {
				result = QueueManagerSearch.queueManagerSearch(object_search_params);
			} else if(!host.equals("")) {
				result = HostSearch.hostSearch(object_search_params);
			} else if(!host_location.equals("")) {
				result = LocationSearch.locationSearch(object_search_params);
			} else if(!platform.equals("")) {
				result = PlatformSearch.platformSearch(object_search_params);
			} else if(!environment.equals("")) {
				result = EnvironmentSearch.environmentSearch(object_search_params);
			} else if(!application.equals("")) {
				result = ApplicationSearch.applicationSearch(object_search_params);
			} else if(!app_id.equals("")) {
				result = ApplicationSearch.appIdSearch(object_search_params);
			} else if(!object_type.equals("")) {
				result = ObjectTypeSearch.objectTypeSearch(object_search_params);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return result;
    }
}