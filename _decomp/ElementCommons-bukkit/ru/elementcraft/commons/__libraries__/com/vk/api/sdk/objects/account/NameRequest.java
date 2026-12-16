// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class NameRequest implements Validable
{
    @SerializedName("first_name")
    private String firstName;
    @SerializedName("id")
    private Integer id;
    @SerializedName("lang")
    private String lang;
    @SerializedName("last_name")
    private String lastName;
    @SerializedName("link_href")
    private String linkHref;
    @SerializedName("link_label")
    private String linkLabel;
    @SerializedName("status")
    private NameRequestStatus status;
    
    public String getFirstName() {
        return this.firstName;
    }
    
    public NameRequest setFirstName(final String firstName) {
        this.firstName = firstName;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public NameRequest setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public String getLang() {
        return this.lang;
    }
    
    public NameRequest setLang(final String lang) {
        this.lang = lang;
        return this;
    }
    
    public String getLastName() {
        return this.lastName;
    }
    
    public NameRequest setLastName(final String lastName) {
        this.lastName = lastName;
        return this;
    }
    
    public String getLinkHref() {
        return this.linkHref;
    }
    
    public NameRequest setLinkHref(final String linkHref) {
        this.linkHref = linkHref;
        return this;
    }
    
    public String getLinkLabel() {
        return this.linkLabel;
    }
    
    public NameRequest setLinkLabel(final String linkLabel) {
        this.linkLabel = linkLabel;
        return this;
    }
    
    public NameRequestStatus getStatus() {
        return this.status;
    }
    
    public NameRequest setStatus(final NameRequestStatus status) {
        this.status = status;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.linkLabel, this.lastName, this.firstName, this.id, this.lang, this.linkHref, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final NameRequest nameRequest = (NameRequest)o;
        return Objects.equals(this.lastName, nameRequest.lastName) && Objects.equals(this.linkHref, nameRequest.linkHref) && Objects.equals(this.linkLabel, nameRequest.linkLabel) && Objects.equals(this.id, nameRequest.id) && Objects.equals(this.lang, nameRequest.lang) && Objects.equals(this.firstName, nameRequest.firstName) && Objects.equals(this.status, nameRequest.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("NameRequest{");
        sb.append("lastName='").append(this.lastName).append("'");
        sb.append(", linkHref='").append(this.linkHref).append("'");
        sb.append(", linkLabel='").append(this.linkLabel).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", lang='").append(this.lang).append("'");
        sb.append(", firstName='").append(this.firstName).append("'");
        sb.append(", status=").append(this.status);
        sb.append('}');
        return sb.toString();
    }
}
