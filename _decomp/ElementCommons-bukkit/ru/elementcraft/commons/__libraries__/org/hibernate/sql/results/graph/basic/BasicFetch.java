// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.basic;

import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.UnfetchedBasicPartResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.UnfetchedResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetch;

public class BasicFetch<T> implements Fetch, BasicResultGraphNode<T>
{
    private final NavigablePath navigablePath;
    private final FetchParent fetchParent;
    private final BasicValuedModelPart valuedMapping;
    private final DomainResultAssembler<T> assembler;
    private final FetchTiming fetchTiming;
    
    public BasicFetch(final int valuesArrayPosition, final FetchParent fetchParent, final NavigablePath fetchablePath, final BasicValuedModelPart valuedMapping, final FetchTiming fetchTiming, final DomainResultCreationState creationState, final boolean unwrapRowProcessingState) {
        this(valuesArrayPosition, fetchParent, fetchablePath, valuedMapping, valuedMapping.getJdbcMapping().getValueConverter(), fetchTiming, true, creationState, false, unwrapRowProcessingState);
    }
    
    public BasicFetch(final int valuesArrayPosition, final FetchParent fetchParent, final NavigablePath fetchablePath, final BasicValuedModelPart valuedMapping, final BasicValueConverter<T, ?> valueConverter, final FetchTiming fetchTiming, final boolean canBasicPartFetchBeDelayed, final DomainResultCreationState creationState, final boolean coerceResultType, final boolean unwrapRowProcessingState) {
        this.navigablePath = fetchablePath;
        this.fetchParent = fetchParent;
        this.valuedMapping = valuedMapping;
        this.fetchTiming = fetchTiming;
        final JavaType<T> javaType = (JavaType<T>)valuedMapping.getJavaType();
        if (fetchTiming == FetchTiming.DELAYED && valuesArrayPosition == -1) {
            if (canBasicPartFetchBeDelayed) {
                this.assembler = new UnfetchedResultAssembler<T>(javaType);
            }
            else {
                this.assembler = new UnfetchedBasicPartResultAssembler<T>(javaType);
            }
        }
        else if (coerceResultType) {
            this.assembler = new CoercingResultAssembler<T>(valuesArrayPosition, javaType, valueConverter, unwrapRowProcessingState);
        }
        else {
            this.assembler = new BasicResultAssembler<T>(valuesArrayPosition, javaType, valueConverter, unwrapRowProcessingState);
        }
    }
    
    @Override
    public FetchTiming getTiming() {
        return this.fetchTiming;
    }
    
    @Override
    public boolean hasTableGroup() {
        return this.fetchTiming == FetchTiming.IMMEDIATE;
    }
    
    @Override
    public FetchParent getFetchParent() {
        return this.fetchParent;
    }
    
    @Override
    public Fetchable getFetchedMapping() {
        return this.valuedMapping;
    }
    
    @Override
    public JavaType<?> getResultJavaType() {
        return null;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public DomainResultAssembler<T> createAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return this.assembler;
    }
    
    @Override
    public DomainResultAssembler<T> createResultAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        return this.assembler;
    }
    
    @Override
    public String getResultVariable() {
        return null;
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        if (this.assembler instanceof BasicResultAssembler) {
            valueIndexes.set(((BasicResultAssembler)this.assembler).valuesArrayPosition);
        }
    }
}
