// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.blockstocmd.configuration;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0002\b\f
                                                   \u0002\u0010\b
                                                   \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J	\u0010\f\u001a\u00020\u0003H\u00c6\u0003J	\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J	\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\b\u0010	R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b
                                                   \u0010\u000b¨\u0006\u0014""" }, d2 = { "Lru/elementcraft/blockstocmd/configuration/CommandConfiguration;", "", "command", "", "runAsConsole", "", "<init>", "(Ljava/lang/String;Z)V", "getCommand", "()Ljava/lang/String;", "getRunAsConsole", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "element-blocks-to-cmd" })
public final class CommandConfiguration
{
    @NotNull
    private final String command;
    private final boolean runAsConsole;
    
    public CommandConfiguration(@NotNull final String command, final boolean runAsConsole) {
        Intrinsics.checkNotNullParameter((Object)command, "command");
        this.command = command;
        this.runAsConsole = runAsConsole;
    }
    
    @NotNull
    public final String getCommand() {
        return this.command;
    }
    
    public final boolean getRunAsConsole() {
        return this.runAsConsole;
    }
    
    @NotNull
    public final String component1() {
        return this.command;
    }
    
    public final boolean component2() {
        return this.runAsConsole;
    }
    
    @NotNull
    public final CommandConfiguration copy(@NotNull final String command, final boolean runAsConsole) {
        Intrinsics.checkNotNullParameter((Object)command, "command");
        return new CommandConfiguration(command, runAsConsole);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "CommandConfiguration(command=" + this.command + ", runAsConsole=" + this.runAsConsole;
    }
    
    @Override
    public int hashCode() {
        int result = this.command.hashCode();
        result = result * 31 + Boolean.hashCode(this.runAsConsole);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommandConfiguration)) {
            return false;
        }
        final CommandConfiguration commandConfiguration = (CommandConfiguration)other;
        return Intrinsics.areEqual((Object)this.command, (Object)commandConfiguration.command) && this.runAsConsole == commandConfiguration.runAsConsole;
    }
}
