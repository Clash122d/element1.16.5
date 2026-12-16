// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.TargetType;
import java.util.EnumSet;

public interface TargetDescriptor
{
    EnumSet<TargetType> getTargetTypes();
    
    ScriptTargetOutput getScriptTargetOutput();
}
