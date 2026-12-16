// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class ItemWallpostFeedback implements Validable
{
    @SerializedName("answers")
    private List<ItemWallpostFeedbackAnswer> answers;
    @SerializedName("descriptions")
    private List<String> descriptions;
    @SerializedName("gratitude")
    private String gratitude;
    @SerializedName("question")
    @Required
    private String question;
    @SerializedName("stars_count")
    private Integer starsCount;
    @SerializedName("track_code")
    private String trackCode;
    @SerializedName("type")
    @Required
    private ItemWallpostFeedbackType type;
    
    public List<ItemWallpostFeedbackAnswer> getAnswers() {
        return this.answers;
    }
    
    public ItemWallpostFeedback setAnswers(final List<ItemWallpostFeedbackAnswer> answers) {
        this.answers = answers;
        return this;
    }
    
    public List<String> getDescriptions() {
        return this.descriptions;
    }
    
    public ItemWallpostFeedback setDescriptions(final List<String> descriptions) {
        this.descriptions = descriptions;
        return this;
    }
    
    public String getGratitude() {
        return this.gratitude;
    }
    
    public ItemWallpostFeedback setGratitude(final String gratitude) {
        this.gratitude = gratitude;
        return this;
    }
    
    public String getQuestion() {
        return this.question;
    }
    
    public ItemWallpostFeedback setQuestion(final String question) {
        this.question = question;
        return this;
    }
    
    public Integer getStarsCount() {
        return this.starsCount;
    }
    
    public ItemWallpostFeedback setStarsCount(final Integer starsCount) {
        this.starsCount = starsCount;
        return this;
    }
    
    public String getTrackCode() {
        return this.trackCode;
    }
    
    public ItemWallpostFeedback setTrackCode(final String trackCode) {
        this.trackCode = trackCode;
        return this;
    }
    
    public ItemWallpostFeedbackType getType() {
        return this.type;
    }
    
    public ItemWallpostFeedback setType(final ItemWallpostFeedbackType type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.trackCode, this.question, this.starsCount, this.gratitude, this.answers, this.type, this.descriptions);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ItemWallpostFeedback itemWallpostFeedback = (ItemWallpostFeedback)o;
        return Objects.equals(this.question, itemWallpostFeedback.question) && Objects.equals(this.gratitude, itemWallpostFeedback.gratitude) && Objects.equals(this.starsCount, itemWallpostFeedback.starsCount) && Objects.equals(this.answers, itemWallpostFeedback.answers) && Objects.equals(this.trackCode, itemWallpostFeedback.trackCode) && Objects.equals(this.type, itemWallpostFeedback.type) && Objects.equals(this.descriptions, itemWallpostFeedback.descriptions);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("ItemWallpostFeedback{");
        sb.append("question='").append(this.question).append("'");
        sb.append(", gratitude='").append(this.gratitude).append("'");
        sb.append(", starsCount=").append(this.starsCount);
        sb.append(", answers=").append(this.answers);
        sb.append(", trackCode='").append(this.trackCode).append("'");
        sb.append(", type=").append(this.type);
        sb.append(", descriptions='").append(this.descriptions).append("'");
        sb.append('}');
        return sb.toString();
    }
}
