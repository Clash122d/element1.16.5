// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenButtonFields implements UnblockScreenItem, Validable
{
    @SerializedName("id")
    private Number id;
    @SerializedName("text")
    private String text;
    @SerializedName("type")
    @Required
    private UnblockScreenButtonFieldsType type;
    
    public Number getId() {
        return this.id;
    }
    
    public UnblockScreenButtonFields setId(final Number id) {
        this.id = id;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public UnblockScreenButtonFields setText(final String text) {
        this.text = text;
        return this;
    }
    
    public UnblockScreenButtonFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenButtonFields setType(final UnblockScreenButtonFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.text, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenButtonFields unblockScreenButtonFields = (UnblockScreenButtonFields)o;
        return Objects.equals(this.id, unblockScreenButtonFields.id) && Objects.equals(this.text, unblockScreenButtonFields.text) && Objects.equals(this.type, unblockScreenButtonFields.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenButtonFields{");
        sb.append("id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
