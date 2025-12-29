package sample;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class JsonParseUtil {
	
	public static void parse(String data) throws ParseException {
		JsonElement jElement = new JsonParser().parse(data);
		JsonObject jsonObject = jElement.getAsJsonObject();
		JsonObject responseData = jsonObject.getAsJsonObject("response_data");
		JsonArray items = responseData.get("items").getAsJsonArray();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		String accountSlug = jsonObject.get("accountSlug").getAsString();
		String vendorOrderNumber = responseData.get("vendorOrderNumber").getAsString();
		String externalChannelId = responseData.get("externalChannelID").getAsString();
		int warehouseId = responseData.get("warehouse_id").getAsInt();
		int cpId = responseData.get("cp_id").getAsInt();
		String customerName = responseData.get("customerName").getAsString();
		String forwardTrackingId = responseData.get("trackingID").getAsString();
		String deliveryDateString = responseData.getAsJsonObject("status_log").get("delivered").getAsString();
		Date deliveryDate = formatter.parse(deliveryDateString);
		int itemsInShipment = 0;
		float codAmount = 0;
		
		for(JsonElement element: items) {
			JsonObject item = element.getAsJsonObject();
			codAmount += item.get("invoiceTotal").getAsFloat();
			itemsInShipment += item.get("quantity").getAsInt();
		}
		
		System.out.println(accountSlug + " " + vendorOrderNumber + " " + externalChannelId + " "
				+ warehouseId + " " + customerName + " " + forwardTrackingId + " " + itemsInShipment + 
				" " + codAmount + " " + cpId + " " + deliveryDate);
		
	}
}
