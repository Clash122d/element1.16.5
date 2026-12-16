// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.ForeignKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface Cleaner
{
    String getSqlBeforeString();
    
    String getSqlAfterString();
    
    String getSqlDisableConstraintString(final ForeignKey p0, final Metadata p1, final SqlStringGenerationContext p2);
    
    String getSqlEnableConstraintString(final ForeignKey p0, final Metadata p1, final SqlStringGenerationContext p2);
    
    String[] getSqlTruncateStrings(final Collection<Table> p0, final Metadata p1, final SqlStringGenerationContext p2);
}
