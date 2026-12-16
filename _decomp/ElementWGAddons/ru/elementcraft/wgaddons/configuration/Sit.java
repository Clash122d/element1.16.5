// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import kotlin.collections.SetsKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010"
                                                   \u0002\u0010\u000e
                                                   \u0002\b
                                                   
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ	\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J	\u0010\u0015\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b	\u0010
                                                   R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016""" }, d2 = { "Lru/elementcraft/wgaddons/configuration/Sit;", "", "cmdBlockMess", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "blockCommands", "", "", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/Set;)V", "getCmdBlockMess", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getBlockCommands", "()Ljava/util/Set;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "element-wg-addons" })
public final class Sit
{
    @NotNull
    private final ComponentWrapper cmdBlockMess;
    @NotNull
    private final Set<String> blockCommands;
    
    public Sit(@NotNull final ComponentWrapper cmdBlockMess, @NotNull final Set<String> blockCommands) {
        Intrinsics.checkNotNullParameter((Object)cmdBlockMess, "cmdBlockMess");
        Intrinsics.checkNotNullParameter((Object)blockCommands, "blockCommands");
        this.cmdBlockMess = cmdBlockMess;
        this.blockCommands = blockCommands;
    }
    
    @NotNull
    public final ComponentWrapper getCmdBlockMess() {
        return this.cmdBlockMess;
    }
    
    @NotNull
    public final Set<String> getBlockCommands() {
        return this.blockCommands;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.cmdBlockMess;
    }
    
    @NotNull
    public final Set<String> component2() {
        return this.blockCommands;
    }
    
    @NotNull
    public final Sit copy(@NotNull final ComponentWrapper cmdBlockMess, @NotNull final Set<String> blockCommands) {
        Intrinsics.checkNotNullParameter((Object)cmdBlockMess, "cmdBlockMess");
        Intrinsics.checkNotNullParameter((Object)blockCommands, "blockCommands");
        return new Sit(cmdBlockMess, blockCommands);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Sit(cmdBlockMess=" + this.cmdBlockMess + ", blockCommands=" + this.blockCommands;
    }
    
    @Override
    public int hashCode() {
        int result = this.cmdBlockMess.hashCode();
        result = result * 31 + this.blockCommands.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Sit)) {
            return false;
        }
        final Sit sit = (Sit)other;
        return Intrinsics.areEqual((Object)this.cmdBlockMess, (Object)sit.cmdBlockMess) && Intrinsics.areEqual((Object)this.blockCommands, (Object)sit.blockCommands);
    }
    
    public Sit() {
        this(null, null, 3, null);
    }
}
