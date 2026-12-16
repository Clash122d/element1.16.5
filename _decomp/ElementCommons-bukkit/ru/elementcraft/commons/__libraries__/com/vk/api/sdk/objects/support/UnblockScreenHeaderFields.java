// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenHeaderFields implements UnblockScreenItem, Validable
{
    @SerializedName("exit_btn")
    private Boolean exitBtn;
    @SerializedName("gradient")
    private Boolean gradient;
    @SerializedName("image")
    private String image;
    @SerializedName("subheader")
    private String subheader;
    @SerializedName("text")
    private String text;
    @SerializedName("type")
    @Required
    private UnblockScreenHeaderFieldsType type;
    
    public Boolean getExitBtn() {
        return this.exitBtn;
    }
    
    public UnblockScreenHeaderFields setExitBtn(final Boolean exitBtn) {
        this.exitBtn = exitBtn;
        return this;
    }
    
    public Boolean getGradient() {
        return this.gradient;
    }
    
    public UnblockScreenHeaderFields setGradient(final Boolean gradient) {
        this.gradient = gradient;
        return this;
    }
    
    public String getImage() {
        return this.image;
    }
    
    public UnblockScreenHeaderFields setImage(final String image) {
        this.image = image;
        return this;
    }
    
    public String getSubheader() {
        return this.subheader;
    }
    
    public UnblockScreenHeaderFields setSubheader(final String subheader) {
        this.subheader = subheader;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public UnblockScreenHeaderFields setText(final String text) {
        this.text = text;
        return this;
    }
    
    public UnblockScreenHeaderFieldsType getType() {
        return this.type;
    }
    
    public UnblockScreenHeaderFields setType(final UnblockScreenHeaderFieldsType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.image, this.subheader, this.exitBtn, this.gradient, this.text, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenHeaderFields unblockScreenHeaderFields = (UnblockScreenHeaderFields)o;
        return Objects.equals(this.image, unblockScreenHeaderFields.image) && Objects.equals(this.subheader, unblockScreenHeaderFields.subheader) && Objects.equals(this.exitBtn, unblockScreenHeaderFields.exitBtn) && Objects.equals(this.gradient, unblockScreenHeaderFields.gradient) && Objects.equals(this.text, unblockScreenHeaderFields.text) && Objects.equals(this.type, unblockScreenHeaderFields.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenHeaderFields{");
        sb.append("image='").append(this.image).append("'");
        sb.append(", subheader='").append(this.subheader).append("'");
        sb.append(", exitBtn=").append(this.exitBtn);
        sb.append(", gradient=").append(this.gradient);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", type='").append(this.type).append("'");
        sb.append('}');
        return sb.toString();
    }
}
