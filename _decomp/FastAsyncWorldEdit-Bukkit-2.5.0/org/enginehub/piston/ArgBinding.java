// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

import org.enginehub.piston.part.CommandPart;
import com.google.common.collect.ImmutableSet;

public interface ArgBinding
{
    String getInput();
    
    ImmutableSet<CommandPart> getParts();
}
