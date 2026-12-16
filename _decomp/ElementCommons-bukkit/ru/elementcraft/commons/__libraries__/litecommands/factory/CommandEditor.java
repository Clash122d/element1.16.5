// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.factory;

import ru.elementcraft.commons.__libraries__.litecommands.meta.CommandMeta;
import java.util.function.Function;
import java.util.Set;
import java.util.Collection;

public interface CommandEditor
{
    public static final CommandEditor NONE = state -> state;
    
    State edit(final State p0);
    
    public interface State
    {
        State name(final String p0);
        
        String getName();
        
        State editChild(final String p0, final CommandEditor p1);
        
        default State aliases(final Collection<String> aliases) {
            return this.aliases(aliases, false);
        }
        
        State aliases(final Collection<String> p0, final boolean p1);
        
        Set<String> getAliases();
        
        default State permission(final Collection<String> permissions) {
            return this.permission(permissions, false);
        }
        
        State permission(final Collection<String> p0, final boolean p1);
        
        default State permissionExcluded(final Collection<String> permissions) {
            return this.permissionExcluded(permissions, false);
        }
        
        State permissionExcluded(final Collection<String> p0, final boolean p1);
        
        State cancel(final boolean p0);
        
        State meta(final Function<CommandMeta, CommandMeta> p0);
    }
}
