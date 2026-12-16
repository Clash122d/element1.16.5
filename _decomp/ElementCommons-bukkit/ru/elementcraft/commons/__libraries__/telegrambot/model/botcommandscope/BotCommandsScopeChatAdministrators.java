// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.botcommandscope;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/model/botcommandscope/BotCommandsScopeChatAdministrators;", "Lru/elementcraft/commons/__libraries__/telegrambot/model/botcommandscope/BotCommandScope;", "chatId", "", "(Ljava/lang/Object;)V", "getChatId", "()Ljava/lang/Object;", "library" })
public final class BotCommandsScopeChatAdministrators extends BotCommandScope
{
    @NotNull
    private final Object chatId;
    
    public BotCommandsScopeChatAdministrators(@NotNull final Object chatId) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        super("chat_administrators");
        this.chatId = chatId;
    }
    
    @NotNull
    public final Object getChatId() {
        return this.chatId;
    }
}
