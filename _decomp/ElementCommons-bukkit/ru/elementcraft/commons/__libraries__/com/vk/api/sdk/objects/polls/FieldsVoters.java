// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.polls;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class FieldsVoters implements Validable
{
    @SerializedName("answer_id")
    private Long answerId;
    @SerializedName("answer_offset")
    private String answerOffset;
    @SerializedName("users")
    private VotersFieldsUsers users;
    
    public Long getAnswerId() {
        return this.answerId;
    }
    
    public FieldsVoters setAnswerId(final Long answerId) {
        this.answerId = answerId;
        return this;
    }
    
    public String getAnswerOffset() {
        return this.answerOffset;
    }
    
    public FieldsVoters setAnswerOffset(final String answerOffset) {
        this.answerOffset = answerOffset;
        return this;
    }
    
    public VotersFieldsUsers getUsers() {
        return this.users;
    }
    
    public FieldsVoters setUsers(final VotersFieldsUsers users) {
        this.users = users;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.answerId, this.answerOffset, this.users);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final FieldsVoters fieldsVoters = (FieldsVoters)o;
        return Objects.equals(this.answerOffset, fieldsVoters.answerOffset) && Objects.equals(this.answerId, fieldsVoters.answerId) && Objects.equals(this.users, fieldsVoters.users);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("FieldsVoters{");
        sb.append("answerOffset='").append(this.answerOffset).append("'");
        sb.append(", answerId=").append(this.answerId);
        sb.append(", users=").append(this.users);
        sb.append('}');
        return sb.toString();
    }
}
