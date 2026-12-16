// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.blockstocmd.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.location.BlockLocation;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0011
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010	\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0007¢\u0006\u0004\b\u000b\u0010\fJ	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0007H\u00c6\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010	\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0007H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J	\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010	\u001a\b\u0012\u0004\u0012\u00020
                                                   0\u0007¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f""" }, d2 = { "Lru/elementcraft/blockstocmd/configuration/ClickableBlockConfiguration;", "", "location", "Lru/elementcraft/commons/paper/location/BlockLocation;", "clickableJustOnce", "", "commands", "", "Lru/elementcraft/blockstocmd/configuration/CommandConfiguration;", "messages", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "<init>", "(Lru/elementcraft/commons/paper/location/BlockLocation;ZLjava/util/List;Ljava/util/List;)V", "getLocation", "()Lru/elementcraft/commons/paper/location/BlockLocation;", "getClickableJustOnce", "()Z", "getCommands", "()Ljava/util/List;", "getMessages", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "element-blocks-to-cmd" })
public final class ClickableBlockConfiguration
{
    @NotNull
    private final BlockLocation location;
    private final boolean clickableJustOnce;
    @NotNull
    private final List<CommandConfiguration> commands;
    @NotNull
    private final List<ComponentWrapper> messages;
    
    public ClickableBlockConfiguration(@NotNull final BlockLocation location, final boolean clickableJustOnce, @NotNull final List<CommandConfiguration> commands, @NotNull final List<ComponentWrapper> messages) {
        Intrinsics.checkNotNullParameter((Object)location, "location");
        Intrinsics.checkNotNullParameter((Object)commands, "commands");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        this.location = location;
        this.clickableJustOnce = clickableJustOnce;
        this.commands = commands;
        this.messages = messages;
    }
    
    @NotNull
    public final BlockLocation getLocation() {
        return this.location;
    }
    
    public final boolean getClickableJustOnce() {
        return this.clickableJustOnce;
    }
    
    @NotNull
    public final List<CommandConfiguration> getCommands() {
        return this.commands;
    }
    
    @NotNull
    public final List<ComponentWrapper> getMessages() {
        return this.messages;
    }
    
    @NotNull
    public final BlockLocation component1() {
        return this.location;
    }
    
    public final boolean component2() {
        return this.clickableJustOnce;
    }
    
    @NotNull
    public final List<CommandConfiguration> component3() {
        return this.commands;
    }
    
    @NotNull
    public final List<ComponentWrapper> component4() {
        return this.messages;
    }
    
    @NotNull
    public final ClickableBlockConfiguration copy(@NotNull final BlockLocation location, final boolean clickableJustOnce, @NotNull final List<CommandConfiguration> commands, @NotNull final List<ComponentWrapper> messages) {
        Intrinsics.checkNotNullParameter((Object)location, "location");
        Intrinsics.checkNotNullParameter((Object)commands, "commands");
        Intrinsics.checkNotNullParameter((Object)messages, "messages");
        return new ClickableBlockConfiguration(location, clickableJustOnce, commands, messages);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "ClickableBlockConfiguration(location=" + this.location + ", clickableJustOnce=" + this.clickableJustOnce + ", commands=" + this.commands + ", messages=" + this.messages;
    }
    
    @Override
    public int hashCode() {
        int result = this.location.hashCode();
        result = result * 31 + Boolean.hashCode(this.clickableJustOnce);
        result = result * 31 + this.commands.hashCode();
        result = result * 31 + this.messages.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClickableBlockConfiguration)) {
            return false;
        }
        final ClickableBlockConfiguration clickableBlockConfiguration = (ClickableBlockConfiguration)other;
        return Intrinsics.areEqual((Object)this.location, (Object)clickableBlockConfiguration.location) && this.clickableJustOnce == clickableBlockConfiguration.clickableJustOnce && Intrinsics.areEqual((Object)this.commands, (Object)clickableBlockConfiguration.commands) && Intrinsics.areEqual((Object)this.messages, (Object)clickableBlockConfiguration.messages);
    }
}
