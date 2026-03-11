package request_POJO;

import java.util.ArrayList;

import lombok.Data;
@Data
public class Pet_Details_Pojo {
	private int id;
	private PetDetails_category_Pojo category;
	private String name;
	private ArrayList <String> photoUrls;
	private ArrayList <PetDetails_Tag_Pojo> tags;
	private String status;
	

}
