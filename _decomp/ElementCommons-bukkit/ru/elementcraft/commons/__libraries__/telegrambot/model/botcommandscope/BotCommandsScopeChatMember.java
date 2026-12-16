// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.botcommandscope;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/model/botcommandscope/BotCommandsScopeChatMember;", "Lru/elementcraft/commons/__libraries__/telegrambot/model/botcommandscope/BotCommandScope;", "chatId", "", "userId", "", "(Ljava/lang/Object;J)V", "getChatId", "()Ljava/lang/Object;", "getUserId", "()J", "library" })
public final class BotCommandsScopeChatMember extends BotCommandScope
{
    @NotNull
    private final Object chatId;
    private final long userId;
    
    public BotCommandsScopeChatMember(@NotNull final Object chatId, final long userId) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        super("chat_member");
        this.chatId = chatId;
        this.userId = userId;
    }
    
    @NotNull
    public final Object getChatId() {
        return this.chatId;
    }
    
    public final long getUserId() {
        return this.userId;
    }
}
