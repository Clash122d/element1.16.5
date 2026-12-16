// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import java.util.function.Predicate;

public class PermissionPredicate<T> implements Predicate<T>
{
    private final CommandPlatform<T> platform;
    private PermissionRegistry permission;
    
    @Override
    public boolean test(final T t) {
        return this.platform.detectAndConvertSender(t).hasPermission(this.permission);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "PermissionPredicate(platform=" + this.getPlatform() + ", permission=" + this.getPermission() + ")";
    }
    
    public void setPermission(final PermissionRegistry permission) {
        this.permission = permission;
    }
    
    public CommandPlatform<T> getPlatform() {
        return this.platform;
    }
    
    public PermissionRegistry getPermission() {
        return this.permission;
    }
    
    public PermissionPredicate(final CommandPlatform<T> platform, final PermissionRegistry permission) {
        this.platform = platform;
        this.permission = permission;
    }
}
