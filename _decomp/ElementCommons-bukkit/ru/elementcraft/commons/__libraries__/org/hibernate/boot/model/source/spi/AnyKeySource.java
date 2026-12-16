// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitAnyKeyColumnNameSource;

public interface AnyKeySource extends ImplicitAnyKeyColumnNameSource
{
    HibernateTypeSource getTypeSource();
    
    List<RelationalValueSource> getRelationalValueSources();
}
