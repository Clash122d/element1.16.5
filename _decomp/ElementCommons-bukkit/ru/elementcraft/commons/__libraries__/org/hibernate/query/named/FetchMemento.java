// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.named;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;
import java.util.function.Consumer;

public interface FetchMemento extends ModelPartReferenceMemento
{
    FetchBuilder resolve(final Parent p0, final Consumer<String> p1, final ResultSetMappingResolutionContext p2);
    
    public interface Parent extends ModelPartReferenceMemento
    {
    }
}
