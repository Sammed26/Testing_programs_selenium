package com;




public class RestAssuredMethods {

	@Test
	public void getAllData()
	{
		String url = RestAssured.baseURI = "http://localhost:9090/getAll";
		Response res = RestAssured.request(Method.GET, url);
		
		int status_code = res.statusCode();
		System.out.println("status code = " + status_code);
		
		String res_body = res.getBody().asString();
		System.out.println("============= response Body =======  \n" + res_body);
	}
	
}
