// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenTutorialAnswers implements Validable
{
    @SerializedName("explanation")
    private String explanation;
    @SerializedName("id")
    private String id;
    @SerializedName("is_right")
    private Boolean isRight;
    @SerializedName("title")
    private String title;
    
    public String getExplanation() {
        return this.explanation;
    }
    
    public UnblockScreenTutorialAnswers setExplanation(final String explanation) {
        this.explanation = explanation;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public UnblockScreenTutorialAnswers setId(final String id) {
        this.id = id;
        return this;
    }
    
    public Boolean getIsRight() {
        return this.isRight;
    }
    
    public UnblockScreenTutorialAnswers setIsRight(final Boolean isRight) {
        this.isRight = isRight;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public UnblockScreenTutorialAnswers setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.isRight, this.id, this.explanation, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenTutorialAnswers unblockScreenTutorialAnswers = (UnblockScreenTutorialAnswers)o;
        return Objects.equals(this.id, unblockScreenTutorialAnswers.id) && Objects.equals(this.isRight, unblockScreenTutorialAnswers.isRight) && Objects.equals(this.explanation, unblockScreenTutorialAnswers.explanation) && Objects.equals(this.title, unblockScreenTutorialAnswers.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenTutorialAnswers{");
        sb.append("id='").append(this.id).append("'");
        sb.append(", isRight=").append(this.isRight);
        sb.append(", explanation='").append(this.explanation).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
