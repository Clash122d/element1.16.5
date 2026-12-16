// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PromoBlock implements Validable
{
    @SerializedName("is_advice")
    @Required
    private Boolean isAdvice;
    @SerializedName("name")
    @Required
    private String name;
    @SerializedName("not_animated")
    @Required
    private Boolean notAnimated;
    @SerializedName("photo_100")
    @Required
    private String photo100;
    @SerializedName("photo_50")
    @Required
    private String photo50;
    
    public Boolean getIsAdvice() {
        return this.isAdvice;
    }
    
    public PromoBlock setIsAdvice(final Boolean isAdvice) {
        this.isAdvice = isAdvice;
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public PromoBlock setName(final String name) {
        this.name = name;
        return this;
    }
    
    public Boolean getNotAnimated() {
        return this.notAnimated;
    }
    
    public PromoBlock setNotAnimated(final Boolean notAnimated) {
        this.notAnimated = notAnimated;
        return this;
    }
    
    public String getPhoto100() {
        return this.photo100;
    }
    
    public PromoBlock setPhoto100(final String photo100) {
        this.photo100 = photo100;
        return this;
    }
    
    public String getPhoto50() {
        return this.photo50;
    }
    
    public PromoBlock setPhoto50(final String photo50) {
        this.photo50 = photo50;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.photo100, this.notAnimated, this.name, this.photo50, this.isAdvice);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PromoBlock promoBlock = (PromoBlock)o;
        return Objects.equals(this.photo50, promoBlock.photo50) && Objects.equals(this.name, promoBlock.name) && Objects.equals(this.isAdvice, promoBlock.isAdvice) && Objects.equals(this.notAnimated, promoBlock.notAnimated) && Objects.equals(this.photo100, promoBlock.photo100);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PromoBlock{");
        sb.append("photo50='").append(this.photo50).append("'");
        sb.append(", name='").append(this.name).append("'");
        sb.append(", isAdvice=").append(this.isAdvice);
        sb.append(", notAnimated=").append(this.notAnimated);
        sb.append(", photo100='").append(this.photo100).append("'");
        sb.append('}');
        return sb.toString();
    }
}
