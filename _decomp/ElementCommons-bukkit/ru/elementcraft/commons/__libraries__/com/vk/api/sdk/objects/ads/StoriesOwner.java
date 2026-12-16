// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class StoriesOwner implements Validable
{
    @SerializedName("can_follow")
    private Boolean canFollow;
    @SerializedName("firstName")
    private String firstname;
    @SerializedName("first_name_gen")
    private String firstNameGen;
    @SerializedName("first_name_ins")
    private String firstNameIns;
    @SerializedName("gender")
    private String gender;
    @SerializedName("href")
    private String href;
    @SerializedName("id")
    private Long id;
    @SerializedName("name")
    private String name;
    @SerializedName("name_get")
    private String nameGet;
    @SerializedName("photo")
    private String photo;
    @SerializedName("verify")
    private String verify;
    
    public Boolean getCanFollow() {
        return this.canFollow;
    }
    
    public StoriesOwner setCanFollow(final Boolean canFollow) {
        this.canFollow = canFollow;
        return this;
    }
    
    public String getFirstname() {
        return this.firstname;
    }
    
    public StoriesOwner setFirstname(final String firstname) {
        this.firstname = firstname;
        return this;
    }
    
    public String getFirstNameGen() {
        return this.firstNameGen;
    }
    
    public StoriesOwner setFirstNameGen(final String firstNameGen) {
        this.firstNameGen = firstNameGen;
        return this;
    }
    
    public String getFirstNameIns() {
        return this.firstNameIns;
    }
    
    public StoriesOwner setFirstNameIns(final String firstNameIns) {
        this.firstNameIns = firstNameIns;
        return this;
    }
    
    public String getGender() {
        return this.gender;
    }
    
    public StoriesOwner setGender(final String gender) {
        this.gender = gender;
        return this;
    }
    
    public String getHref() {
        return this.href;
    }
    
    public StoriesOwner setHref(final String href) {
        this.href = href;
        return this;
    }
    
    public Long getId() {
        return this.id;
    }
    
    public StoriesOwner setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public StoriesOwner setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getNameGet() {
        return this.nameGet;
    }
    
    public StoriesOwner setNameGet(final String nameGet) {
        this.nameGet = nameGet;
        return this;
    }
    
    public String getPhoto() {
        return this.photo;
    }
    
    public StoriesOwner setPhoto(final String photo) {
        this.photo = photo;
        return this;
    }
    
    public String getVerify() {
        return this.verify;
    }
    
    public StoriesOwner setVerify(final String verify) {
        this.verify = verify;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.firstname, this.gender, this.name, this.canFollow, this.firstNameIns, this.photo, this.verify, this.nameGet, this.href, this.id, this.firstNameGen);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StoriesOwner storiesOwner = (StoriesOwner)o;
        return Objects.equals(this.firstname, storiesOwner.firstname) && Objects.equals(this.firstNameGen, storiesOwner.firstNameGen) && Objects.equals(this.canFollow, storiesOwner.canFollow) && Objects.equals(this.firstNameIns, storiesOwner.firstNameIns) && Objects.equals(this.gender, storiesOwner.gender) && Objects.equals(this.name, storiesOwner.name) && Objects.equals(this.photo, storiesOwner.photo) && Objects.equals(this.verify, storiesOwner.verify) && Objects.equals(this.href, storiesOwner.href) && Objects.equals(this.id, storiesOwner.id) && Objects.equals(this.nameGet, storiesOwner.nameGet);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("StoriesOwner{");
        sb.append("firstname='").append(this.firstname).append("'");
        sb.append(", firstNameGen='").append(this.firstNameGen).append("'");
        sb.append(", canFollow=").append(this.canFollow);
        sb.append(", firstNameIns='").append(this.firstNameIns).append("'");
        sb.append(", gender='").append(this.gender).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", photo='").append(this.photo).append("'");
        sb.append(", verify='").append(this.verify).append("'");
        sb.append(", href='").append(this.href).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", nameGet='").append(this.nameGet).append("'");
        sb.append('}');
        return sb.toString();
    }
}
