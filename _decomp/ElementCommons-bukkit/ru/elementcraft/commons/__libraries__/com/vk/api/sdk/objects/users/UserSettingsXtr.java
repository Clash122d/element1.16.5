// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.audio.Audio;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Sex;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.BoolInt;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.NameRequest;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account.UserSettingsInterests;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.City;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserSettingsXtr implements Validable
{
    @SerializedName("bdate")
    private String bdate;
    @SerializedName("bdate_visibility")
    private Integer bdateVisibility;
    @SerializedName("city")
    private City city;
    @SerializedName("connections")
    private UserConnections connections;
    @SerializedName("first_name")
    private String firstName;
    @SerializedName("home_town")
    @Required
    private String homeTown;
    @SerializedName("interests")
    private UserSettingsInterests interests;
    @SerializedName("languages")
    private List<String> languages;
    @SerializedName("last_name")
    private String lastName;
    @SerializedName("maiden_name")
    private String maidenName;
    @SerializedName("name_request")
    private NameRequest nameRequest;
    @SerializedName("personal")
    private Personal personal;
    @SerializedName("phone")
    private String phone;
    @SerializedName("relation")
    private UserRelation relation;
    @SerializedName("relation_partner")
    private UserMin relationPartner;
    @SerializedName("relation_pending")
    private BoolInt relationPending;
    @SerializedName("relation_requests")
    private List<UserMin> relationRequests;
    @SerializedName("screen_name")
    private String screenName;
    @SerializedName("sex")
    private Sex sex;
    @SerializedName("status")
    @Required
    private String status;
    @SerializedName("status_audio")
    private Audio statusAudio;
    
    public String getBdate() {
        return this.bdate;
    }
    
    public UserSettingsXtr setBdate(final String bdate) {
        this.bdate = bdate;
        return this;
    }
    
    public Integer getBdateVisibility() {
        return this.bdateVisibility;
    }
    
    public UserSettingsXtr setBdateVisibility(final Integer bdateVisibility) {
        this.bdateVisibility = bdateVisibility;
        return this;
    }
    
    public City getCity() {
        return this.city;
    }
    
    public UserSettingsXtr setCity(final City city) {
        this.city = city;
        return this;
    }
    
    public UserConnections getConnections() {
        return this.connections;
    }
    
    public UserSettingsXtr setConnections(final UserConnections connections) {
        this.connections = connections;
        return this;
    }
    
    public String getFirstName() {
        return this.firstName;
    }
    
    public UserSettingsXtr setFirstName(final String firstName) {
        this.firstName = firstName;
        return this;
    }
    
    public String getHomeTown() {
        return this.homeTown;
    }
    
    public UserSettingsXtr setHomeTown(final String homeTown) {
        this.homeTown = homeTown;
        return this;
    }
    
    public UserSettingsInterests getInterests() {
        return this.interests;
    }
    
    public UserSettingsXtr setInterests(final UserSettingsInterests interests) {
        this.interests = interests;
        return this;
    }
    
    public List<String> getLanguages() {
        return this.languages;
    }
    
    public UserSettingsXtr setLanguages(final List<String> languages) {
        this.languages = languages;
        return this;
    }
    
    public String getLastName() {
        return this.lastName;
    }
    
    public UserSettingsXtr setLastName(final String lastName) {
        this.lastName = lastName;
        return this;
    }
    
    public String getMaidenName() {
        return this.maidenName;
    }
    
    public UserSettingsXtr setMaidenName(final String maidenName) {
        this.maidenName = maidenName;
        return this;
    }
    
    public NameRequest getNameRequest() {
        return this.nameRequest;
    }
    
    public UserSettingsXtr setNameRequest(final NameRequest nameRequest) {
        this.nameRequest = nameRequest;
        return this;
    }
    
    public Personal getPersonal() {
        return this.personal;
    }
    
    public UserSettingsXtr setPersonal(final Personal personal) {
        this.personal = personal;
        return this;
    }
    
    public String getPhone() {
        return this.phone;
    }
    
    public UserSettingsXtr setPhone(final String phone) {
        this.phone = phone;
        return this;
    }
    
    public UserRelation getRelation() {
        return this.relation;
    }
    
    public UserSettingsXtr setRelation(final UserRelation relation) {
        this.relation = relation;
        return this;
    }
    
    public UserMin getRelationPartner() {
        return this.relationPartner;
    }
    
    public UserSettingsXtr setRelationPartner(final UserMin relationPartner) {
        this.relationPartner = relationPartner;
        return this;
    }
    
    public boolean isRelationPending() {
        return this.relationPending == BoolInt.YES;
    }
    
    public BoolInt getRelationPending() {
        return this.relationPending;
    }
    
    public List<UserMin> getRelationRequests() {
        return this.relationRequests;
    }
    
    public UserSettingsXtr setRelationRequests(final List<UserMin> relationRequests) {
        this.relationRequests = relationRequests;
        return this;
    }
    
    public String getScreenName() {
        return this.screenName;
    }
    
    public UserSettingsXtr setScreenName(final String screenName) {
        this.screenName = screenName;
        return this;
    }
    
    public Sex getSex() {
        return this.sex;
    }
    
    public UserSettingsXtr setSex(final Sex sex) {
        this.sex = sex;
        return this;
    }
    
    public String getStatus() {
        return this.status;
    }
    
    public UserSettingsXtr setStatus(final String status) {
        this.status = status;
        return this;
    }
    
    public Audio getStatusAudio() {
        return this.statusAudio;
    }
    
    public UserSettingsXtr setStatusAudio(final Audio statusAudio) {
        this.statusAudio = statusAudio;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.lastName, this.bdate, this.relationPartner, this.languages, this.city, this.sex, this.maidenName, this.personal, this.bdateVisibility, this.screenName, this.relation, this.firstName, this.relationRequests, this.homeTown, this.phone, this.relationPending, this.interests, this.nameRequest, this.connections, this.statusAudio, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserSettingsXtr userSettingsXtr = (UserSettingsXtr)o;
        return Objects.equals(this.maidenName, userSettingsXtr.maidenName) && Objects.equals(this.bdate, userSettingsXtr.bdate) && Objects.equals(this.languages, userSettingsXtr.languages) && Objects.equals(this.city, userSettingsXtr.city) && Objects.equals(this.sex, userSettingsXtr.sex) && Objects.equals(this.lastName, userSettingsXtr.lastName) && Objects.equals(this.personal, userSettingsXtr.personal) && Objects.equals(this.statusAudio, userSettingsXtr.statusAudio) && Objects.equals(this.relation, userSettingsXtr.relation) && Objects.equals(this.relationPartner, userSettingsXtr.relationPartner) && Objects.equals(this.homeTown, userSettingsXtr.homeTown) && Objects.equals(this.relationRequests, userSettingsXtr.relationRequests) && Objects.equals(this.phone, userSettingsXtr.phone) && Objects.equals(this.screenName, userSettingsXtr.screenName) && Objects.equals(this.nameRequest, userSettingsXtr.nameRequest) && Objects.equals(this.interests, userSettingsXtr.interests) && Objects.equals(this.relationPending, userSettingsXtr.relationPending) && Objects.equals(this.firstName, userSettingsXtr.firstName) && Objects.equals(this.bdateVisibility, userSettingsXtr.bdateVisibility) && Objects.equals(this.connections, userSettingsXtr.connections) && Objects.equals(this.status, userSettingsXtr.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserSettingsXtr{");
        sb.append("maidenName='").append(this.maidenName).append("'");
        sb.append(", bdate='").append(this.bdate).append("'");
        sb.append(", languages='").append(this.languages).append("'");
        sb.append(", city=").append(this.city);
        sb.append(", sex=").append(this.sex);
        sb.append(", lastName='").append(this.lastName).append("'");
        sb.append(", personal=").append(this.personal);
        sb.append(", statusAudio=").append(this.statusAudio);
        sb.append(", relation=").append(this.relation);
        sb.append(", relationPartner=").append(this.relationPartner);
        sb.append(", homeTown='").append(this.homeTown).append("'");
        sb.append(", relationRequests=").append(this.relationRequests);
        sb.append(", phone='").append(this.phone).append("'");
        sb.append(", screenName='").append(this.screenName).append("'");
        sb.append(", nameRequest=").append(this.nameRequest);
        sb.append(", interests=").append(this.interests);
        sb.append(", relationPending=").append(this.relationPending);
        sb.append(", firstName='").append(this.firstName).append("'");
        sb.append(", bdateVisibility=").append(this.bdateVisibility);
        sb.append(", connections=").append(this.connections);
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
