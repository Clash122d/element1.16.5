// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class SettingsTwitter implements Validable
{
    @SerializedName("name")
    private String name;
    @SerializedName("status")
    @Required
    private SettingsTwitterStatus status;
    
    public String getName() {
        return this.name;
    }
    
    public SettingsTwitter setName(final String name) {
        this.name = name;
        return this;
    }
    
    public SettingsTwitterStatus getStatus() {
        return this.status;
    }
    
    public SettingsTwitter setStatus(final SettingsTwitterStatus status) {
        this.status = status;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.status);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SettingsTwitter settingsTwitter = (SettingsTwitter)o;
        return Objects.equals(this.name, settingsTwitter.name) && Objects.equals(this.status, settingsTwitter.status);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("SettingsTwitter{");
        sb.append("name='").append(this.name).append("'");
        sb.append(", status='").append(this.status).append("'");
        sb.append('}');
        return sb.toString();
    }
}
