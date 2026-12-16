// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.enderchest.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000"
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0019
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010	\u001a\u00020\u0003¢\u0006\u0004\b
                                                   \u0010\u000bJ	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003JO\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010	\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001f\u001a\u00020 H\u00d6\u0001J	\u0010!\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010	\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010¨\u0006"""" }, d2 = { "Lru/elementcraft/enderchest/configuration/Messages;", "", "enderChestTitle", "", "successfulReload", "boughtMessage", "notEnoughMessage", "successfulGive", "offlineOpen", "youCanOpenOnlyOrdered", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEnderChestTitle", "()Ljava/lang/String;", "getSuccessfulReload", "getBoughtMessage", "getNotEnoughMessage", "getSuccessfulGive", "getOfflineOpen", "getYouCanOpenOnlyOrdered", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "element-ender-chest" })
public final class Messages
{
    @NotNull
    private final String enderChestTitle;
    @NotNull
    private final String successfulReload;
    @NotNull
    private final String boughtMessage;
    @NotNull
    private final String notEnoughMessage;
    @NotNull
    private final String successfulGive;
    @NotNull
    private final String offlineOpen;
    @NotNull
    private final String youCanOpenOnlyOrdered;
    
    public Messages(@NotNull final String enderChestTitle, @NotNull final String successfulReload, @NotNull final String boughtMessage, @NotNull final String notEnoughMessage, @NotNull final String successfulGive, @NotNull final String offlineOpen, @NotNull final String youCanOpenOnlyOrdered) {
        Intrinsics.checkNotNullParameter((Object)enderChestTitle, "enderChestTitle");
        Intrinsics.checkNotNullParameter((Object)successfulReload, "successfulReload");
        Intrinsics.checkNotNullParameter((Object)boughtMessage, "boughtMessage");
        Intrinsics.checkNotNullParameter((Object)notEnoughMessage, "notEnoughMessage");
        Intrinsics.checkNotNullParameter((Object)successfulGive, "successfulGive");
        Intrinsics.checkNotNullParameter((Object)offlineOpen, "offlineOpen");
        Intrinsics.checkNotNullParameter((Object)youCanOpenOnlyOrdered, "youCanOpenOnlyOrdered");
        this.enderChestTitle = enderChestTitle;
        this.successfulReload = successfulReload;
        this.boughtMessage = boughtMessage;
        this.notEnoughMessage = notEnoughMessage;
        this.successfulGive = successfulGive;
        this.offlineOpen = offlineOpen;
        this.youCanOpenOnlyOrdered = youCanOpenOnlyOrdered;
    }
    
    @NotNull
    public final String getEnderChestTitle() {
        return this.enderChestTitle;
    }
    
    @NotNull
    public final String getSuccessfulReload() {
        return this.successfulReload;
    }
    
    @NotNull
    public final String getBoughtMessage() {
        return this.boughtMessage;
    }
    
    @NotNull
    public final String getNotEnoughMessage() {
        return this.notEnoughMessage;
    }
    
    @NotNull
    public final String getSuccessfulGive() {
        return this.successfulGive;
    }
    
    @NotNull
    public final String getOfflineOpen() {
        return this.offlineOpen;
    }
    
    @NotNull
    public final String getYouCanOpenOnlyOrdered() {
        return this.youCanOpenOnlyOrdered;
    }
    
    @NotNull
    public final String component1() {
        return this.enderChestTitle;
    }
    
    @NotNull
    public final String component2() {
        return this.successfulReload;
    }
    
    @NotNull
    public final String component3() {
        return this.boughtMessage;
    }
    
    @NotNull
    public final String component4() {
        return this.notEnoughMessage;
    }
    
    @NotNull
    public final String component5() {
        return this.successfulGive;
    }
    
    @NotNull
    public final String component6() {
        return this.offlineOpen;
    }
    
    @NotNull
    public final String component7() {
        return this.youCanOpenOnlyOrdered;
    }
    
    @NotNull
    public final Messages copy(@NotNull final String enderChestTitle, @NotNull final String successfulReload, @NotNull final String boughtMessage, @NotNull final String notEnoughMessage, @NotNull final String successfulGive, @NotNull final String offlineOpen, @NotNull final String youCanOpenOnlyOrdered) {
        Intrinsics.checkNotNullParameter((Object)enderChestTitle, "enderChestTitle");
        Intrinsics.checkNotNullParameter((Object)successfulReload, "successfulReload");
        Intrinsics.checkNotNullParameter((Object)boughtMessage, "boughtMessage");
        Intrinsics.checkNotNullParameter((Object)notEnoughMessage, "notEnoughMessage");
        Intrinsics.checkNotNullParameter((Object)successfulGive, "successfulGive");
        Intrinsics.checkNotNullParameter((Object)offlineOpen, "offlineOpen");
        Intrinsics.checkNotNullParameter((Object)youCanOpenOnlyOrdered, "youCanOpenOnlyOrdered");
        return new Messages(enderChestTitle, successfulReload, boughtMessage, notEnoughMessage, successfulGive, offlineOpen, youCanOpenOnlyOrdered);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Messages(enderChestTitle=" + this.enderChestTitle + ", successfulReload=" + this.successfulReload + ", boughtMessage=" + this.boughtMessage + ", notEnoughMessage=" + this.notEnoughMessage + ", successfulGive=" + this.successfulGive + ", offlineOpen=" + this.offlineOpen + ", youCanOpenOnlyOrdered=" + this.youCanOpenOnlyOrdered;
    }
    
    @Override
    public int hashCode() {
        int result = this.enderChestTitle.hashCode();
        result = result * 31 + this.successfulReload.hashCode();
        result = result * 31 + this.boughtMessage.hashCode();
        result = result * 31 + this.notEnoughMessage.hashCode();
        result = result * 31 + this.successfulGive.hashCode();
        result = result * 31 + this.offlineOpen.hashCode();
        result = result * 31 + this.youCanOpenOnlyOrdered.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Messages)) {
            return false;
        }
        final Messages messages = (Messages)other;
        return Intrinsics.areEqual((Object)this.enderChestTitle, (Object)messages.enderChestTitle) && Intrinsics.areEqual((Object)this.successfulReload, (Object)messages.successfulReload) && Intrinsics.areEqual((Object)this.boughtMessage, (Object)messages.boughtMessage) && Intrinsics.areEqual((Object)this.notEnoughMessage, (Object)messages.notEnoughMessage) && Intrinsics.areEqual((Object)this.successfulGive, (Object)messages.successfulGive) && Intrinsics.areEqual((Object)this.offlineOpen, (Object)messages.offlineOpen) && Intrinsics.areEqual((Object)this.youCanOpenOnlyOrdered, (Object)messages.youCanOpenOnlyOrdered);
    }
    
    public Messages() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
