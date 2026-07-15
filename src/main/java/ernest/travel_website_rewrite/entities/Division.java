package ernest.travel_website_rewrite.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.util.Date;

@Entity
@Table(name="divisions")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Division {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="division_id", nullable = false)
    private Long id;

    @Column(name="division")
    private String division_name;

    @Column(name="create_date")
    @CreationTimestamp
    private Date create_date;

    @Column(name="last_update")
    @UpdateTimestamp
    private Date last_update;

    @Column(name="country_id")
    private Long country_id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="country_id", nullable=false, insertable=false, updatable=false)
    private Country country;

    public Division(String url) {
        // This extracts the portion of the url containing the Division id
        // url might look something like this:
        // http://localhost:8080/api/divisions/1
        // The Division id is 1
        String divisionId = url.substring(url.lastIndexOf('/') + 1);
        this.id = Long.parseLong(divisionId);
    }

    public void setCountry(Country newCountry){
        setCountry_id(newCountry.getId());
        this.country = newCountry;
    }

//    public Long getId(){
//        return this.id;
//    }
//
//    public String getDivisionName(){
//        return this.divisionName;
//    }
//
//    public void setDivisionName(String newDivisionName){
//        this.divisionName = newDivisionName;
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
//    public Long getCountryId(){
//        return this.countryId;
//    }
//
//    public void setCountryId(Long newCountryId){
//        this.countryId = newCountryId;
//    }
//
//    public Country getCountry(){
//        return this.country;
//    }
//
//    public void setCountry(Country newCountry){
//        this.country = newCountry;
//    }
//    public Set<Customer> getCustomers(){
//        return this.customers;
//    }
//
//    public void setCustomers(Set<Customer> newCustomers){
//        this.customers = newCustomers;
//    }

//    public void setId(Long id) {
//        this.id = id;
//    }
}
