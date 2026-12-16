// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventTypeSets;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.Generated;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.GenerationTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;

public class GeneratedGeneration implements OnExecutionGenerator
{
    private final EnumSet<EventType> eventTypes;
    private final boolean writable;
    private final String[] sql;
    
    public GeneratedGeneration(final GenerationTime event) {
        this.eventTypes = event.eventTypes();
        this.writable = false;
        this.sql = null;
    }
    
    public GeneratedGeneration(final Generated annotation) {
        this.eventTypes = ((annotation.value() == GenerationTime.INSERT) ? EventTypeSets.fromArray(annotation.event()) : annotation.value().eventTypes());
        this.sql = (String[])(StringHelper.isEmpty(annotation.sql()) ? null : new String[] { annotation.sql() });
        this.writable = (annotation.writable() || this.sql != null);
    }
    
    @Override
    public EnumSet<EventType> getEventTypes() {
        return this.eventTypes;
    }
    
    @Override
    public boolean referenceColumnsInSql(final Dialect dialect) {
        return this.writable;
    }
    
    @Override
    public String[] getReferencedColumnValues(final Dialect dialect) {
        return this.sql;
    }
    
    @Override
    public boolean writePropertyValue() {
        return this.writable && this.sql == null;
    }
}
