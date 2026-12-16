// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;

public interface Exporter<T extends Exportable>
{
    public static final String[] NO_COMMANDS = ArrayHelper.EMPTY_STRING_ARRAY;
    
    String[] getSqlCreateStrings(final T p0, final Metadata p1, final SqlStringGenerationContext p2);
    
    String[] getSqlDropStrings(final T p0, final Metadata p1, final SqlStringGenerationContext p2);
}
