// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.longpoll.responses;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.LongPollServerSettings;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class GetLongPollSettingsResponse
{
    @SerializedName("is_enabled")
    private Boolean isEnabled;
    @SerializedName("events")
    private LongPollServerSettings events;
    
    public Boolean isEnabled() {
        return this.isEnabled;
    }
    
    public LongPollServerSettings getEvents() {
        return this.events;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetLongPollSettingsResponse that = (GetLongPollSettingsResponse)o;
        return Objects.equals(this.isEnabled, that.isEnabled) && Objects.equals(this.events, that.events);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isEnabled, this.events);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("GetLongPollSettingsResponse{");
        sb.append("isEnabled=").append(this.isEnabled);
        sb.append(", events=").append(this.events);
        sb.append('}');
        return sb.toString();
    }
}
