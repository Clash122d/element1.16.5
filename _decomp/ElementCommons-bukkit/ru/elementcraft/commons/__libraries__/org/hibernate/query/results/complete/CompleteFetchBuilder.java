// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;

public interface CompleteFetchBuilder extends FetchBuilder, ModelPartReference
{
    Fetchable getReferencedPart();
    
    List<String> getColumnAliases();
}
