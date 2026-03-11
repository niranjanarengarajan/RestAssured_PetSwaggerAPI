package resources;

public enum Api_Endpoints {
	
	Post_Order("/store/order"),
	Get_OrderId("/store/order/{orderId}"),
	Delete_OrderId("/store/order/{orderId}");
	
	private String resource;
	
	Api_Endpoints(String resource){
	
		this.resource =resource;
	}
	
	public String getApiEndpoints() {
		return resource;
	}
	
	
	

}
