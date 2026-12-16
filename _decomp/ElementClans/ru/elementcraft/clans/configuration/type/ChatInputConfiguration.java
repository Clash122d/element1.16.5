// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.configuration.type;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.type.TitleConfiguration;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000.
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u000e
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J	\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/clans/configuration/type/ChatInputConfiguration;", "", "chatMessage", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "cancelChatMessage", "actionBar", "title", "Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;)V", "getChatMessage", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getCancelChatMessage", "getActionBar", "getTitle", "()Lru/elementcraft/commons/paper/configuration/configurate/type/TitleConfiguration;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-clans" })
public final class ChatInputConfiguration
{
    @NotNull
    private final ComponentWrapper chatMessage;
    @NotNull
    private final ComponentWrapper cancelChatMessage;
    @NotNull
    private final ComponentWrapper actionBar;
    @NotNull
    private final TitleConfiguration title;
    
    public ChatInputConfiguration(@NotNull final ComponentWrapper chatMessage, @NotNull final ComponentWrapper cancelChatMessage, @NotNull final ComponentWrapper actionBar, @NotNull final TitleConfiguration title) {
        Intrinsics.checkNotNullParameter((Object)chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter((Object)cancelChatMessage, "cancelChatMessage");
        Intrinsics.checkNotNullParameter((Object)actionBar, "actionBar");
        Intrinsics.checkNotNullParameter((Object)title, "title");
        this.chatMessage = chatMessage;
        this.cancelChatMessage = cancelChatMessage;
        this.actionBar = actionBar;
        this.title = title;
    }
    
    @NotNull
    public final ComponentWrapper getChatMessage() {
        return this.chatMessage;
    }
    
    @NotNull
    public final ComponentWrapper getCancelChatMessage() {
        return this.cancelChatMessage;
    }
    
    @NotNull
    public final ComponentWrapper getActionBar() {
        return this.actionBar;
    }
    
    @NotNull
    public final TitleConfiguration getTitle() {
        return this.title;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.chatMessage;
    }
    
    @NotNull
    public final ComponentWrapper component2() {
        return this.cancelChatMessage;
    }
    
    @NotNull
    public final ComponentWrapper component3() {
        return this.actionBar;
    }
    
    @NotNull
    public final TitleConfiguration component4() {
        return this.title;
    }
    
    @NotNull
    public final ChatInputConfiguration copy(@NotNull final ComponentWrapper chatMessage, @NotNull final ComponentWrapper cancelChatMessage, @NotNull final ComponentWrapper actionBar, @NotNull final TitleConfiguration title) {
        Intrinsics.checkNotNullParameter((Object)chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter((Object)cancelChatMessage, "cancelChatMessage");
        Intrinsics.checkNotNullParameter((Object)actionBar, "actionBar");
        Intrinsics.checkNotNullParameter((Object)title, "title");
        return new ChatInputConfiguration(chatMessage, cancelChatMessage, actionBar, title);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ChatInputConfiguration(chatMessage=" + this.chatMessage + ", cancelChatMessage=" + this.cancelChatMessage + ", actionBar=" + this.actionBar + ", title=" + this.title;
    }
    
    @Override
    public int hashCode() {
        int result = this.chatMessage.hashCode();
        result = result * 31 + this.cancelChatMessage.hashCode();
        result = result * 31 + this.actionBar.hashCode();
        result = result * 31 + this.title.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatInputConfiguration)) {
            return false;
        }
        final ChatInputConfiguration chatInputConfiguration = (ChatInputConfiguration)other;
        return Intrinsics.areEqual((Object)this.chatMessage, (Object)chatInputConfiguration.chatMessage) && Intrinsics.areEqual((Object)this.cancelChatMessage, (Object)chatInputConfiguration.cancelChatMessage) && Intrinsics.areEqual((Object)this.actionBar, (Object)chatInputConfiguration.actionBar) && Intrinsics.areEqual((Object)this.title, (Object)chatInputConfiguration.title);
    }
}
