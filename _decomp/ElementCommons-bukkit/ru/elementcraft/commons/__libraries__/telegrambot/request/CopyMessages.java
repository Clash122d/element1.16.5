// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.telegrambot.response.MessageIdsResponse;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0015\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\n¨\u0006\u0010" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/request/CopyMessages;", "Lru/elementcraft/commons/__libraries__/telegrambot/request/BaseRequest;", "Lru/elementcraft/commons/__libraries__/telegrambot/response/MessageIdsResponse;", "chatId", "", "fromChatId", "messageIds", "", "(Ljava/lang/Object;Ljava/lang/Object;[I)V", "disableNotification", "", "messageThreadId", "", "(Ljava/lang/Integer;)Lcom/pengrad/telegrambot/request/CopyMessages;", "protectContent", "removeCaption", "library" })
public final class CopyMessages extends BaseRequest<CopyMessages, MessageIdsResponse>
{
    public CopyMessages(@NotNull final Object chatId, @NotNull final Object fromChatId, @NotNull final int[] messageIds) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        Intrinsics.checkNotNullParameter(fromChatId, "fromChatId");
        Intrinsics.checkNotNullParameter(messageIds, "messageIds");
        super(MessageIdsResponse.class);
        ((BaseRequest<CopyMessages, R>)((BaseRequest<CopyMessages, R>)this).add("chat_id", chatId)).add("from_chat_id", fromChatId).add("message_ids", messageIds);
    }
    
    @NotNull
    public final CopyMessages messageThreadId(@Nullable final Integer messageThreadId) {
        final CopyMessages add = ((BaseRequest<CopyMessages, R>)this).add("message_thread_id", messageThreadId);
        Intrinsics.checkNotNullExpressionValue(add, "add(...)");
        return add;
    }
    
    @NotNull
    public final CopyMessages removeCaption(final boolean removeCaption) {
        final CopyMessages add = ((BaseRequest<CopyMessages, R>)this).add("remove_caption", removeCaption);
        Intrinsics.checkNotNullExpressionValue(add, "add(...)");
        return add;
    }
    
    @NotNull
    public final CopyMessages disableNotification(final boolean disableNotification) {
        final CopyMessages add = ((BaseRequest<CopyMessages, R>)this).add("disable_notification", disableNotification);
        Intrinsics.checkNotNullExpressionValue(add, "add(...)");
        return add;
    }
    
    @NotNull
    public final CopyMessages protectContent(final boolean protectContent) {
        final CopyMessages add = ((BaseRequest<CopyMessages, R>)this).add("protect_content", protectContent);
        Intrinsics.checkNotNullExpressionValue(add, "add(...)");
        return add;
    }
}
