// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.groups;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class CallbackSettings implements Validable
{
    @SerializedName("api_version")
    private String apiVersion;
    @SerializedName("events")
    private LongPollEvents events;
    
    public String getApiVersion() {
        return this.apiVersion;
    }
    
    public CallbackSettings setApiVersion(final String apiVersion) {
        this.apiVersion = apiVersion;
        return this;
    }
    
    public LongPollEvents getEvents() {
        return this.events;
    }
    
    public CallbackSettings setEvents(final LongPollEvents events) {
        this.events = events;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.apiVersion, this.events);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CallbackSettings callbackSettings = (CallbackSettings)o;
        return Objects.equals(this.apiVersion, callbackSettings.apiVersion) && Objects.equals(this.events, callbackSettings.events);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("CallbackSettings{");
        sb.append("apiVersion='").append(this.apiVersion).append("'");
        sb.append(", events=").append(this.events);
        sb.append('}');
        return sb.toString();
    }
}
