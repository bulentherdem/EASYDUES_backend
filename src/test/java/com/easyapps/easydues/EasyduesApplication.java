package com.easyapps.easydues;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import com.easyapps.easydues.model.User;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EasyduesApplicationTests {

    
    @Autowired
    TestRestTemplate testRestTemplate;
    
    
    public void profilGetirOidTest() {
    	
        ResponseEntity<User> response = testRestTemplate.getForEntity("/api/User/profilGetirOid", User.class);

        System.out.println(response);
        
    }
    
    
    
    		
    
    
		
	
}
