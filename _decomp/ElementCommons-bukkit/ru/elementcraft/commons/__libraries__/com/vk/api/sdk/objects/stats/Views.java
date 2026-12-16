// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stats;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Views implements Validable
{
    @SerializedName("age")
    private List<SexAge> age;
    @SerializedName("cities")
    private List<City> cities;
    @SerializedName("countries")
    private List<Country> countries;
    @SerializedName("mobile_views")
    private Integer mobileViews;
    @SerializedName("sex")
    private List<SexAge> sex;
    @SerializedName("sex_age")
    private List<SexAge> sexAge;
    @SerializedName("views")
    private Integer views;
    @SerializedName("visitors")
    private Integer visitors;
    
    public List<SexAge> getAge() {
        return this.age;
    }
    
    public Views setAge(final List<SexAge> age) {
        this.age = age;
        return this;
    }
    
    public List<City> getCities() {
        return this.cities;
    }
    
    public Views setCities(final List<City> cities) {
        this.cities = cities;
        return this;
    }
    
    public List<Country> getCountries() {
        return this.countries;
    }
    
    public Views setCountries(final List<Country> countries) {
        this.countries = countries;
        return this;
    }
    
    public Integer getMobileViews() {
        return this.mobileViews;
    }
    
    public Views setMobileViews(final Integer mobileViews) {
        this.mobileViews = mobileViews;
        return this;
    }
    
    public List<SexAge> getSex() {
        return this.sex;
    }
    
    public Views setSex(final List<SexAge> sex) {
        this.sex = sex;
        return this;
    }
    
    public List<SexAge> getSexAge() {
        return this.sexAge;
    }
    
    public Views setSexAge(final List<SexAge> sexAge) {
        this.sexAge = sexAge;
        return this;
    }
    
    public Integer getViews() {
        return this.views;
    }
    
    public Views setViews(final Integer views) {
        this.views = views;
        return this;
    }
    
    public Integer getVisitors() {
        return this.visitors;
    }
    
    public Views setVisitors(final Integer visitors) {
        this.visitors = visitors;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.visitors, this.mobileViews, this.cities, this.sex, this.countries, this.sexAge, this.age, this.views);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Views views = (Views)o;
        return Objects.equals(this.visitors, views.visitors) && Objects.equals(this.cities, views.cities) && Objects.equals(this.sex, views.sex) && Objects.equals(this.countries, views.countries) && Objects.equals(this.sexAge, views.sexAge) && Objects.equals(this.mobileViews, views.mobileViews) && Objects.equals(this.age, views.age) && Objects.equals(views, views.views);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Views{");
        sb.append("visitors=").append(this.visitors);
        sb.append(", cities=").append(this.cities);
        sb.append(", sex=").append(this.sex);
        sb.append(", countries=").append(this.countries);
        sb.append(", sexAge=").append(this.sexAge);
        sb.append(", mobileViews=").append(this.mobileViews);
        sb.append(", age=").append(this.age);
        sb.append(", views=").append(this.views);
        sb.append('}');
        return sb.toString();
    }
}
