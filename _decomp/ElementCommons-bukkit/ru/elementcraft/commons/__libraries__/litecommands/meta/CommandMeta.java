// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.meta;

import ru.elementcraft.commons.__libraries__.litecommands.command.amount.AmountValidator;
import java.util.function.Function;
import java.util.Collection;
import java.util.Map;

public interface CommandMeta extends Meta
{
    public static final MetaKey<Boolean> ASYNCHRONOUS = MetaKey.of("asynchronous", Boolean.class, false);
    
     <T> CommandMeta set(final MetaKey<T> p0, final T p1);
    
     <T> T get(final MetaKey<T> p0);
    
    Map<MetaKey<?>, Object> getMeta();
    
    CommandMeta apply(final Meta p0);
    
    CommandMeta addPermission(final String... p0);
    
    CommandMeta addPermission(final Collection<String> p0);
    
    CommandMeta removePermission(final String... p0);
    
    CommandMeta removePermission(final Collection<String> p0);
    
    CommandMeta clearPermissions();
    
    Collection<String> getPermissions();
    
    CommandMeta addExcludedPermission(final String... p0);
    
    CommandMeta addExcludedPermission(final Collection<String> p0);
    
    CommandMeta removeExcludedPermission(final String... p0);
    
    CommandMeta removeExcludedPermission(final Collection<String> p0);
    
    CommandMeta clearExcludedPermissions();
    
    Collection<String> getExcludedPermissions();
    
    CommandMeta applyAmountValidator(final Function<AmountValidator, AmountValidator> p0);
    
    AmountValidator getAmountValidator();
    
    CommandMeta setAmountValidator(final AmountValidator p0);
    
    CommandMeta applyCommandMeta(final CommandMeta p0);
    
    default CommandMeta create() {
        return new CommandMetaImpl();
    }
}
