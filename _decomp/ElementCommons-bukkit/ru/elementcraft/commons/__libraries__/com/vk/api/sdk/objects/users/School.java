// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class School implements Validable
{
    @SerializedName("city")
    private Integer city;
    @SerializedName("class")
    private String className;
    @SerializedName("class_id")
    private Integer classId;
    @SerializedName("id")
    private String id;
    @SerializedName("name")
    private String name;
    @SerializedName("speciality")
    private String speciality;
    @SerializedName("type")
    private Integer type;
    @SerializedName("type_str")
    private String typeStr;
    @SerializedName("year_from")
    private Integer yearFrom;
    @SerializedName("year_graduated")
    private Integer yearGraduated;
    @SerializedName("year_to")
    private Integer yearTo;
    
    public Integer getCity() {
        return this.city;
    }
    
    public School setCity(final Integer city) {
        this.city = city;
        return this;
    }
    
    public String getClassName() {
        return this.className;
    }
    
    public School setClassName(final String className) {
        this.className = className;
        return this;
    }
    
    public Integer getClassId() {
        return this.classId;
    }
    
    public School setClassId(final Integer classId) {
        this.classId = classId;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public School setId(final String id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public School setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getSpeciality() {
        return this.speciality;
    }
    
    public School setSpeciality(final String speciality) {
        this.speciality = speciality;
        return this;
    }
    
    public Integer getType() {
        return this.type;
    }
    
    public School setType(final Integer type) {
        this.type = type;
        return this;
    }
    
    public String getTypeStr() {
        return this.typeStr;
    }
    
    public School setTypeStr(final String typeStr) {
        this.typeStr = typeStr;
        return this;
    }
    
    public Integer getYearFrom() {
        return this.yearFrom;
    }
    
    public School setYearFrom(final Integer yearFrom) {
        this.yearFrom = yearFrom;
        return this;
    }
    
    public Integer getYearGraduated() {
        return this.yearGraduated;
    }
    
    public School setYearGraduated(final Integer yearGraduated) {
        this.yearGraduated = yearGraduated;
        return this;
    }
    
    public Integer getYearTo() {
        return this.yearTo;
    }
    
    public School setYearTo(final Integer yearTo) {
        this.yearTo = yearTo;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.speciality, this.typeStr, this.classId, this.city, this.yearFrom, this.name, this.className, this.id, this.yearGraduated, this.type, this.yearTo);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final School school = (School)o;
        return Objects.equals(this.speciality, school.speciality) && Objects.equals(this.yearFrom, school.yearFrom) && Objects.equals(this.city, school.city) && Objects.equals(this.classId, school.classId) && Objects.equals(this.name, school.name) && Objects.equals(this.typeStr, school.typeStr) && Objects.equals(this.yearTo, school.yearTo) && Objects.equals(this.id, school.id) && Objects.equals(this.yearGraduated, school.yearGraduated) && Objects.equals(this.type, school.type) && Objects.equals(this.className, school.className);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("School{");
        sb.append("speciality='").append(this.speciality).append("'");
        sb.append(", yearFrom=").append(this.yearFrom);
        sb.append(", city=").append(this.city);
        sb.append(", classId=").append(this.classId);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", typeStr='").append(this.typeStr).append("'");
        sb.append(", yearTo=").append(this.yearTo);
        sb.append(", id='").append(this.id).append("'");
        sb.append(", yearGraduated=").append(this.yearGraduated);
        sb.append(", type=").append(this.type);
        sb.append(", className='").append(this.className).append("'");
        sb.append('}');
        return sb.toString();
    }
}
