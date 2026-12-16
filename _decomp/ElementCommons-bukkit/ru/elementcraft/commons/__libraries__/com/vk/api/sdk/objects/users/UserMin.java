// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UserMin implements Validable
{
    @SerializedName("can_access_closed")
    private Boolean canAccessClosed;
    @SerializedName("deactivated")
    private String deactivated;
    @SerializedName("first_name")
    private String firstName;
    @SerializedName("hidden")
    private Integer hidden;
    @SerializedName("id")
    @Required
    private Long id;
    @SerializedName("is_closed")
    private Boolean isClosed;
    @SerializedName("last_name")
    private String lastName;
    
    public Boolean getCanAccessClosed() {
        return this.canAccessClosed;
    }
    
    public UserMin setCanAccessClosed(final Boolean canAccessClosed) {
        this.canAccessClosed = canAccessClosed;
        return this;
    }
    
    public String getDeactivated() {
        return this.deactivated;
    }
    
    public UserMin setDeactivated(final String deactivated) {
        this.deactivated = deactivated;
        return this;
    }
    
    public String getFirstName() {
        return this.firstName;
    }
    
    public UserMin setFirstName(final String firstName) {
        this.firstName = firstName;
        return this;
    }
    
    public Integer getHidden() {
        return this.hidden;
    }
    
    public UserMin setHidden(final Integer hidden) {
        this.hidden = hidden;
        return this;
    }
    
    public Long getId() {
        return this.id;
    }
    
    public UserMin setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsClosed() {
        return this.isClosed;
    }
    
    public UserMin setIsClosed(final Boolean isClosed) {
        this.isClosed = isClosed;
        return this;
    }
    
    public String getLastName() {
        return this.lastName;
    }
    
    public UserMin setLastName(final String lastName) {
        this.lastName = lastName;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canAccessClosed, this.lastName, this.firstName, this.hidden, this.isClosed, this.id, this.deactivated);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserMin userMin = (UserMin)o;
        return Objects.equals(this.canAccessClosed, userMin.canAccessClosed) && Objects.equals(this.hidden, userMin.hidden) && Objects.equals(this.lastName, userMin.lastName) && Objects.equals(this.id, userMin.id) && Objects.equals(this.firstName, userMin.firstName) && Objects.equals(this.deactivated, userMin.deactivated) && Objects.equals(this.isClosed, userMin.isClosed);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserMin{");
        sb.append("canAccessClosed=").append(this.canAccessClosed);
        sb.append(", hidden=").append(this.hidden);
        sb.append(", lastName='").append(this.lastName).append("'");
        sb.append(", id=").append(this.id);
        sb.append(", firstName='").append(this.firstName).append("'");
        sb.append(", deactivated='").append(this.deactivated).append("'");
        sb.append(", isClosed=").append(this.isClosed);
        sb.append('}');
        return sb.toString();
    }
}
