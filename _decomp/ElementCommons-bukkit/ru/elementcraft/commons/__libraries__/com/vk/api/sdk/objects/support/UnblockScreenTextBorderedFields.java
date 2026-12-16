// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenTextBorderedFields implements UnblockScreenItem, Validable
{
    @SerializedName("notify_btn")
    private Boolean notifyBtn;
    @SerializedName("text")
    private String text;
    @SerializedName("type")
    @Required
    private UnblockScreenTextBorderedFieldsType type;
    
    public Boolean getNotifyBtn() {
        return this.notifyBtn;
    }
    
    public UnblockScreenTextBorderedFields setNotifyBtn(final Boolean notifyBtn) {
        this.notifyBtn = notifyBtn;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public UnblockScreenTextBorderedFields setText(final String text) {
        this.text = text;
        return this;
    }
    
    public UnblockScreenTextBorderedFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenTextBorderedFields setType(final UnblockScreenTextBorderedFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.notifyBtn, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenTextBorderedFields unblockScreenTextBorderedFields = (UnblockScreenTextBorderedFields)o;
        return Objects.equals(this.notifyBtn, unblockScreenTextBorderedFields.notifyBtn) && Objects.equals(this.text, unblockScreenTextBorderedFields.text) && Objects.equals(this.type, unblockScreenTextBorderedFields.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenTextBorderedFields{");
        sb.append("notifyBtn=").append(this.notifyBtn);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
