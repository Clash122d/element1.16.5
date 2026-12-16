// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ProfileItem implements Validable
{
    @SerializedName("first_name")
    @Required
    private String firstName;
    @SerializedName("id")
    @Required
    private Integer id;
    @SerializedName("photo_100")
    @Required
    private URI photo100;
    @SerializedName("photo_50")
    @Required
    private URI photo50;
    
    public String getFirstName() {
        return this.firstName;
    }
    
    public ProfileItem setFirstName(final String firstName) {
        this.firstName = firstName;
        return this;
    }
    
    public Integer getId() {
        return this.id;
    }
    
    public ProfileItem setId(final Integer id) {
        this.id = id;
        return this;
    }
    
    public URI getPhoto100() {
        return this.photo100;
    }
    
    public ProfileItem setPhoto100(final URI photo100) {
        this.photo100 = photo100;
        return this;
    }
    
    public URI getPhoto50() {
        return this.photo50;
    }
    
    public ProfileItem setPhoto50(final URI photo50) {
        this.photo50 = photo50;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.firstName, this.photo100, this.photo50, this.id);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ProfileItem profileItem = (ProfileItem)o;
        return Objects.equals(this.photo50, profileItem.photo50) && Objects.equals(this.id, profileItem.id) && Objects.equals(this.photo100, profileItem.photo100) && Objects.equals(this.firstName, profileItem.firstName);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ProfileItem{");
        sb.append("photo50=").append(this.photo50);
        sb.append(", id=").append(this.id);
        sb.append(", photo100=").append(this.photo100);
        sb.append(", firstName='").append(this.firstName).append("'");
        sb.append('}');
        return sb.toString();
    }
}
