// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public interface TupleType<J> extends SqmExpressible<J>
{
    int componentCount();
    
    String getComponentName(final int p0);
    
    List<String> getComponentNames();
    
    SqmExpressible<?> get(final int p0);
    
    SqmExpressible<?> get(final String p0);
}
