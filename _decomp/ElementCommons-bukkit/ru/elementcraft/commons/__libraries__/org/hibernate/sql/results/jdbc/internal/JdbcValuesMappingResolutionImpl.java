// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal;

import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.InitializersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingResolution;

public class JdbcValuesMappingResolutionImpl implements JdbcValuesMappingResolution
{
    private final DomainResultAssembler<?>[] domainResultAssemblers;
    private final Initializer<?>[] resultInitializers;
    private final boolean hasCollectionInitializers;
    private final InitializersList initializersList;
    
    public JdbcValuesMappingResolutionImpl(final DomainResultAssembler<?>[] domainResultAssemblers, final boolean hasCollectionInitializers, final InitializersList initializersList) {
        this(domainResultAssemblers, getResultInitializers(domainResultAssemblers), hasCollectionInitializers, initializersList);
    }
    
    private JdbcValuesMappingResolutionImpl(final DomainResultAssembler<?>[] domainResultAssemblers, final Initializer<?>[] resultInitializers, final boolean hasCollectionInitializers, final InitializersList initializersList) {
        this.domainResultAssemblers = domainResultAssemblers;
        this.resultInitializers = resultInitializers;
        this.hasCollectionInitializers = hasCollectionInitializers;
        this.initializersList = initializersList;
    }
    
    private static Initializer<?>[] getResultInitializers(final DomainResultAssembler<?>[] resultAssemblers) {
        final LinkedHashSet<Initializer<?>> initializers = new LinkedHashSet<Initializer<?>>(resultAssemblers.length);
        for (final DomainResultAssembler<?> resultAssembler : resultAssemblers) {
            resultAssembler.forEachResultAssembler((initializer, list) -> list.add(initializer), initializers);
        }
        return initializers.toArray(Initializer.EMPTY_ARRAY);
    }
    
    @Override
    public DomainResultAssembler<?>[] getDomainResultAssemblers() {
        return this.domainResultAssemblers;
    }
    
    @Override
    public boolean hasCollectionInitializers() {
        return this.hasCollectionInitializers;
    }
    
    @Override
    public Initializer<?>[] getResultInitializers() {
        return this.resultInitializers;
    }
    
    @Override
    public Initializer<?>[] getInitializers() {
        return this.initializersList.getInitializers();
    }
    
    @Override
    public Initializer<?>[] getSortedForResolveInstance() {
        return this.initializersList.getSortedForResolveInstance();
    }
}
