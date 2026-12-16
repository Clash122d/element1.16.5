// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class MessageAction implements Validable
{
    @SerializedName("conversation_message_id")
    private Integer conversationMessageId;
    @SerializedName("email")
    private String email;
    @SerializedName("member_id")
    private Long memberId;
    @SerializedName("message")
    private String message;
    @SerializedName("photo")
    private MessageActionPhoto photo;
    @SerializedName("text")
    private String text;
    @SerializedName("type")
    @Required
    private MessageActionStatus type;
    
    public Integer getConversationMessageId() {
        return this.conversationMessageId;
    }
    
    public MessageAction setConversationMessageId(final Integer conversationMessageId) {
        this.conversationMessageId = conversationMessageId;
        return this;
    }
    
    public String getEmail() {
        return this.email;
    }
    
    public MessageAction setEmail(final String email) {
        this.email = email;
        return this;
    }
    
    public Long getMemberId() {
        return this.memberId;
    }
    
    public MessageAction setMemberId(final Long memberId) {
        this.memberId = memberId;
        return this;
    }
    
    public String getMessage() {
        return this.message;
    }
    
    public MessageAction setMessage(final String message) {
        this.message = message;
        return this;
    }
    
    public MessageActionPhoto getPhoto() {
        return this.photo;
    }
    
    public MessageAction setPhoto(final MessageActionPhoto photo) {
        this.photo = photo;
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public MessageAction setText(final String text) {
        this.text = text;
        return this;
    }
    
    public MessageActionStatus getType() {
        return this.type;
    }
    
    public MessageAction setType(final MessageActionStatus type) {
        this.type = type;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.conversationMessageId, this.photo, this.text, this.message, this.type, this.email, this.memberId);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MessageAction messageAction = (MessageAction)o;
        return Objects.equals(this.memberId, messageAction.memberId) && Objects.equals(this.photo, messageAction.photo) && Objects.equals(this.text, messageAction.text) && Objects.equals(this.message, messageAction.message) && Objects.equals(this.type, messageAction.type) && Objects.equals(this.email, messageAction.email) && Objects.equals(this.conversationMessageId, messageAction.conversationMessageId);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("MessageAction{");
        sb.append("memberId=").append(this.memberId);
        sb.append(", photo=").append(this.photo);
        sb.append(", text='").append(this.text).append("'");
        sb.append(", message='").append(this.message).append("'");
        sb.append(", type=").append(this.type);
        sb.append(", email='").append(this.email).append("'");
        sb.append(", conversationMessageId=").append(this.conversationMessageId);
        sb.append('}');
        return sb.toString();
    }
}
