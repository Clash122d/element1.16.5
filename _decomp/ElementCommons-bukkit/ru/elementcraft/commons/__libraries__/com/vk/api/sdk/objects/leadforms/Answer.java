// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.leadforms;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Answer implements Validable
{
    @SerializedName("answer")
    @Required
    private AnswerOneOf answer;
    @SerializedName("key")
    @Required
    private String key;
    
    public AnswerOneOf getAnswer() {
        return this.answer;
    }
    
    public Answer setAnswer(final AnswerOneOf answer) {
        this.answer = answer;
        return this;
    }
    
    public String getKey() {
        return this.key;
    }
    
    public Answer setKey(final String key) {
        this.key = key;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.answer, this.key);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Answer answer = (Answer)o;
        return Objects.equals(answer, answer.answer) && Objects.equals(this.key, answer.key);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Answer{");
        sb.append("answer=").append(this.answer);
        sb.append(", key='").append(this.key).append("'");
        sb.append('}');
        return sb.toString();
    }
}
