// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class EditForumTopic extends BaseRequest<EditForumTopic, BaseResponse>
{
    @Deprecated
    public EditForumTopic(final Integer chatId, final Integer messageThreadId) {
        this(chatId.toString(), messageThreadId);
    }
    
    public EditForumTopic(final Long chatId, final Integer messageThreadId) {
        this(chatId.toString(), messageThreadId);
    }
    
    public EditForumTopic(final String chatId, final Integer messageThreadId) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
        this.add("message_thread_id", messageThreadId);
    }
    
    @Deprecated
    public EditForumTopic(final Integer chatId, final Integer messageThreadId, final String name, final String iconCustomEmojiId) {
        this(chatId.toString(), messageThreadId, name, iconCustomEmojiId);
    }
    
    public EditForumTopic(final Long chatId, final Integer messageThreadId, final String name, final String iconCustomEmojiId) {
        this(chatId.toString(), messageThreadId, name, iconCustomEmojiId);
    }
    
    public EditForumTopic(final String chatId, final Integer messageThreadId, final String name, final String iconCustomEmojiId) {
        super(BaseResponse.class);
        this.add("chat_id", chatId);
        this.add("message_thread_id", messageThreadId);
        this.add("name", name);
        this.add("icon_custom_emoji_id", iconCustomEmojiId);
    }
    
    public EditForumTopic name(final String name) {
        this.add("name", name);
        return this;
    }
    
    public EditForumTopic iconCustomEmojiId(final String icon_custom_emoji_id) {
        this.add("icon_custom_emoji_id", icon_custom_emoji_id);
        return this;
    }
}
