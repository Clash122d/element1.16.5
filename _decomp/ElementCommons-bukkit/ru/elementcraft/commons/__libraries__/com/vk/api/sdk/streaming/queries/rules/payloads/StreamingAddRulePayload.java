// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.queries.rules.payloads;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class StreamingAddRulePayload
{
    @SerializedName("rule")
    private Rule rule;
    
    public StreamingAddRulePayload(final String tag, final String value) {
        this.rule = new Rule(tag, value);
    }
    
    public Rule getRule() {
        return this.rule;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StreamingAddRulePayload that = (StreamingAddRulePayload)o;
        return Objects.equals(this.rule, that.rule);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.rule);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingAddRulePayload{");
        sb.append("rule=").append(this.rule);
        sb.append('}');
        return sb.toString();
    }
    
    class Rule
    {
        @SerializedName("tag")
        private String tag;
        @SerializedName("value")
        private String value;
        
        public Rule(final String tag, final String value) {
            this.tag = tag;
            this.value = value;
        }
        
        public String getTag() {
            return this.tag;
        }
        
        public String getValue() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final Rule that = (Rule)o;
            return Objects.equals(this.tag, that.tag) && Objects.equals(this.value, that.value);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.tag, this.value);
        }
        
        @Override
        public String toString() {
            final StringBuilder sb = new StringBuilder("Rule{");
            sb.append("tag='").append(this.tag).append('\'');
            sb.append(", value='").append(this.value).append('\'');
            sb.append('}');
            return sb.toString();
        }
    }
}
