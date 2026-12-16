// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import java.util.stream.Stream;
import java.util.function.Predicate;
import java.util.Objects;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.util.Set;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.Command;

public class PermissionCondition implements Command.Condition
{
    private static final Key<Actor> ACTOR_KEY;
    private final Set<String> permissions;
    private final boolean queued;
    
    public PermissionCondition(final Set<String> permissions) {
        this(permissions, true);
    }
    
    public PermissionCondition(final Set<String> permissions, final boolean queued) {
        this.permissions = permissions;
        this.queued = queued;
    }
    
    public Set<String> getPermissions() {
        return this.permissions;
    }
    
    @Override
    public boolean satisfied(final InjectedValueAccess context) {
        return this.permissions.isEmpty() || context.injectedValue(PermissionCondition.ACTOR_KEY).map(actor -> {
            this.permissions.stream();
            Objects.requireNonNull(actor);
            final Stream<Object> stream;
            return stream.anyMatch((Predicate<? super Object>)actor::hasPermission);
        }).orElse(false);
    }
    
    public boolean isQueued() {
        return this.queued;
    }
    
    static {
        ACTOR_KEY = Key.of(Actor.class);
    }
}
