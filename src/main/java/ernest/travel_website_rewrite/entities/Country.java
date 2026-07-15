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
@Table(name="countries")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Country {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="country_id", nullable = false)
    private Long id;

    @Column(name="country")
    private String country_name;

    @Column(name="create_date")
    @CreationTimestamp
    private Date create_date;

    @Column(name="last_update")
    @UpdateTimestamp
    private Date last_update;

    @OneToMany(cascade=CascadeType.ALL, mappedBy="country", fetch=FetchType.LAZY)
    private Set<Division> divisions;

    public Country(String url) {
        // This extracts the portion of the url containing the Country id
        // url might look something like this:
        // http://localhost:8080/api/countries/1
        // The Country id is 1
        String countryId = url.substring(url.lastIndexOf('/') + 1);
        this.id = Long.parseLong(countryId);
    }

//    public Country() {
//
//    }

    public void add(Division division){
        if (division != null){
            if (divisions == null){
                divisions = new HashSet<>();
            }
            divisions.add(division);
            division.setCountry(this);
        }
    }

//    public Long getId(){
//        return this.id;
//    }
//
//    public String getCountryName(){
//        return this.countryName;
//    }
//
//    public void setCountryName(String newCountryName){
//        this.countryName = newCountryName;
//    }
//
//    public Date getCreateDate() {
//        return this.createDate;
//    }
//
//    public Date getLastUpdate(){
//        return this.lastUpdate;
//    }
//
//    public Set<Division> getDivisions() {
//        return this.divisions;
//    }
//
//    public void setDivisions(Set<Division> newDivisions){
//        this.divisions = newDivisions;
//    }

//    public void setId(Long id) {
//        this.id = id;
//    }
}
