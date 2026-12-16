// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.List;

public interface SingularAttributeSourceOneToOne extends SingularAttributeSourceToOne
{
    List<DerivedValueSource> getFormulaSources();
    
    boolean isConstrained();
}
