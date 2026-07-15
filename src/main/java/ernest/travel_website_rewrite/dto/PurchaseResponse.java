package ernest.travel_website_rewrite.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
public class PurchaseResponse {

    private String orderTrackingNumber;

    public PurchaseResponse(String orderTrackingNumber){
        this.orderTrackingNumber = orderTrackingNumber;
    }

//    public String getOrderTrackingNumber(){
//        return orderTrackingNumber;
//    }
//
//    public void setOrderTrackingNumber(String newOrderTrackingNumber) {
//        this.orderTrackingNumber = newOrderTrackingNumber;
//    }
}
