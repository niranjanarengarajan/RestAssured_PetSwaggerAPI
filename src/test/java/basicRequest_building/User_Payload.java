package basicRequest_building;

public class User_Payload {

	public static String AddUserPayload() {
		return "{\r\n"
				+ "  \"id\": 10222,\r\n"
				+ "  \"username\": \"jhon\",\r\n"
				+ "  \"firstName\": \"string\",\r\n"
				+ "  \"lastName\": \"string\",\r\n"
				+ "  \"email\": \"sdf235@gmail.com\",\r\n"
				+ "  \"password\": \"string\",\r\n"
				+ "  \"phone\": \"6587942584\",\r\n"
				+ "  \"userStatus\": 0\r\n"
				+ "}";
	}
	
	
	public static String updatePayload () {
		return "{\r\n"
				+ "  \"id\": 10222,\r\n"
				+ "  \"username\": \"jhon\",\r\n"
				+ "  \"firstName\": \"string\",\r\n"
				+ "  \"lastName\": \"string\",\r\n"
				+ "  \"email\": \"jhon78@gmail.com\",\r\n"
				+ "  \"password\": \"123jhon\",\r\n"
				+ "  \"phone\": \"6587942584\",\r\n"
				+ "  \"userStatus\": 0\r\n"
				+ "}";
	}
}
