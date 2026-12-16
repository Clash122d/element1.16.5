// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.antinetherroof.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0002\u0010\u000e
                                                   \u0002\b\u0007
                                                   \u0002\u0010\u000b
                                                   \u0002\b\u0002
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010	\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010
                                                   \u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J	\u0010\u0010\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/antinetherroof/configuration/Configuration;", "", "commandsOnEntry", "", "", "<init>", "(Ljava/util/List;)V", "getCommandsOnEntry", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "element-anti-nether-roof" })
public final class Configuration
{
    @NotNull
    private final List<String> commandsOnEntry;
    
    public Configuration(@NotNull final List<String> commandsOnEntry) {
        Intrinsics.checkNotNullParameter((Object)commandsOnEntry, "commandsOnEntry");
        this.commandsOnEntry = commandsOnEntry;
    }
    
    @NotNull
    public final List<String> getCommandsOnEntry() {
        return this.commandsOnEntry;
    }
    
    @NotNull
    public final List<String> component1() {
        return this.commandsOnEntry;
    }
    
    @NotNull
    public final Configuration copy(@NotNull final List<String> commandsOnEntry) {
        Intrinsics.checkNotNullParameter((Object)commandsOnEntry, "commandsOnEntry");
        return new Configuration(commandsOnEntry);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(commandsOnEntry=" + this.commandsOnEntry;
    }
    
    @Override
    public int hashCode() {
        return this.commandsOnEntry.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof Configuration && Intrinsics.areEqual((Object)this.commandsOnEntry, (Object)((Configuration)other).commandsOnEntry));
    }
    
    public Configuration() {
        this(null, 1, null);
    }
}
