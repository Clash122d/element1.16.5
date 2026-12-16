// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;

public class BasicResult<T> implements DomainResult<T>, BasicResultGraphNode<T>
{
    private final String resultVariable;
    private final JavaType<T> javaType;
    private final NavigablePath navigablePath;
    private final BasicResultAssembler<T> assembler;
    
    public BasicResult(final int jdbcValuesArrayPosition, final String resultVariable, final JdbcMapping jdbcMapping) {
        this(jdbcValuesArrayPosition, resultVariable, jdbcMapping, null, false, false);
    }
    
    public BasicResult(final int jdbcValuesArrayPosition, final String resultVariable, final JdbcMapping jdbcMapping, final NavigablePath navigablePath, final boolean coerceResultType, final boolean unwrapRowProcessingState) {
        this(jdbcValuesArrayPosition, resultVariable, jdbcMapping.getJavaTypeDescriptor(), jdbcMapping.getValueConverter(), navigablePath, coerceResultType, unwrapRowProcessingState);
    }
    
    public BasicResult(final int valuesArrayPosition, final String resultVariable, final JavaType<T> javaType, final BasicValueConverter<T, ?> valueConverter, final NavigablePath navigablePath, final boolean coerceResultType, final boolean unwrapRowProcessingState) {
        this.resultVariable = resultVariable;
        this.javaType = javaType;
        this.navigablePath = navigablePath;
        if (coerceResultType) {
            this.assembler = new CoercingResultAssembler<T>(valuesArrayPosition, javaType, valueConverter, unwrapRowProcessingState);
        }
        else {
            this.assembler = new BasicResultAssembler<T>(valuesArrayPosition, javaType, valueConverter, unwrapRowProcessingState);
        }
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
        valueIndexes.set(this.assembler.valuesArrayPosition);
    }
}
