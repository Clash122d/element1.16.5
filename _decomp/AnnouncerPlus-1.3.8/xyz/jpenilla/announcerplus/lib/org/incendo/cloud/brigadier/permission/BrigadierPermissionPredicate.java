// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.permission;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.lang.reflect.Type;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.SenderMapper;
import org.apiguardian.api.API;
import java.util.function.Predicate;

@API(status = API.Status.INTERNAL, since = "2.0.0")
public final class BrigadierPermissionPredicate<C, S> implements Predicate<S>
{
    private final SenderMapper<S, C> senderMapper;
    private final BrigadierPermissionChecker<C> permissionChecker;
    private final CommandNode<?> node;
    
    public BrigadierPermissionPredicate(final SenderMapper<S, C> senderMapper, final BrigadierPermissionChecker<C> permissionChecker, final CommandNode<?> node) {
        this.senderMapper = senderMapper;
        this.permissionChecker = permissionChecker;
        this.node = node;
    }
    
    @Override
    public boolean test(final S source) {
        final C cloudSender = this.senderMapper.map(source);
        final Map<Type, Permission> accessMap = this.node.nodeMeta().getOrDefault(CommandNode.META_KEY_ACCESS, Collections.emptyMap());
        for (final Map.Entry<Type, Permission> entry : accessMap.entrySet()) {
            if (GenericTypeReflector.isSuperType(entry.getKey(), cloudSender.getClass()) && this.permissionChecker.hasPermission(cloudSender, entry.getValue())) {
                return true;
            }
        }
        return false;
    }
}
