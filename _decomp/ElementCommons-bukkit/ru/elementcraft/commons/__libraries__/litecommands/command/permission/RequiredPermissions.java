// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.permission;

import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.litecommands.platform.LiteSender;
import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class RequiredPermissions
{
    private final List<String> permissions;
    
    public RequiredPermissions(final Collection<String> permissions) {
        this.permissions = new ArrayList<String>(permissions);
    }
    
    public List<String> getPermissions() {
        return Collections.unmodifiableList((List<? extends String>)this.permissions);
    }
    
    public boolean isEmpty() {
        return this.permissions.isEmpty();
    }
    
    public String join(final CharSequence separator) {
        return String.join(separator, this.permissions);
    }
    
    public RequiredPermissions with(final RequiredPermissions permissions) {
        final List<String> perm = new ArrayList<String>(this.permissions);
        perm.addAll(permissions.permissions);
        return new RequiredPermissions(perm);
    }
    
    public static RequiredPermissions of(final CommandMeta meta, final LiteSender liteSender) {
        final Set<String> perms = new HashSet<String>(meta.getPermissions());
        final Set<String> noPermissions = new HashSet<String>();
        perms.removeAll(meta.getExcludedPermissions());
        for (final String perm : perms) {
            if (liteSender.hasPermission(perm)) {
                continue;
            }
            noPermissions.add(perm);
        }
        return new RequiredPermissions(noPermissions);
    }
}
