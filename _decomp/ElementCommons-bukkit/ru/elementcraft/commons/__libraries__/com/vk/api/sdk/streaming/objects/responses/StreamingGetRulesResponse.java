// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects.responses;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects.StreamingRule;
import java.util.List;

public class StreamingGetRulesResponse extends StreamingResponse
{
    @SerializedName("rules")
    private List<StreamingRule> rules;
    
    public List<StreamingRule> getRules() {
        return this.rules;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final StreamingGetRulesResponse that = (StreamingGetRulesResponse)o;
        return Objects.equals(this.rules, that.rules);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), this.rules);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingGetRulesResponse{");
        sb.append("rules=").append(this.rules);
        sb.append('}');
        return sb.toString();
    }
}
