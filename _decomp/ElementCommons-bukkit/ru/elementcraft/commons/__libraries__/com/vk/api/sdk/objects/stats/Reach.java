// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Reach implements Validable
{
    @SerializedName("age")
    private List<SexAge> age;
    @SerializedName("cities")
    private List<City> cities;
    @SerializedName("countries")
    private List<Country> countries;
    @SerializedName("mobile_reach")
    private Integer mobileReach;
    @SerializedName("reach")
    private Integer reach;
    @SerializedName("reach_subscribers")
    private Integer reachSubscribers;
    @SerializedName("sex")
    private List<SexAge> sex;
    @SerializedName("sex_age")
    private List<SexAge> sexAge;
    
    public List<SexAge> getAge() {
        return this.age;
    }
    
    public Reach setAge(final List<SexAge> age) {
        this.age = age;
        return this;
    }
    
    public List<City> getCities() {
        return this.cities;
    }
    
    public Reach setCities(final List<City> cities) {
        this.cities = cities;
        return this;
    }
    
    public List<Country> getCountries() {
        return this.countries;
    }
    
    public Reach setCountries(final List<Country> countries) {
        this.countries = countries;
        return this;
    }
    
    public Integer getMobileReach() {
        return this.mobileReach;
    }
    
    public Reach setMobileReach(final Integer mobileReach) {
        this.mobileReach = mobileReach;
        return this;
    }
    
    public Integer getReach() {
        return this.reach;
    }
    
    public Reach setReach(final Integer reach) {
        this.reach = reach;
        return this;
    }
    
    public Integer getReachSubscribers() {
        return this.reachSubscribers;
    }
    
    public Reach setReachSubscribers(final Integer reachSubscribers) {
        this.reachSubscribers = reachSubscribers;
        return this;
    }
    
    public List<SexAge> getSex() {
        return this.sex;
    }
    
    public Reach setSex(final List<SexAge> sex) {
        this.sex = sex;
        return this;
    }
    
    public List<SexAge> getSexAge() {
        return this.sexAge;
    }
    
    public Reach setSexAge(final List<SexAge> sexAge) {
        this.sexAge = sexAge;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.mobileReach, this.cities, this.reachSubscribers, this.reach, this.sex, this.countries, this.sexAge, this.age);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Reach reach = (Reach)o;
        return Objects.equals(this.reachSubscribers, reach.reachSubscribers) && Objects.equals(this.cities, reach.cities) && Objects.equals(this.mobileReach, reach.mobileReach) && Objects.equals(reach, reach.reach) && Objects.equals(this.sex, reach.sex) && Objects.equals(this.countries, reach.countries) && Objects.equals(this.sexAge, reach.sexAge) && Objects.equals(this.age, reach.age);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Reach{");
        sb.append("reachSubscribers=").append(this.reachSubscribers);
        sb.append(", cities=").append(this.cities);
        sb.append(", mobileReach=").append(this.mobileReach);
        sb.append(", reach=").append(this.reach);
        sb.append(", sex=").append(this.sex);
        sb.append(", countries=").append(this.countries);
        sb.append(", sexAge=").append(this.sexAge);
        sb.append(", age=").append(this.age);
        sb.append('}');
        return sb.toString();
    }
}
