// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.bugtracker;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CompanyMemberProduct implements Validable
{
    @SerializedName("access")
    @Required
    private Integer access;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("licence_status_text")
    private String licenceStatusText;
    @SerializedName("photo_url")
    private String photoUrl;
    @SerializedName("status")
    @Required
    private Integer status;
    @SerializedName("title")
    private String title;
    
    public Integer getAccess() {
        return this.access;
    }
    
    public CompanyMemberProduct setAccess(final Integer access) {
        this.access = access;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public CompanyMemberProduct setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getLicenceStatusText() {
        return this.licenceStatusText;
    }
    
    public CompanyMemberProduct setLicenceStatusText(final String licenceStatusText) {
        this.licenceStatusText = licenceStatusText;
        return this;
    }
    
    public String getPhotoUrl() {
        return this.photoUrl;
    }
    
    public CompanyMemberProduct setPhotoUrl(final String photoUrl) {
        this.photoUrl = photoUrl;
        return this;
    }
    
    public Integer getStatus() {
        return this.status;
    }
    
    public CompanyMemberProduct setStatus(final Integer status) {
        this.status = status;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public CompanyMemberProduct setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photoUrl, this.access, this.id, this.licenceStatusText, this.title, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CompanyMemberProduct companyMemberProduct = (CompanyMemberProduct)o;
        return Objects.equals(this.access, companyMemberProduct.access) && Objects.equals(this.id, companyMemberProduct.id) && Objects.equals(this.photoUrl, companyMemberProduct.photoUrl) && Objects.equals(this.licenceStatusText, companyMemberProduct.licenceStatusText) && Objects.equals(this.title, companyMemberProduct.title) && Objects.equals(this.status, companyMemberProduct.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CompanyMemberProduct{");
        sb.append("access=").append(this.access);
        sb.append(", id=").append(this.id);
        sb.append(", photoUrl='").append(this.photoUrl).append("'");
        sb.append(", licenceStatusText='").append(this.licenceStatusText).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append(", status=").append(this.status);
        sb.append('}');
        return sb.toString();
    }
}
