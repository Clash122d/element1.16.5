// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions.impl;

import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.api.Sender;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.commands.Permissible;
import ru.cwcode.commands.preconditions.Precondition;

public class PermissionPrecondition implements Precondition
{
    Permissible permissible;
    
    public PermissionPrecondition(@NotNull final Permissible permissible) {
        this.permissible = permissible;
    }
    
    @Override
    public boolean canExecute(final Sender sender) {
        final String permission = this.permissible.getPermission();
        return permission == null || permission.isEmpty() || sender.hasPermission(permission) || sender.isOp();
    }
    
    @Override
    public boolean canSee(final Sender sender) {
        return this.canExecute(sender);
    }
    
    @Override
    public String cannotExecuteFeedback(final Sender sender) {
        return CommandsAPI.l10n.get("precondition.permission.cannotExecute", this.permissible.getPermission());
    }
}
