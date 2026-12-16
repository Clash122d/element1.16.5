// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission;

import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
final class WrappingPredicatePermission<C> implements PredicatePermission<C>
{
    private final CloudKey<Void> key;
    private final Predicate<C> predicate;
    
    WrappingPredicatePermission(final CloudKey<Void> key, final Predicate<C> predicate) {
        this.key = key;
        this.predicate = predicate;
    }
    
    @Override
    public PermissionResult testPermission(final C sender) {
        return PermissionResult.of(this.predicate.test(sender), this);
    }
    
    @Override
    public CloudKey<Void> key() {
        return this.key;
    }
    
    @Override
    public String toString() {
        return this.key.name();
    }
}
