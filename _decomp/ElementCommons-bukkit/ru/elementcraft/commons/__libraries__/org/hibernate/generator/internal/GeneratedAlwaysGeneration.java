// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventTypeSets;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;

public class GeneratedAlwaysGeneration implements OnExecutionGenerator
{
    @Override
    public EnumSet<EventType> getEventTypes() {
        return EventTypeSets.ALL;
    }
    
    @Override
    public boolean writePropertyValue() {
        return false;
    }
    
    @Override
    public boolean referenceColumnsInSql(final Dialect dialect) {
        return false;
    }
    
    @Override
    public String[] getReferencedColumnValues(final Dialect dialect) {
        return null;
    }
}
