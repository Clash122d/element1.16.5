// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ads;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class PostEasyPromote implements Validable
{
    @SerializedName("ad_id")
    private Integer adId;
    @SerializedName("button_text")
    private String buttonText;
    @SerializedName("is_ad_not_easy")
    private Boolean isAdNotEasy;
    @SerializedName("label_text")
    private String labelText;
    @SerializedName("text")
    private String text;
    @SerializedName("top_union_id")
    private Integer topUnionId;
    @SerializedName("type")
    private Integer type;
    
    public Integer getAdId() {
        return this.adId;
    }
    
    public PostEasyPromote setAdId(final Integer adId) {
        this.adId = adId;
        return this;
    }
    
    public String getButtonText() {
        return this.buttonText;
    }
    
    public PostEasyPromote setButtonText(final String buttonText) {
        this.buttonText = buttonText;
        return this;
    }
    
    public Boolean getIsAdNotEasy() {
        return this.isAdNotEasy;
    }
    
    public PostEasyPromote setIsAdNotEasy(final Boolean isAdNotEasy) {
        this.isAdNotEasy = isAdNotEasy;
        return this;
    }
    
    public String getLabelText() {
        return this.labelText;
    }
    
    public PostEasyPromote setLabelText(final String labelText) {
        this.labelText = labelText;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public PostEasyPromote setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Integer getTopUnionId() {
        return this.topUnionId;
    }
    
    public PostEasyPromote setTopUnionId(final Integer topUnionId) {
        this.topUnionId = topUnionId;
        return this;
    }
    
    public Integer getType() {
        return this.type;
    }
    
    public PostEasyPromote setType(final Integer type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.buttonText, this.adId, this.labelText, this.text, this.topUnionId, this.isAdNotEasy, this.type);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final PostEasyPromote postEasyPromote = (PostEasyPromote)o;
        return Objects.equals(this.adId, postEasyPromote.adId) && Objects.equals(this.labelText, postEasyPromote.labelText) && Objects.equals(this.topUnionId, postEasyPromote.topUnionId) && Objects.equals(this.buttonText, postEasyPromote.buttonText) && Objects.equals(this.isAdNotEasy, postEasyPromote.isAdNotEasy) && Objects.equals(this.text, postEasyPromote.text) && Objects.equals(this.type, postEasyPromote.type);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("PostEasyPromote{");
        sb.append("adId=").append(this.adId);
        sb.append(", labelText='").append(this.labelText).append("'");
        sb.append(", topUnionId=").append(this.topUnionId);
        sb.append(", buttonText='").append(this.buttonText).append("'");
        sb.append(", isAdNotEasy=").append(this.isAdNotEasy);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", type=").append(this.type);
        sb.append('}');
        return sb.toString();
    }
}
