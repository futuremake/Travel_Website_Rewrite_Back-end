package ernest.travel_website_rewrite.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="cart_items")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CartItem {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="cart_item_id", nullable = false)
    private Long id;

    @Column(name="vacation_id", insertable=false, updatable=false)
    private Long vacation_id;

    @ManyToOne
    @JoinColumn(name="vacation_id")
    private Vacation vacation;

    @ManyToMany
    @JoinTable(
            name = "excursion_cartitem",
            joinColumns = @JoinColumn(name = "cart_item_id"),
            inverseJoinColumns = @JoinColumn(name = "excursion_id")
    )
    private Set<Excursion> excursions;

    @Column(name="cart_id", insertable=false, updatable=false)
    private Long cart_id;

    @ManyToOne
    @JoinColumn(name="cart_id")
    private Cart cart;

    @Column(name="create_date")
    @CreationTimestamp
    private Date create_date;

    @Column(name="last_update")
    @UpdateTimestamp
    private Date last_update;


    public CartItem(String url) {
        // This extracts the portion of the url containing the CartItem id
        // url might look something like this:
        // http://localhost:8080/api/cart_items/1
        // The CartItem id is 1
         String cartItemId = url.substring(url.lastIndexOf('/') + 1);
         this.id = Long.parseLong(cartItemId);
    }

//    public CartItem() {
//
//    }

    public void add(Excursion excursion){
        if (excursion != null){
            if (excursions == null){
                excursions = new HashSet<>();
            }
            excursions.add(excursion);
            excursion.add(this);
        }
    }

//    public Long getId(){
//        return this.id;
//    }
//
//    public Long getVacationId(){
//        return this.vacationId;
//    }
//
//    public void setVacationId(Long newVacationId){
//        this.vacationId = newVacationId;
//    }
//
//    public Long getCartId(){
//        return this.cartId;
//    }
//
//    public void setCartId(Long newCartId){
//        this.cartId = newCartId;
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
//    public Cart getCart(){
//        return this.cart;
//    }
//
//    public void setCart(Cart newCart){
//        this.cart = newCart;
//    }
//    public Set<Excursion> getExcursions(){
//        return this.excursions;
//    }
//
//    public void setExcursions(Set<Excursion> newExcursions){
//        this.excursions = newExcursions;
//    }

//    public void setId(Long id) {
//        this.id = id;
//    }
}
