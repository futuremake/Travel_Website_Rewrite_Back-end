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
@Table(name="vacations")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Vacation {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="vacation_id", nullable = false)
    private Long id;

    @Column(name="vacation_title")
    private String vacation_title;

    @Column(name="description")
    private String description;

    @Column(name="travel_fare_price")
    private BigDecimal travel_price;

    @Column(name="image_url")
    private String image_URL;

    @Column(name="create_date")
    @CreationTimestamp
    private Date create_date;

    @Column(name="last_update")
    @UpdateTimestamp
    private Date last_update;

    @OneToMany(cascade=CascadeType.ALL, mappedBy="vacation")
    private Set<Excursion> excursions;

    public Vacation(String url) {
        // This extracts the portion of the url containing the Vacation id
        // url might look something like this:
        // http://localhost:8080/api/vacations/1
        // The Vacation id is 1
         String vacationId = url.substring(url.lastIndexOf('/') + 1);
         this.id = Long.parseLong(vacationId);
    }

//    public Vacation() {
//
//    }

    public void add(Excursion excursion){
        if (excursion != null){
            if (excursions == null){
                excursions = new HashSet<>();
            }
            excursions.add(excursion);
            excursion.setVacation(this);
        }
    }

//    public Long getId(){
//        return this.id;
//    }
//
//    public String getVacationTitle(){
//        return this.vacationTitle;
//    }
//
//    public void setVacationTitle(String newVacationTitle){
//        this.vacationTitle = newVacationTitle;
//    }
//
//    public String getDescription(){
//        return this.description;
//    }
//
//    public void setDescription(String newDescription){
//        this.description = newDescription;
//    }
//
//    public BigDecimal getTravelPrice(){
//        return this.travelPrice;
//    }
//
//    public void setTravelPrice(BigDecimal newTravelPrice){
//        this.travelPrice = newTravelPrice;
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
////    public Long getExcursionId(){
////        return this.excursionId;
////    }
////
////    public void setExcursionId(Long newExcursionId){
////        this.excursionId = newExcursionId;
////    }
//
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
