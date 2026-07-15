package ernest.travel_website_rewrite.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="carts")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Cart {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="cart_id", nullable = false)
    private Long id;

    @Column(name="order_tracking_number")
    private String orderTrackingNumber;

    @Column(name="package_price")
    private BigDecimal package_price;

    @Column(name="party_size")
    private int party_size;

    @Column(name="status")
    @Enumerated(EnumType.STRING)
    private StatusType status;

    @Column(name="create_date")
    @CreationTimestamp
    private Date create_date;

    @Column(name="last_update")
    @UpdateTimestamp
    private Date last_update;

    @Column(name="customer_id", insertable=false, updatable=false)
    private Long customer_id;

    @ManyToOne
    @JoinColumn(name="customer_id")
    private Customer customer;

    @OneToMany(cascade=CascadeType.ALL, mappedBy="cart")
    private Set<CartItem> cartItems;

    public Cart(String url) {
        // This extracts the portion of the url containing the Cart id
        // url might look something like this:
        // http://localhost:8080/api/carts/1
        // The Cart id is 1
        String cartId = url.substring(url.lastIndexOf('/') + 1);
        this.id = Long.parseLong(cartId);
    }

//    public Cart() {
//
//    }

    public void add(CartItem cartItem){
        if(cartItem != null){
            if (cartItems == null){
                cartItems = new HashSet<>();
            }
            cartItems.add(cartItem);
            cartItem.setCart(this);
        }
    }

//    public Long getId(){
//        return this.id;
//    }
//
//    public String getOrderTrackingNumber(){
//        return this.orderTrackingNumber;
//    }
//
//    public void setOrderTrackingNumber(String newOrderTrackingNumber){
//        this.orderTrackingNumber = newOrderTrackingNumber;
//    }
//
//    public BigDecimal getPackagePrice(){
//        return this.packagePrice;
//    }
//
//    public void setPackagePrice(BigDecimal newPackagePrice){
//        this.packagePrice = newPackagePrice;
//    }
//
//    public int getPartySize(){
//        return this.partySize;
//    }
//
//    public void setPartySize(int newPartySize) {
//        this.partySize = newPartySize;
//    }
//
//    public StatusType getStatus(){
//        return this.status;
//    }
//
//    public void setStatus(StatusType newStatus) {
//        this.status = newStatus;
//    }
//
//    public Date getCreateDate(){
//        return this.createDate;
//    }
//
//    public Date getLastUpdate(){
//        return this.lastUpdate;
//    }
//
//    public Long getCustomerId(){
//        return this.customerId;
//    }
//
//    public void setCustomerId(Long newCustomerId){
//        this.customerId = newCustomerId;
//    }
//
//    public Customer getCustomer(){
//        return this.customer;
//    }
//
//    public void setCustomer(Customer newCustomer){
//        this.customer = newCustomer;
//    }
//
//    public Set<CartItem> getCartItems(){
//        return this.cartItems;
//    }

//    public void setId(Long id) {
//        this.id = id;
//    }
}
