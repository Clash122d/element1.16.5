// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Career implements Validable
{
    @SerializedName("city_id")
    private Integer cityId;
    @SerializedName("city_name")
    private String cityName;
    @SerializedName("company")
    private String company;
    @SerializedName("from")
    private Integer from;
    @SerializedName("group_id")
    private Long groupId;
    @SerializedName("id")
    private Integer id;
    @SerializedName("position")
    private String position;
    @SerializedName("until")
    private Integer until;
    
    public Integer getCityId() {
        return this.cityId;
    }
    
    public Career setCityId(final Integer cityId) {
        this.cityId = cityId;
        return this;
    }
    
    public String getCityName() {
        return this.cityName;
    }
    
    public Career setCityName(final String cityName) {
        this.cityName = cityName;
        return this;
    }
    
    public String getCompany() {
        return this.company;
    }
    
    public Career setCompany(final String company) {
        this.company = company;
        return this;
    }
    
    public Integer getFrom() {
        return this.from;
    }
    
    public Career setFrom(final Integer from) {
        this.from = from;
        return this;
    }
    
    public Long getGroupId() {
        return this.groupId;
    }
    
    public Career setGroupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public Career setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getPosition() {
        return this.position;
    }
    
    public Career setPosition(final String position) {
        this.position = position;
        return this;
    }
    
    public Integer getUntil() {
        return this.until;
    }
    
    public Career setUntil(final Integer until) {
        this.until = until;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.cityName, this.groupId, this.company, this.from, this.until, this.id, this.position, this.cityId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Career career = (Career)o;
        return Objects.equals(this.cityName, career.cityName) && Objects.equals(this.groupId, career.groupId) && Objects.equals(this.company, career.company) && Objects.equals(this.from, career.from) && Objects.equals(this.until, career.until) && Objects.equals(this.id, career.id) && Objects.equals(this.position, career.position) && Objects.equals(this.cityId, career.cityId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Career{");
        sb.append("cityName='").append(this.cityName).append("'");
        sb.append(", groupId=").append(this.groupId);
        sb.append(", company='").append(this.company).append("'");
        sb.append(", from=").append(this.from);
        sb.append(", until=").append(this.until);
        sb.append(", id=").append(this.id);
        sb.append(", position='").append(this.position).append("'");
        sb.append(", cityId=").append(this.cityId);
        sb.append('}');
        return sb.toString();
    }
}
