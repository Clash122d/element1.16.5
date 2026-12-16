// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

import com.google.common.collect.ImmutableList;
import org.enginehub.piston.inject.Key;
import com.google.common.collect.ImmutableSet;
import org.enginehub.piston.CommandValue;
import org.enginehub.piston.CommandParameters;

public interface ArgAcceptingCommandPart extends ArgConsumingCommandPart
{
    default CommandValue value(final CommandParameters parameters) {
        return parameters.valueOf(this);
    }
    
    ImmutableSet<Key<?>> getTypes();
    
    ImmutableList<String> getDefaults();
}
