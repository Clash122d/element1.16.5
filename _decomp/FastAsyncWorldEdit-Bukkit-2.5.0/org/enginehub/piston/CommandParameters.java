// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

import org.enginehub.piston.converter.ArgumentConverterAccess;
import javax.annotation.Nullable;
import org.enginehub.piston.part.ArgAcceptingCommandPart;
import org.enginehub.piston.part.CommandPart;
import org.enginehub.piston.inject.InjectedValueAccess;

public interface CommandParameters extends InjectedValueAccess
{
    boolean has(final CommandPart p0);
    
    CommandValue valueOf(final ArgAcceptingCommandPart p0);
    
    @Nullable
    CommandMetadata getMetadata();
    
    ArgumentConverterAccess getConverters();
}
