// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.blockstocmd.configuration;

import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.TextComponent;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.ComponentLike;
import net.kyori.adventure.text.Component;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J	\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010	\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010
                                                   \u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\r\u001a\u00020\u000eH\u00d6\u0001J	\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/blockstocmd/configuration/MessagesConfiguration;", "", "alreadyClicked", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;)V", "getAlreadyClicked", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-blocks-to-cmd" })
public final class MessagesConfiguration
{
    @NotNull
    private final ComponentWrapper alreadyClicked;
    
    public MessagesConfiguration(@NotNull final ComponentWrapper alreadyClicked) {
        Intrinsics.checkNotNullParameter((Object)alreadyClicked, "alreadyClicked");
        this.alreadyClicked = alreadyClicked;
    }
    
    @NotNull
    public final ComponentWrapper getAlreadyClicked() {
        return this.alreadyClicked;
    }
    
    @NotNull
    public final ComponentWrapper component1() {
        return this.alreadyClicked;
    }
    
    @NotNull
    public final MessagesConfiguration copy(@NotNull final ComponentWrapper alreadyClicked) {
        Intrinsics.checkNotNullParameter((Object)alreadyClicked, "alreadyClicked");
        return new MessagesConfiguration(alreadyClicked);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MessagesConfiguration(alreadyClicked=" + this.alreadyClicked;
    }
    
    @Override
    public int hashCode() {
        return this.alreadyClicked.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof MessagesConfiguration && Intrinsics.areEqual((Object)this.alreadyClicked, (Object)((MessagesConfiguration)other).alreadyClicked));
    }
    
    public MessagesConfiguration() {
        this(null, 1, null);
    }
}
