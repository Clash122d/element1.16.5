// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.callback.longpoll.responses;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class GetLongPollEventsResponse
{
    @SerializedName("ts")
    private String ts;
    @SerializedName("updates")
    private List<JsonObject> updates;
    
    public String getTs() {
        return this.ts;
    }
    
    public List<JsonObject> getUpdates() {
        return this.updates;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetLongPollEventsResponse that = (GetLongPollEventsResponse)o;
        return Objects.equals(this.ts, that.ts) && Objects.equals(this.updates, that.updates);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.ts, this.updates);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("GetLongPollEventsResponse{");
        sb.append("ts=").append(this.ts);
        sb.append(", updates=").append(this.updates);
        sb.append('}');
        return sb.toString();
    }
}
