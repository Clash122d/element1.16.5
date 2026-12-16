// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class University implements Validable
{
    @SerializedName("chair")
    private Integer chair;
    @SerializedName("chair_name")
    private String chairName;
    @SerializedName("city")
    private Integer city;
    @SerializedName("education_form")
    private String educationForm;
    @SerializedName("education_form_id")
    private Integer educationFormId;
    @SerializedName("education_status")
    private String educationStatus;
    @SerializedName("education_status_id")
    private Integer educationStatusId;
    @SerializedName("faculty")
    private Integer faculty;
    @SerializedName("faculty_name")
    private String facultyName;
    @SerializedName("graduation")
    private Integer graduation;
    @SerializedName("id")
    private Integer id;
    @SerializedName("name")
    private String name;
    @SerializedName("university_group_id")
    private Integer universityGroupId;
    
    public Integer getChair() {
        return this.chair;
    }
    
    public University setChair(final Integer chair) {
        this.chair = chair;
        return this;
    }
    
    public String getChairName() {
        return this.chairName;
    }
    
    public University setChairName(final String chairName) {
        this.chairName = chairName;
        return this;
    }
    
    public Integer getCity() {
        return this.city;
    }
    
    public University setCity(final Integer city) {
        this.city = city;
        return this;
    }
    
    public String getEducationForm() {
        return this.educationForm;
    }
    
    public University setEducationForm(final String educationForm) {
        this.educationForm = educationForm;
        return this;
    }
    
    public Integer getEducationFormId() {
        return this.educationFormId;
    }
    
    public University setEducationFormId(final Integer educationFormId) {
        this.educationFormId = educationFormId;
        return this;
    }
    
    public String getEducationStatus() {
        return this.educationStatus;
    }
    
    public University setEducationStatus(final String educationStatus) {
        this.educationStatus = educationStatus;
        return this;
    }
    
    public Integer getEducationStatusId() {
        return this.educationStatusId;
    }
    
    public University setEducationStatusId(final Integer educationStatusId) {
        this.educationStatusId = educationStatusId;
        return this;
    }
    
    public Integer getFaculty() {
        return this.faculty;
    }
    
    public University setFaculty(final Integer faculty) {
        this.faculty = faculty;
        return this;
    }
    
    public String getFacultyName() {
        return this.facultyName;
    }
    
    public University setFacultyName(final String facultyName) {
        this.facultyName = facultyName;
        return this;
    }
    
    public Integer getGraduation() {
        return this.graduation;
    }
    
    public University setGraduation(final Integer graduation) {
        this.graduation = graduation;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public University setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public University setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Integer getUniversityGroupId() {
        return this.universityGroupId;
    }
    
    public University setUniversityGroupId(final Integer universityGroupId) {
        this.universityGroupId = universityGroupId;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.educationStatusId, this.city, this.chair, this.educationForm, this.faculty, this.educationStatus, this.universityGroupId, this.chairName, this.graduation, this.name, this.educationFormId, this.facultyName, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final University university = (University)o;
        return Objects.equals(this.universityGroupId, university.universityGroupId) && Objects.equals(this.city, university.city) && Objects.equals(this.chair, university.chair) && Objects.equals(this.educationStatus, university.educationStatus) && Objects.equals(this.educationForm, university.educationForm) && Objects.equals(this.chairName, university.chairName) && Objects.equals(this.faculty, university.faculty) && Objects.equals(this.facultyName, university.facultyName) && Objects.equals(this.educationFormId, university.educationFormId) && Objects.equals(this.graduation, university.graduation) && Objects.equals(this.name, university.name) && Objects.equals(this.educationStatusId, university.educationStatusId) && Objects.equals(this.id, university.id);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("University{");
        sb.append("universityGroupId=").append(this.universityGroupId);
        sb.append(", city=").append(this.city);
        sb.append(", chair=").append(this.chair);
        sb.append(", educationStatus='").append(this.educationStatus).append("'");
        sb.append(", educationForm='").append(this.educationForm).append("'");
        sb.append(", chairName='").append(this.chairName).append("'");
        sb.append(", faculty=").append(this.faculty);
        sb.append(", facultyName='").append(this.facultyName).append("'");
        sb.append(", educationFormId=").append(this.educationFormId);
        sb.append(", graduation=").append(this.graduation);
        sb.append(", name='").append(this.name).append("'");
        sb.append(", educationStatusId=").append(this.educationStatusId);
        sb.append(", id=").append(this.id);
        sb.append('}');
        return sb.toString();
    }
}
