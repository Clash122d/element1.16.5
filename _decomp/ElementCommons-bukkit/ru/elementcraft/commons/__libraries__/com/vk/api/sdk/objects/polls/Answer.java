// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Answer implements Validable
{
    @SerializedName("id")
    @Required
    private Long id;
    @SerializedName("rate")
    @Required
    private Number rate;
    @SerializedName("text")
    @Required
    private String text;
    @SerializedName("votes")
    @Required
    private Integer votes;
    
    public Long getId() {
        return this.id;
    }
    
    public Answer setId(final Long id) {
        this.id = id;
        return this;
    }
    
    public Number getRate() {
        return this.rate;
    }
    
    public Answer setRate(final Number rate) {
        this.rate = rate;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public Answer setText(final String text) {
        this.text = text;
        return this;
    }
    
    public Integer getVotes() {
        return this.votes;
    }
    
    public Answer setVotes(final Integer votes) {
        this.votes = votes;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.rate, this.votes, this.id, this.text);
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
        return Objects.equals(this.rate, answer.rate) && Objects.equals(this.votes, answer.votes) && Objects.equals(this.id, answer.id) && Objects.equals(this.text, answer.text);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Answer{");
        sb.append("rate=").append(this.rate);
        sb.append(", votes=").append(this.votes);
        sb.append(", id=").append(this.id);
        sb.append(", text='").append(this.text).append("'");
        sb.append('}');
        return sb.toString();
    }
}
