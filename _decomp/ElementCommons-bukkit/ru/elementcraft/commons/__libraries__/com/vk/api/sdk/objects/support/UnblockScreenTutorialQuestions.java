// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.support;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class UnblockScreenTutorialQuestions implements Validable
{
    @SerializedName("answers")
    private List<UnblockScreenTutorialAnswers> answers;
    @SerializedName("id")
    private String id;
    @SerializedName("title")
    private String title;
    
    public List<UnblockScreenTutorialAnswers> getAnswers() {
        return this.answers;
    }
    
    public UnblockScreenTutorialQuestions setAnswers(final List<UnblockScreenTutorialAnswers> answers) {
        this.answers = answers;
        return this;
    }
    
    public String getId() {
        return this.id;
    }
    
    public UnblockScreenTutorialQuestions setId(final String id) {
        this.id = id;
        return this;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public UnblockScreenTutorialQuestions setTitle(final String title) {
        this.title = title;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.answers, this.id, this.title);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UnblockScreenTutorialQuestions unblockScreenTutorialQuestions = (UnblockScreenTutorialQuestions)o;
        return Objects.equals(this.answers, unblockScreenTutorialQuestions.answers) && Objects.equals(this.id, unblockScreenTutorialQuestions.id) && Objects.equals(this.title, unblockScreenTutorialQuestions.title);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("UnblockScreenTutorialQuestions{");
        sb.append("answers=").append(this.answers);
        sb.append(", id='").append(this.id).append("'");
        sb.append(", title='").append(this.title).append("'");
        sb.append('}');
        return sb.toString();
    }
}
