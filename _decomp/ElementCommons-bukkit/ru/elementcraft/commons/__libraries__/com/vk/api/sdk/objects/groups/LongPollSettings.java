// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class LongPollSettings implements Validable
{
    @SerializedName("api_version")
    private String apiVersion;
    @SerializedName("events")
    @Required
    private LongPollEvents events;
    @SerializedName("is_enabled")
    @Required
    private Boolean isEnabled;
    
    public String getApiVersion() {
        return this.apiVersion;
    }
    
    public LongPollSettings setApiVersion(final String apiVersion) {
        this.apiVersion = apiVersion;
        return this;
    }
    
    public LongPollEvents getEvents() {
        return this.events;
    }
    
    public LongPollSettings setEvents(final LongPollEvents events) {
        this.events = events;
        return this;
    }
    
    public Boolean getIsEnabled() {
        return this.isEnabled;
    }
    
    public LongPollSettings setIsEnabled(final Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.apiVersion, this.isEnabled, this.events);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final LongPollSettings longPollSettings = (LongPollSettings)o;
        return Objects.equals(this.isEnabled, longPollSettings.isEnabled) && Objects.equals(this.apiVersion, longPollSettings.apiVersion) && Objects.equals(this.events, longPollSettings.events);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("LongPollSettings{");
        sb.append("isEnabled=").append(this.isEnabled);
        sb.append(", apiVersion='").append(this.apiVersion).append("'");
        sb.append(", events=").append(this.events);
        sb.append('}');
        return sb.toString();
    }
}
