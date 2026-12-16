// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.paidmedia.PaidMediaPurchased;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.ChatBoostRemoved;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.ChatBoostUpdated;
import ru.elementcraft.commons.__libraries__.telegrambot.model.business.BusinessMessageDeleted;
import ru.elementcraft.commons.__libraries__.telegrambot.model.business.BusinessConnection;
import java.io.Serializable;

public class Update implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer update_id;
    private Message message;
    private Message edited_message;
    private Message channel_post;
    private Message edited_channel_post;
    private BusinessConnection business_connection;
    private Message business_message;
    private Message edited_business_message;
    private BusinessMessageDeleted deleted_business_messages;
    private InlineQuery inline_query;
    private ChosenInlineResult chosen_inline_result;
    private CallbackQuery callback_query;
    private ShippingQuery shipping_query;
    private PreCheckoutQuery pre_checkout_query;
    private Poll poll;
    private PollAnswer poll_answer;
    private ChatMemberUpdated my_chat_member;
    private ChatMemberUpdated chat_member;
    private ChatJoinRequest chat_join_request;
    private MessageReactionUpdated message_reaction;
    private MessageReactionCountUpdated message_reaction_count;
    private ChatBoostUpdated chat_boost;
    private ChatBoostRemoved removed_chat_boost;
    private PaidMediaPurchased purchased_paid_media;
    
    public Integer updateId() {
        return this.update_id;
    }
    
    public Message message() {
        return this.message;
    }
    
    public Message editedMessage() {
        return this.edited_message;
    }
    
    public Message channelPost() {
        return this.channel_post;
    }
    
    public Message editedChannelPost() {
        return this.edited_channel_post;
    }
    
    public BusinessConnection businessConnection() {
        return this.business_connection;
    }
    
    public Message businessMessage() {
        return this.business_message;
    }
    
    public Message editedBusinessMessage() {
        return this.edited_business_message;
    }
    
    public BusinessMessageDeleted deletedBusinessMessages() {
        return this.deleted_business_messages;
    }
    
    public InlineQuery inlineQuery() {
        return this.inline_query;
    }
    
    public ChosenInlineResult chosenInlineResult() {
        return this.chosen_inline_result;
    }
    
    public CallbackQuery callbackQuery() {
        return this.callback_query;
    }
    
    public ShippingQuery shippingQuery() {
        return this.shipping_query;
    }
    
    public PreCheckoutQuery preCheckoutQuery() {
        return this.pre_checkout_query;
    }
    
    public Poll poll() {
        return this.poll;
    }
    
    public PollAnswer pollAnswer() {
        return this.poll_answer;
    }
    
    public ChatMemberUpdated myChatMember() {
        return this.my_chat_member;
    }
    
    public ChatMemberUpdated chatMember() {
        return this.chat_member;
    }
    
    public ChatJoinRequest chatJoinRequest() {
        return this.chat_join_request;
    }
    
    public MessageReactionUpdated messageReaction() {
        return this.message_reaction;
    }
    
    public MessageReactionCountUpdated messageReactionCount() {
        return this.message_reaction_count;
    }
    
    public ChatBoostUpdated chatBoost() {
        return this.chat_boost;
    }
    
    public ChatBoostRemoved removedChatBoost() {
        return this.removed_chat_boost;
    }
    
    public PaidMediaPurchased purchasedPaidMedia() {
        return this.purchased_paid_media;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Update update = (Update)o;
        return Objects.equals(this.update_id, update.update_id) && Objects.equals(this.message, update.message) && Objects.equals(this.edited_message, update.edited_message) && Objects.equals(this.channel_post, update.channel_post) && Objects.equals(this.edited_channel_post, update.edited_channel_post) && Objects.equals(this.business_connection, update.business_connection) && Objects.equals(this.business_message, update.business_message) && Objects.equals(this.edited_business_message, update.edited_business_message) && Objects.equals(this.deleted_business_messages, update.deleted_business_messages) && Objects.equals(this.inline_query, update.inline_query) && Objects.equals(this.chosen_inline_result, update.chosen_inline_result) && Objects.equals(this.callback_query, update.callback_query) && Objects.equals(this.shipping_query, update.shipping_query) && Objects.equals(this.pre_checkout_query, update.pre_checkout_query) && Objects.equals(this.poll, update.poll) && Objects.equals(this.poll_answer, update.poll_answer) && Objects.equals(this.my_chat_member, update.my_chat_member) && Objects.equals(this.chat_member, update.chat_member) && Objects.equals(this.chat_join_request, update.chat_join_request) && Objects.equals(this.message_reaction, update.message_reaction) && Objects.equals(this.message_reaction_count, update.message_reaction_count) && Objects.equals(this.chat_boost, update.chat_boost) && Objects.equals(this.removed_chat_boost, update.removed_chat_boost) && Objects.equals(this.purchased_paid_media, update.purchased_paid_media);
    }
    
    @Override
    public int hashCode() {
        return (this.update_id != null) ? this.update_id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Update{update_id=" + this.update_id + ", message=" + this.message + ", edited_message=" + this.edited_message + ", channel_post=" + this.channel_post + ", edited_channel_post=" + this.edited_channel_post + ", business_connection=" + this.business_connection + ", business_message=" + this.business_message + ", edited_business_message=" + this.edited_business_message + ", deleted_business_messages=" + this.deleted_business_messages + ", inline_query=" + this.inline_query + ", chosen_inline_result=" + this.chosen_inline_result + ", callback_query=" + this.callback_query + ", shipping_query=" + this.shipping_query + ", pre_checkout_query=" + this.pre_checkout_query + ", poll=" + this.poll + ", poll_answer=" + this.poll_answer + ", my_chat_member=" + this.my_chat_member + ", chat_member=" + this.chat_member + ", chat_join_request=" + this.chat_join_request + ", message_reaction=" + this.message_reaction + ", message_reaction_count=" + this.message_reaction_count + ", chat_boost=" + this.chat_boost + ", removed_chat_boost=" + this.removed_chat_boost + ", purchased_paid_media=" + this.purchased_paid_media + '}';
    }
}
