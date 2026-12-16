// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.messages;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import java.util.Objects;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;
import ru.elementcraft.commons.__libraries__.com.google.gson.annotations.SerializedName;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.Validable;

public class Conversation implements Validable
{
    @SerializedName("can_write")
    private ConversationCanWrite canWrite;
    @SerializedName("chat_settings")
    private ChatSettings chatSettings;
    @SerializedName("current_keyboard")
    private Keyboard currentKeyboard;
    @SerializedName("important")
    private Boolean important;
    @SerializedName("in_read")
    @Required
    private Integer inRead;
    @SerializedName("is_marked_unread")
    private Boolean isMarkedUnread;
    @SerializedName("last_conversation_message_id")
    @Required
    private Integer lastConversationMessageId;
    @SerializedName("last_message_id")
    @Required
    private Integer lastMessageId;
    @SerializedName("mentions")
    private List<Integer> mentions;
    @SerializedName("message_request_data")
    private MessageRequestData messageRequestData;
    @SerializedName("out_read")
    @Required
    private Integer outRead;
    @SerializedName("out_read_by")
    private OutReadBy outReadBy;
    @SerializedName("peer")
    @Required
    private ConversationPeer peer;
    @SerializedName("push_settings")
    private PushSettings pushSettings;
    @SerializedName("sort_id")
    private ConversationSortId sortId;
    @SerializedName("special_service_type")
    private ConversationSpecialServiceType specialServiceType;
    @SerializedName("unanswered")
    private Boolean unanswered;
    @SerializedName("unread_count")
    private Integer unreadCount;
    @SerializedName("version")
    @Required
    private Long version;
    
    public ConversationCanWrite getCanWrite() {
        return this.canWrite;
    }
    
    public Conversation setCanWrite(final ConversationCanWrite canWrite) {
        this.canWrite = canWrite;
        return this;
    }
    
    public ChatSettings getChatSettings() {
        return this.chatSettings;
    }
    
    public Conversation setChatSettings(final ChatSettings chatSettings) {
        this.chatSettings = chatSettings;
        return this;
    }
    
    public Keyboard getCurrentKeyboard() {
        return this.currentKeyboard;
    }
    
    public Conversation setCurrentKeyboard(final Keyboard currentKeyboard) {
        this.currentKeyboard = currentKeyboard;
        return this;
    }
    
    public Boolean getImportant() {
        return this.important;
    }
    
    public Conversation setImportant(final Boolean important) {
        this.important = important;
        return this;
    }
    
    public Integer getInRead() {
        return this.inRead;
    }
    
    public Conversation setInRead(final Integer inRead) {
        this.inRead = inRead;
        return this;
    }
    
    public Boolean getIsMarkedUnread() {
        return this.isMarkedUnread;
    }
    
    public Conversation setIsMarkedUnread(final Boolean isMarkedUnread) {
        this.isMarkedUnread = isMarkedUnread;
        return this;
    }
    
    public Integer getLastConversationMessageId() {
        return this.lastConversationMessageId;
    }
    
    public Conversation setLastConversationMessageId(final Integer lastConversationMessageId) {
        this.lastConversationMessageId = lastConversationMessageId;
        return this;
    }
    
    public Integer getLastMessageId() {
        return this.lastMessageId;
    }
    
    public Conversation setLastMessageId(final Integer lastMessageId) {
        this.lastMessageId = lastMessageId;
        return this;
    }
    
    public List<Integer> getMentions() {
        return this.mentions;
    }
    
    public Conversation setMentions(final List<Integer> mentions) {
        this.mentions = mentions;
        return this;
    }
    
    public MessageRequestData getMessageRequestData() {
        return this.messageRequestData;
    }
    
    public Conversation setMessageRequestData(final MessageRequestData messageRequestData) {
        this.messageRequestData = messageRequestData;
        return this;
    }
    
    public Integer getOutRead() {
        return this.outRead;
    }
    
    public Conversation setOutRead(final Integer outRead) {
        this.outRead = outRead;
        return this;
    }
    
    public OutReadBy getOutReadBy() {
        return this.outReadBy;
    }
    
    public Conversation setOutReadBy(final OutReadBy outReadBy) {
        this.outReadBy = outReadBy;
        return this;
    }
    
    public ConversationPeer getPeer() {
        return this.peer;
    }
    
    public Conversation setPeer(final ConversationPeer peer) {
        this.peer = peer;
        return this;
    }
    
    public PushSettings getPushSettings() {
        return this.pushSettings;
    }
    
    public Conversation setPushSettings(final PushSettings pushSettings) {
        this.pushSettings = pushSettings;
        return this;
    }
    
    public ConversationSortId getSortId() {
        return this.sortId;
    }
    
    public Conversation setSortId(final ConversationSortId sortId) {
        this.sortId = sortId;
        return this;
    }
    
    public ConversationSpecialServiceType getSpecialServiceType() {
        return this.specialServiceType;
    }
    
    public Conversation setSpecialServiceType(final ConversationSpecialServiceType specialServiceType) {
        this.specialServiceType = specialServiceType;
        return this;
    }
    
    public Boolean getUnanswered() {
        return this.unanswered;
    }
    
    public Conversation setUnanswered(final Boolean unanswered) {
        this.unanswered = unanswered;
        return this;
    }
    
    public Integer getUnreadCount() {
        return this.unreadCount;
    }
    
    public Conversation setUnreadCount(final Integer unreadCount) {
        this.unreadCount = unreadCount;
        return this;
    }
    
    public Long getVersion() {
        return this.version;
    }
    
    public Conversation setVersion(final Long version) {
        this.version = version;
        return this;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.outRead, this.unanswered, this.unreadCount, this.outReadBy, this.canWrite, this.isMarkedUnread, this.lastConversationMessageId, this.version, this.messageRequestData, this.important, this.chatSettings, this.sortId, this.peer, this.mentions, this.currentKeyboard, this.inRead, this.lastMessageId, this.pushSettings, this.specialServiceType);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Conversation conversation = (Conversation)o;
        return Objects.equals(this.inRead, conversation.inRead) && Objects.equals(this.canWrite, conversation.canWrite) && Objects.equals(this.chatSettings, conversation.chatSettings) && Objects.equals(this.unanswered, conversation.unanswered) && Objects.equals(this.isMarkedUnread, conversation.isMarkedUnread) && Objects.equals(this.version, conversation.version) && Objects.equals(this.sortId, conversation.sortId) && Objects.equals(this.important, conversation.important) && Objects.equals(this.lastMessageId, conversation.lastMessageId) && Objects.equals(this.specialServiceType, conversation.specialServiceType) && Objects.equals(this.unreadCount, conversation.unreadCount) && Objects.equals(this.pushSettings, conversation.pushSettings) && Objects.equals(this.peer, conversation.peer) && Objects.equals(this.currentKeyboard, conversation.currentKeyboard) && Objects.equals(this.mentions, conversation.mentions) && Objects.equals(this.messageRequestData, conversation.messageRequestData) && Objects.equals(this.outRead, conversation.outRead) && Objects.equals(this.lastConversationMessageId, conversation.lastConversationMessageId) && Objects.equals(this.outReadBy, conversation.outReadBy);
    }
    
    @Override
    public String toString() {
        final Gson gson = new Gson();
        return gson.toJson(this);
    }
    
    public String toPrettyString() {
        final StringBuilder sb = new StringBuilder("Conversation{");
        sb.append("inRead=").append(this.inRead);
        sb.append(", canWrite=").append(this.canWrite);
        sb.append(", chatSettings=").append(this.chatSettings);
        sb.append(", unanswered=").append(this.unanswered);
        sb.append(", isMarkedUnread=").append(this.isMarkedUnread);
        sb.append(", version=").append(this.version);
        sb.append(", sortId=").append(this.sortId);
        sb.append(", important=").append(this.important);
        sb.append(", lastMessageId=").append(this.lastMessageId);
        sb.append(", specialServiceType='").append(this.specialServiceType).append("'");
        sb.append(", unreadCount=").append(this.unreadCount);
        sb.append(", pushSettings=").append(this.pushSettings);
        sb.append(", peer=").append(this.peer);
        sb.append(", currentKeyboard=").append(this.currentKeyboard);
        sb.append(", mentions=").append(this.mentions);
        sb.append(", messageRequestData=").append(this.messageRequestData);
        sb.append(", outRead=").append(this.outRead);
        sb.append(", lastConversationMessageId=").append(this.lastConversationMessageId);
        sb.append(", outReadBy=").append(this.outReadBy);
        sb.append('}');
        return sb.toString();
    }
}
