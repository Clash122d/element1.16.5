// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.rules.payloads;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class StreamingDeleteRulePayload
{
    @SerializedName("tag")
    private String tag;
    
    public StreamingDeleteRulePayload(final String tag) {
        this.tag = tag;
    }
    
    public String getTag() {
        return this.tag;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StreamingDeleteRulePayload that = (StreamingDeleteRulePayload)o;
        return Objects.equals(this.tag, that.tag);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.tag);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingDeleteRulePayload{");
        sb.append("tag='").append(this.tag).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
