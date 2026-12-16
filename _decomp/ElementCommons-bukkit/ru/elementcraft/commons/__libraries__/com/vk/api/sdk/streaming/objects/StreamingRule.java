// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.streaming.objects;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;

public class StreamingRule
{
    @SerializedName("tag")
    private String tag;
    @SerializedName("value")
    private String value;
    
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
        final StreamingRule that = (StreamingRule)o;
        return Objects.equals(this.tag, that.tag) && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.tag, this.value);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("StreamingRule{");
        sb.append("tag='").append(this.tag).append('\'');
        sb.append(", value='").append(this.value).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
