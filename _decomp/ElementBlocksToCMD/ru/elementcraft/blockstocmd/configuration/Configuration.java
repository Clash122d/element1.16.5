// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.blockstocmd.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import java.util.List;
import kotlin.collections.SetsKt;
import net.kyori.adventure.text.format.TextDecoration;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.commons.paper.location.BlockLocation;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0018\u0002
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J	\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017""" }, d2 = { "Lru/elementcraft/blockstocmd/configuration/Configuration;", "", "messages", "Lru/elementcraft/blockstocmd/configuration/MessagesConfiguration;", "blocks", "", "Lru/elementcraft/blockstocmd/configuration/ClickableBlockConfiguration;", "<init>", "(Lru/elementcraft/blockstocmd/configuration/MessagesConfiguration;Ljava/util/Set;)V", "getMessages", "()Lru/elementcraft/blockstocmd/configuration/MessagesConfiguration;", "getBlocks", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-blocks-to-cmd" })
public final class Configuration
{
    @NotNull
    private final MessagesConfiguration messages;
    @NotNull
    private final Set<ClickableBlockConfiguration> blocks;
    
    public Configuration(@NotNull final MessagesConfiguration messages, @NotNull final Set<ClickableBlockConfiguration> blocks) {
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)blocks, "blocks");
        this.messages = messages;
        this.blocks = blocks;
    }
    
    @NotNull
    public final MessagesConfiguration getMessages() {
        return this.messages;
    }
    
    @NotNull
    public final Set<ClickableBlockConfiguration> getBlocks() {
        return this.blocks;
    }
    
    @NotNull
    public final MessagesConfiguration component1() {
        return this.messages;
    }
    
    @NotNull
    public final Set<ClickableBlockConfiguration> component2() {
        return this.blocks;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final MessagesConfiguration messages, @NotNull final Set<ClickableBlockConfiguration> blocks) {
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        Intrinsics.checkNotNullParameter((Object)blocks, "blocks");
        return new Configuration(messages, blocks);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(messages=" + this.messages + ", blocks=" + this.blocks;
    }
    
    @Override
    public int hashCode() {
        int result = this.messages.hashCode();
        result = result * 31 + this.blocks.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        final Configuration configuration = (Configuration)other;
        return Intrinsics.areEqual((Object)this.messages, (Object)configuration.messages) && Intrinsics.areEqual((Object)this.blocks, (Object)configuration.blocks);
    }
    
    public Configuration() {
        this(null, null, 3, null);
    }
}
