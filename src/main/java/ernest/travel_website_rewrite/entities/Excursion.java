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
@Table(name="excursions")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Excursion {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="excursion_id", nullable = false)
    private Long id;

    @Column(name="excursion_title")
    private String excursion_title;

    @Column(name="excursion_price")
    private BigDecimal excursion_price;

    @Column(name="image_url")
    private String image_URL;

    @Column(name="create_date")
    @CreationTimestamp
    private Date create_date;

    @Column(name="last_update")
    @UpdateTimestamp
    private Date last_update;

    @Column(name="vacation_id", insertable=false, updatable=false)
    private Long vacation_id;

    @ManyToOne
    @JoinColumn(name="vacation_id")
    private Vacation vacation;

    @ManyToMany(mappedBy = "excursions")
    private Set<CartItem> cartItems;

    public Excursion(String url) {
        // This extracts the portion of the url containing the Excursion id
        // url might look something like this:
        // http://localhost:8080/api/excursions/1
        // The Customer id is 1
         String ExcursionId = url.substring(url.lastIndexOf('/') + 1);
         this.id = Long.parseLong(ExcursionId);
    }

//    public Excursion() {
//
//    }

    public void add(CartItem cartItem){
        if (cartItem != null){
            if (cartItems == null){
                cartItems = new HashSet<>();
            }
            cartItems.add(cartItem);
            cartItem.add(this);
        }
    }

//    public Long getId(){
//        return this.id;
//    }
//
//    public String getExcursionTitle(){
//        return this.excursionTitle;
//    }
//
//    public void setExcursionTitle(String newExcursionTitle){
//        this.excursionTitle = newExcursionTitle;
//    }
//
//    public BigDecimal getExcursionPrice(){
//        return this.excursionPrice;
//    }
//
//    public void setExcursionPrice(BigDecimal newExcursionPrice) {
//        this.excursionPrice = newExcursionPrice;
//    }
//
//    public String getImageUrl(){
//        return this.imageUrl;
//    }
//
//    public void setImageUrl(String newImageUrl){
//        this.imageUrl = newImageUrl;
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
//    public Vacation getVacation(){
//        return this.vacation;
//    }
//
//    public void setVacation(Vacation newVacation){
//        this.vacation = newVacation;
//    }
//
//    public Set<CartItem> getCartItems(){
//        return this.cartItems;
//    }
//
//    public void setCartItems(Set<CartItem> newCartItems){
//        this.cartItems = newCartItems;
//    }

//    public Long getVacationId(){
//        return this.vacationId;
//    }
//
//    public void setVacationId(Long newVacationId){
//        this.vacationId = newVacationId;
//    }

//    public void setId(Long id) {
//        this.id = id;
//    }
}
