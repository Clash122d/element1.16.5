// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class RejectReason implements Validable
{
    @SerializedName("comment")
    private String comment;
    @SerializedName("rules")
    private List<Rules> rules;
    
    public String getComment() {
        return this.comment;
    }
    
    public RejectReason setComment(final String comment) {
        this.comment = comment;
        return this;
    }
    
    public List<Rules> getRules() {
        return this.rules;
    }
    
    public RejectReason setRules(final List<Rules> rules) {
        this.rules = rules;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.comment, this.rules);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RejectReason rejectReason = (RejectReason)o;
        return Objects.equals(this.comment, rejectReason.comment) && Objects.equals(this.rules, rejectReason.rules);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("RejectReason{");
        sb.append("comment='").append(this.comment).append("'");
        sb.append(", rules=").append(this.rules);
        sb.append('}');
        return sb.toString();
    }
}
