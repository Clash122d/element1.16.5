// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.Station;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Country;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.database.CityById;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Address implements Validable
{
    @SerializedName("additional_address")
    private String additionalAddress;
    @SerializedName("address")
    private String address;
    @SerializedName("city")
    private CityById city;
    @SerializedName("city_id")
    private Integer cityId;
    @SerializedName("country")
    private Country country;
    @SerializedName("distance")
    private Integer distance;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("latitude")
    private Number latitude;
    @SerializedName("longitude")
    private Number longitude;
    @SerializedName("metro_station")
    private Station metroStation;
    @SerializedName("metro_station_id")
    private Integer metroStationId;
    @SerializedName("phone")
    private String phone;
    @SerializedName("place_id")
    private Integer placeId;
    @SerializedName("time_offset")
    private Integer timeOffset;
    @SerializedName("timetable")
    private AddressTimetable timetable;
    @SerializedName("title")
    private String title;
    @SerializedName("work_info_status")
    private AddressWorkInfoStatus workInfoStatus;
    
    public String getAdditionalAddress() {
        return this.additionalAddress;
    }
    
    public Address setAdditionalAddress(final String additionalAddress) {
        this.additionalAddress = additionalAddress;
        return this;
    }
    
    public String getAddress() {
        return this.address;
    }
    
    public Address setAddress(final String address) {
        this.address = address;
        return this;
    }
    
    public CityById getCity() {
        return this.city;
    }
    
    public Address setCity(final CityById city) {
        this.city = city;
        return this;
    }
    
    public Integer getCityId() {
        return this.cityId;
    }
    
    public Address setCityId(final Integer cityId) {
        this.cityId = cityId;
        return this;
    }
    
    public Country getCountry() {
        return this.country;
    }
    
    public Address setCountry(final Country country) {
        this.country = country;
        return this;
    }
    
    public Integer getDistance() {
        return this.distance;
    }
    
    public Address setDistance(final Integer distance) {
        this.distance = distance;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Address setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public Number getLatitude() {
        return this.latitude;
    }
    
    public Address setLatitude(final Number latitude) {
        this.latitude = latitude;
        return this;
    }
    
    public Number getLongitude() {
        return this.longitude;
    }
    
    public Address setLongitude(final Number longitude) {
        this.longitude = longitude;
        return this;
    }
    
    public Station getMetroStation() {
        return this.metroStation;
    }
    
    public Address setMetroStation(final Station metroStation) {
        this.metroStation = metroStation;
        return this;
    }
    
    public Integer getMetroStationId() {
        return this.metroStationId;
    }
    
    public Address setMetroStationId(final Integer metroStationId) {
        this.metroStationId = metroStationId;
        return this;
    }
    
    public String getPhone() {
        return this.phone;
    }
    
    public Address setPhone(final String phone) {
        this.phone = phone;
        return this;
    }
    
    public Integer getPlaceId() {
        return this.placeId;
    }
    
    public Address setPlaceId(final Integer placeId) {
        this.placeId = placeId;
        return this;
    }
    
    public Integer getTimeOffset() {
        return this.timeOffset;
    }
    
    public Address setTimeOffset(final Integer timeOffset) {
        this.timeOffset = timeOffset;
        return this;
    }
    
    public AddressTimetable getTimetable() {
        return this.timetable;
    }
    
    public Address setTimetable(final AddressTimetable timetable) {
        this.timetable = timetable;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public Address setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    public AddressWorkInfoStatus getWorkInfoStatus() {
        return this.workInfoStatus;
    }
    
    public Address setWorkInfoStatus(final AddressWorkInfoStatus workInfoStatus) {
        this.workInfoStatus = workInfoStatus;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.country, this.address, this.workInfoStatus, this.distance, this.city, this.latitude, this.metroStationId, this.placeId, this.timeOffset, this.cityId, this.title, this.timetable, this.phone, this.additionalAddress, this.id, this.metroStation, this.longitude);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Address address = (Address)o;
        return Objects.equals(this.additionalAddress, address.additionalAddress) && Objects.equals(this.country, address.country) && Objects.equals(address, address.address) && Objects.equals(this.distance, address.distance) && Objects.equals(this.timeOffset, address.timeOffset) && Objects.equals(this.city, address.city) && Objects.equals(this.latitude, address.latitude) && Objects.equals(this.metroStationId, address.metroStationId) && Objects.equals(this.title, address.title) && Objects.equals(this.timetable, address.timetable) && Objects.equals(this.workInfoStatus, address.workInfoStatus) && Objects.equals(this.metroStation, address.metroStation) && Objects.equals(this.phone, address.phone) && Objects.equals(this.id, address.id) && Objects.equals(this.placeId, address.placeId) && Objects.equals(this.cityId, address.cityId) && Objects.equals(this.longitude, address.longitude);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Address{");
        sb.append("additionalAddress='").append(this.additionalAddress).append("'");
        sb.append(", country=").append(this.country);
        sb.append(", address='").append(this.address).append("'");
        sb.append(", distance=").append(this.distance);
        sb.append(", timeOffset=").append(this.timeOffset);
        sb.append(", city=").append(this.city);
        sb.append(", latitude=").append(this.latitude);
        sb.append(", metroStationId=").append(this.metroStationId);
        sb.append(", title='").append(this.title).append("'");
        sb.append(", timetable=").append(this.timetable);
        sb.append(", workInfoStatus=").append(this.workInfoStatus);
        sb.append(", metroStation=").append(this.metroStation);
        sb.append(", phone='").append(this.phone).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", placeId=").append(this.placeId);
        sb.append(", cityId=").append(this.cityId);
        sb.append(", longitude=").append(this.longitude);
        sb.append('}');
        return sb.toString();
    }
}
