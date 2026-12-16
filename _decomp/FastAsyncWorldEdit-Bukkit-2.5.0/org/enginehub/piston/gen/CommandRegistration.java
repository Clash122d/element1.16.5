// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.gen;

import java.util.Collection;
import org.enginehub.piston.CommandManager;

public interface CommandRegistration<CI>
{
    CommandRegistration<CI> commandManager(final CommandManager p0);
    
    CommandRegistration<CI> containerInstance(final CI p0);
    
    CommandRegistration<CI> listeners(final Collection<CommandCallListener> p0);
    
    void build();
}
