package ernest.travel_website_rewrite.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name="customers")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Customer {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="customer_id", nullable = false)
    private Long id;

    @Column(name="customer_first_name")
    private String firstName;

    @Column(name="customer_last_name")
    private String lastName;

    @Column(name="address")
    private String address;

    @Column(name="postal_code")
    private String postal_code;

    @Column(name="phone")
    private String phone;

    @Column(name="create_date")
    @CreationTimestamp
    private Date create_date;

    @Column(name="last_update")
    @UpdateTimestamp
    private Date last_update;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="division_id", nullable = false)
    private Division division;

    @OneToMany(cascade=CascadeType.ALL, mappedBy="customer")
    private Set<Cart> carts;

    public Customer(String url) {
        // This extracts the portion of the url containing the Customer id
        // url might look something like this:
        // http://localhost:8080/api/customers/1
        // The Customer id is 1
        String customerId = url.substring(url.lastIndexOf('/') + 1);
        this.id = Long.parseLong(customerId);
    }


//    public Long getId(){
//        return this.id;
//    }
//
//    public void setId(Long newId){
//        this.id = newId;
//    }
//
//    public String getFirstName() {
//        return this.firstName;
//    }
//
//    public void setFirstName(String newFirstName){
//        this.firstName = newFirstName;
//    }
//
//    public String getLastName() {
//        return this.lastName;
//    }
//
//    public void setLastName(String newLastName){
//        this.firstName = newLastName;
//    }
//
//    public String getAddress() {
//        return this.address;
//    }
//
//    public void setAddress(String newAddress){
//        this.address = newAddress;
//    }
//
//    public String getPostalCode(){
//        return this.postalCode;
//    }
//
//    public void setPostalCode(String newPostalCode){
//        this.postalCode = newPostalCode;
//    }
//
//    public String getPhone(){
//        return this.phone;
//    }
//
//    public void setPhone(String newPhone){
//        this.phone = newPhone;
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
//    public Division getDivision(){
//        return this.division;
//    }
//
//    public void setDivision(Division newDivision){
//        this.division = newDivision;
//    }
//
//    public Long getDivisionId(){
//        return this.divisionId;
//    }
//
//    public void setDivisionId(Long newDivisionId){
//        this.divisionId = newDivisionId;
//    }
//
//    public Set<Cart> getCarts(){
//        return this.carts;
//    }
//
//    public void setCarts(Set<Cart> newCarts) {
//        this.carts = newCarts;
//    }
}
