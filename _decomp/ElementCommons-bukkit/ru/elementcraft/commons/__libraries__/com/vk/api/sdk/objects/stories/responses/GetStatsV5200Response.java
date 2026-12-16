// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.responses;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.stories.StatCategory;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class GetStatsV5200Response implements Validable
{
    @SerializedName("achievement")
    private String achievement;
    @SerializedName("achievement_subtitle")
    private String achievementSubtitle;
    @SerializedName("categories")
    private List<StatCategory> categories;
    @SerializedName("need_privacy_block")
    private Boolean needPrivacyBlock;
    @SerializedName("preview")
    private String preview;
    
    public String getAchievement() {
        return this.achievement;
    }
    
    public GetStatsV5200Response setAchievement(final String achievement) {
        this.achievement = achievement;
        return this;
    }
    
    public String getAchievementSubtitle() {
        return this.achievementSubtitle;
    }
    
    public GetStatsV5200Response setAchievementSubtitle(final String achievementSubtitle) {
        this.achievementSubtitle = achievementSubtitle;
        return this;
    }
    
    public List<StatCategory> getCategories() {
        return this.categories;
    }
    
    public GetStatsV5200Response setCategories(final List<StatCategory> categories) {
        this.categories = categories;
        return this;
    }
    
    public Boolean getNeedPrivacyBlock() {
        return this.needPrivacyBlock;
    }
    
    public GetStatsV5200Response setNeedPrivacyBlock(final Boolean needPrivacyBlock) {
        this.needPrivacyBlock = needPrivacyBlock;
        return this;
    }
    
    public String getPreview() {
        return this.preview;
    }
    
    public GetStatsV5200Response setPreview(final String preview) {
        this.preview = preview;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.preview, this.achievementSubtitle, this.achievement, this.needPrivacyBlock, this.categories);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GetStatsV5200Response getStatsV5200Response = (GetStatsV5200Response)o;
        return Objects.equals(this.preview, getStatsV5200Response.preview) && Objects.equals(this.achievement, getStatsV5200Response.achievement) && Objects.equals(this.categories, getStatsV5200Response.categories) && Objects.equals(this.achievementSubtitle, getStatsV5200Response.achievementSubtitle) && Objects.equals(this.needPrivacyBlock, getStatsV5200Response.needPrivacyBlock);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("GetStatsV5200Response{");
        sb.append("preview='").append(this.preview).append("'");
        sb.append(", achievement='").append(this.achievement).append("'");
        sb.append(", categories=").append(this.categories);
        sb.append(", achievementSubtitle='").append(this.achievementSubtitle).append("'");
        sb.append(", needPrivacyBlock=").append(this.needPrivacyBlock);
        sb.append('}');
        return sb.toString();
    }
}
