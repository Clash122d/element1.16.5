// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.tuple;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic.BasicResultGraphNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;

public class TupleResult<T> implements DomainResult<T>, BasicResultGraphNode<T>
{
    private final String resultVariable;
    private final JavaType<T> javaType;
    private final NavigablePath navigablePath;
    private final TupleResultAssembler<T> assembler;
    
    public TupleResult(final int[] jdbcValuesArrayPositions, final String resultVariable, final JavaType<T> javaType) {
        this(jdbcValuesArrayPositions, resultVariable, javaType, null);
    }
    
    public TupleResult(final int[] jdbcValuesArrayPositions, final String resultVariable, final JavaType<T> javaType, final NavigablePath navigablePath) {
        this.resultVariable = resultVariable;
        this.javaType = javaType;
        this.navigablePath = navigablePath;
        this.assembler = new TupleResultAssembler<T>(jdbcValuesArrayPositions, javaType);
    }
    
    @Override
    public String getResultVariable() {
        return this.resultVariable;
    }
    
    @Override
    public JavaType<T> getResultJavaType() {
        return this.javaType;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Internal
    public DomainResultAssembler<T> getAssembler() {
        return this.assembler;
    }
    
    @Override
    public DomainResultAssembler<T> createResultAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return this.assembler;
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        for (final int valuesArrayPosition : this.assembler.getValuesArrayPositions()) {
            valueIndexes.set(valuesArrayPosition);
        }
    }
}
