// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface DomainResult<J> extends DomainResultGraphNode
{
    String getResultVariable();
    
    DomainResultAssembler<J> createResultAssembler(final InitializerParent<?> p0, final AssemblerCreationState p1);
}
