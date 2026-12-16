// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.List;
import org.jetbrains.annotations.Nullable;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.telegrambot.model.chatboost.ChatBoost;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\t\u001a\u00020\u0003H\u00c2\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/response/UserChatBoostsResponse;", "Lru/elementcraft/commons/__libraries__/telegrambot/response/BaseResponse;", "result", "Lru/elementcraft/commons/__libraries__/telegrambot/response/UserChatBoostsResponse$ChatBoosts;", "(Lcom/pengrad/telegrambot/response/UserChatBoostsResponse$ChatBoosts;)V", "boosts", "", "Lru/elementcraft/commons/__libraries__/telegrambot/model/chatboost/ChatBoost;", "()[Lcom/pengrad/telegrambot/model/chatboost/ChatBoost;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ChatBoosts", "library" })
@SourceDebugExtension({ "SMAP\nUserChatBoostsResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserChatBoostsResponse.kt\ncom/pengrad/telegrambot/response/UserChatBoostsResponse\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,11:1\n37#2,2:12\n*S KotlinDebug\n*F\n+ 1 UserChatBoostsResponse.kt\ncom/pengrad/telegrambot/response/UserChatBoostsResponse\n*L\n9#1:12,2\n*E\n" })
public final class UserChatBoostsResponse extends BaseResponse
{
    @NotNull
    private final ChatBoosts result;
    
    public UserChatBoostsResponse(@NotNull final ChatBoosts result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }
    
    @NotNull
    public final ChatBoost[] boosts() {
        final Collection $this$toTypedArray$iv = this.result.getBoosts();
        final int $i$f$toTypedArray = 0;
        final Collection thisCollection$iv = $this$toTypedArray$iv;
        return thisCollection$iv.toArray(new ChatBoost[0]);
    }
    
    private final ChatBoosts component1() {
        return this.result;
    }
    
    @NotNull
    public final UserChatBoostsResponse copy(@NotNull final ChatBoosts result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new UserChatBoostsResponse(result);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "UserChatBoostsResponse(result=" + this.result + ')';
    }
    
    @Override
    public int hashCode() {
        return this.result.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof UserChatBoostsResponse && Intrinsics.areEqual(this.result, ((UserChatBoostsResponse)other).result));
    }
    
    public UserChatBoostsResponse() {
        this(null, 1, null);
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011" }, d2 = { "Lru/elementcraft/commons/__libraries__/telegrambot/response/UserChatBoostsResponse$ChatBoosts;", "", "boosts", "", "Lru/elementcraft/commons/__libraries__/telegrambot/model/chatboost/ChatBoost;", "(Ljava/util/List;)V", "getBoosts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "library" })
    public static final class ChatBoosts
    {
        @NotNull
        private final List<ChatBoost> boosts;
        
        public ChatBoosts(@NotNull final List<? extends ChatBoost> boosts) {
            Intrinsics.checkNotNullParameter(boosts, "boosts");
            this.boosts = (List<ChatBoost>)boosts;
        }
        
        @NotNull
        public final List<ChatBoost> getBoosts() {
            return this.boosts;
        }
        
        @NotNull
        public final List<ChatBoost> component1() {
            return this.boosts;
        }
        
        @NotNull
        public final ChatBoosts copy(@NotNull final List<? extends ChatBoost> boosts) {
            Intrinsics.checkNotNullParameter(boosts, "boosts");
            return new ChatBoosts(boosts);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "ChatBoosts(boosts=" + this.boosts + ')';
        }
        
        @Override
        public int hashCode() {
            return this.boosts.hashCode();
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return this == other || (other instanceof ChatBoosts && Intrinsics.areEqual(this.boosts, ((ChatBoosts)other).boosts));
        }
    }
}
