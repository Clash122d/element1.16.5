// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.account;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.net.URI;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.UserSettingsXtr;

public class UserSettings extends UserSettingsXtr implements Validable
{
    @SerializedName("can_access_closed")
    private Boolean canAccessClosed;
    @SerializedName("deactivated")
    private String deactivated;
    @SerializedName("hidden")
    private Integer hidden;
    @SerializedName("id")
    @Required
    private Long id;
    @SerializedName("is_closed")
    private Boolean isClosed;
    @SerializedName("is_service_account")
    private Boolean isServiceAccount;
    @SerializedName("photo_200")
    private URI photo200;
    
    public Boolean getCanAccessClosed() {
        return this.canAccessClosed;
    }
    
    public UserSettings setCanAccessClosed(final Boolean canAccessClosed) {
        this.canAccessClosed = canAccessClosed;
        return this;
    }
    
    public String getDeactivated() {
        return this.deactivated;
    }
    
    public UserSettings setDeactivated(final String deactivated) {
        this.deactivated = deactivated;
        return this;
    }
    
    public Integer getHidden() {
        return this.hidden;
    }
    
    public UserSettings setHidden(final Integer hidden) {
        this.hidden = hidden;
        return this;
    }
    
    public Long getId() {
        return this.id;
    }
    
    public UserSettings setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsClosed() {
        return this.isClosed;
    }
    
    public UserSettings setIsClosed(final Boolean isClosed) {
        this.isClosed = isClosed;
        return this;
    }
    
    public Boolean getIsServiceAccount() {
        return this.isServiceAccount;
    }
    
    public UserSettings setIsServiceAccount(final Boolean isServiceAccount) {
        this.isServiceAccount = isServiceAccount;
        return this;
    }
    
    public URI getPhoto200() {
        return this.photo200;
    }
    
    public UserSettings setPhoto200(final URI photo200) {
        this.photo200 = photo200;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.canAccessClosed, this.hidden, this.isClosed, this.id, this.photo200, this.deactivated, this.isServiceAccount);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserSettings userSettings = (UserSettings)o;
        return Objects.equals(this.canAccessClosed, userSettings.canAccessClosed) && Objects.equals(this.hidden, userSettings.hidden) && Objects.equals(this.isServiceAccount, userSettings.isServiceAccount) && Objects.equals(this.id, userSettings.id) && Objects.equals(this.photo200, userSettings.photo200) && Objects.equals(this.deactivated, userSettings.deactivated) && Objects.equals(this.isClosed, userSettings.isClosed);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    @Override
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UserSettings{");
        sb.append("canAccessClosed=").append(this.canAccessClosed);
        sb.append(", hidden=").append(this.hidden);
        sb.append(", isServiceAccount=").append(this.isServiceAccount);
        sb.append(", id=").append(this.id);
        sb.append(", photo200=").append(this.photo200);
        sb.append(", deactivated='").append(this.deactivated).append("'");
        sb.append(", isClosed=").append(this.isClosed);
        sb.append('}');
        return sb.toString();
    }
}
