// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenContentBlockFields implements UnblockScreenItem, Validable
{
    @SerializedName("content_type")
    private UnblockScreenContentBlockFieldsContentType contentType;
    @SerializedName("type")
    @Required
    private UnblockScreenContentBlockFieldsType type;
    
    public UnblockScreenContentBlockFieldsContentType getContentType() {
        return this.contentType;
    }
    
    public UnblockScreenContentBlockFields setContentType(final UnblockScreenContentBlockFieldsContentType contentType) {
        this.contentType = contentType;
        return this;
    }
    
    public UnblockScreenContentBlockFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenContentBlockFields setType(final UnblockScreenContentBlockFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.type, this.contentType);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenContentBlockFields unblockScreenContentBlockFields = (UnblockScreenContentBlockFields)o;
        return Objects.equals(this.contentType, unblockScreenContentBlockFields.contentType) && Objects.equals(this.type, unblockScreenContentBlockFields.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenContentBlockFields{");
        sb.append("contentType='").append(this.contentType).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
