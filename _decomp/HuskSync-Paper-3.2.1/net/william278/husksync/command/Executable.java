// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.CommandUser;

public interface Executable
{
    void onExecuted(@NotNull final CommandUser p0, @NotNull final String[] p1);
}
