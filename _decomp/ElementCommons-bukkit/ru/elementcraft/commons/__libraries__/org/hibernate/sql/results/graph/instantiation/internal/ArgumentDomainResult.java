// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;

public class ArgumentDomainResult<A> implements DomainResult<A>
{
    private final DomainResult<A> realDomainResult;
    
    public ArgumentDomainResult(final DomainResult<A> realDomainResult) {
        this.realDomainResult = realDomainResult;
    }
    
    @Override
    public String getResultVariable() {
        return this.realDomainResult.getResultVariable();
    }
    
    @Override
    public boolean containsAnyNonScalarResults() {
        return this.realDomainResult.containsAnyNonScalarResults();
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return this.realDomainResult.getResultJavaType();
    }
    
    @Override
    public ArgumentReader<A> createResultAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return new ArgumentReader<A>(this.realDomainResult.createResultAssembler(parent, creationState), this.getResultVariable());
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        this.realDomainResult.collectValueIndexesToCache(valueIndexes);
    }
}
