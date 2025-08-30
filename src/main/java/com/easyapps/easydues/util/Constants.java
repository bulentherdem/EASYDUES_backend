package com.easyapps.easydues.util;

import java.util.Arrays;
import java.util.List;

public class Constants {
	   public static final List<String> SUPPORTED_LANGUAGES = Arrays.asList("tr", "en", "zh", "hi","es","fr","ar","bn","ru","pt","ur");
	   
	   public static final String SERVER_URL = "http://localhost:8080";

	   public static final String ACTIVATION_BASE_URL = SERVER_URL+"/api/auth/activate"; // veya prod URL
}


