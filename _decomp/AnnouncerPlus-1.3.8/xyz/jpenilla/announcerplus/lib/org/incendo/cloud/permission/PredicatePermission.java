// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission;

import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKeyHolder;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface PredicatePermission<C> extends Permission, CloudKeyHolder<Void>
{
    default <C> PredicatePermission<C> of(final CloudKey<Void> key, final Predicate<C> predicate) {
        return new WrappingPredicatePermission<C>(key, predicate);
    }
    
    default <C> PredicatePermission<C> of(final Predicate<C> predicate) {
        return new PredicatePermission<C>() {
            @Override
            public PermissionResult testPermission(final C sender) {
                return PermissionResult.of(predicate.test(sender), this);
            }
        };
    }
    
    default CloudKey<Void> key() {
        return CloudKey.of(this.getClass().getSimpleName());
    }
    
    default String permissionString() {
        return this.key().name();
    }
    
    @API(status = API.Status.STABLE)
    PermissionResult testPermission(final C sender);
    
    default boolean isEmpty() {
        return false;
    }
}
