// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.CreateForumTopicResponse;

public class CreateForumTopic extends BaseRequest<CreateForumTopic, CreateForumTopicResponse>
{
    @Deprecated
    public CreateForumTopic(final Integer chatId, final String name) {
        this(chatId.toString(), name);
    }
    
    public CreateForumTopic(final Long chatId, final String name) {
        this(chatId.toString(), name);
    }
    
    public CreateForumTopic(final String chatId, final String name) {
        super(CreateForumTopicResponse.class);
        this.add("chat_id", chatId);
        this.add("name", name);
    }
    
    public CreateForumTopic iconColor(final Integer iconColor) {
        this.add("icon_color", iconColor);
        return this;
    }
    
    public CreateForumTopic iconCustomEmojiId(final String iconCustomEmojiId) {
        this.add("icon_custom_emoji_id", iconCustomEmojiId);
        return this;
    }
}
