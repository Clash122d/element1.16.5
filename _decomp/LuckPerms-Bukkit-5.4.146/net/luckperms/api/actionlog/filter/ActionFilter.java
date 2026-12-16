// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.actionlog.filter;

import java.util.UUID;
import net.luckperms.api.LuckPermsProvider;
import org.jetbrains.annotations.ApiStatus;
import net.luckperms.api.actionlog.Action;
import java.util.function.Predicate;

@ApiStatus.NonExtendable
public interface ActionFilter extends Predicate<Action>
{
    default ActionFilter any() {
        return LuckPermsProvider.get().getActionFilterFactory().any();
    }
    
    default ActionFilter source(final UUID uniqueId) {
        return LuckPermsProvider.get().getActionFilterFactory().source(uniqueId);
    }
    
    default ActionFilter user(final UUID uniqueId) {
        return LuckPermsProvider.get().getActionFilterFactory().user(uniqueId);
    }
    
    default ActionFilter group(final String name) {
        return LuckPermsProvider.get().getActionFilterFactory().group(name);
    }
    
    default ActionFilter track(final String name) {
        return LuckPermsProvider.get().getActionFilterFactory().track(name);
    }
    
    default ActionFilter search(final String query) {
        return LuckPermsProvider.get().getActionFilterFactory().search(query);
    }
    
    boolean test(final Action p0);
}
