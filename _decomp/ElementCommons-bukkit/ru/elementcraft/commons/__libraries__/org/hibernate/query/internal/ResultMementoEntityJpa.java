// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteResultBuilderEntityJpa;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.DelayedFetchBuilderBasicPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.implicit.ImplicitFetchBuilderBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.BasicValuedFetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderEntityValued;
import java.util.function.Consumer;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMementoBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ResultMementoEntity;

public class ResultMementoEntityJpa implements ResultMementoEntity, FetchMemento.Parent
{
    private final NavigablePath navigablePath;
    private final EntityMappingType entityDescriptor;
    private final LockMode lockMode;
    private final FetchMementoBasic discriminatorMemento;
    private final Map<String, FetchMemento> explicitFetchMementoMap;
    
    public ResultMementoEntityJpa(final EntityMappingType entityDescriptor, final LockMode lockMode, final FetchMementoBasic discriminatorMemento, final Map<String, FetchMemento> explicitFetchMementoMap) {
        this.navigablePath = new NavigablePath(entityDescriptor.getEntityName());
        this.entityDescriptor = entityDescriptor;
        this.lockMode = lockMode;
        this.discriminatorMemento = discriminatorMemento;
        this.explicitFetchMementoMap = explicitFetchMementoMap;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ResultBuilderEntityValued resolve(final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        final EntityDiscriminatorMapping discriminatorMapping = this.entityDescriptor.getDiscriminatorMapping();
        BasicValuedFetchBuilder discriminatorFetchBuilder;
        if (discriminatorMapping == null || !this.entityDescriptor.hasSubclasses()) {
            assert this.discriminatorMemento == null;
            discriminatorFetchBuilder = null;
        }
        else if (this.discriminatorMemento != null) {
            discriminatorFetchBuilder = (BasicValuedFetchBuilder)this.discriminatorMemento.resolve(this, querySpaceConsumer, context);
        }
        else {
            discriminatorFetchBuilder = new ImplicitFetchBuilderBasic(this.navigablePath, discriminatorMapping);
        }
        final HashMap<String, FetchBuilder> explicitFetchBuilderMap = new HashMap<String, FetchBuilder>();
        if (!this.explicitFetchMementoMap.isEmpty()) {
            this.explicitFetchMementoMap.forEach((relativePath, fetchMemento) -> explicitFetchBuilderMap.put(relativePath, fetchMemento.resolve(this, querySpaceConsumer, context)));
            final boolean isEnhancedForLazyLoading = this.entityDescriptor.getRepresentationStrategy().isBytecodeEnhanced();
            this.entityDescriptor.forEachAttributeMapping(attributeMapping -> {
                final BasicValuedModelPart basicPart = attributeMapping.asBasicValuedModelPart();
                if (basicPart != null) {
                    final Function<String, FetchBuilder> fetchBuilderCreator = k -> new DelayedFetchBuilderBasicPart(this.navigablePath.append(k), basicPart, isEnhancedForLazyLoading);
                    explicitFetchBuilderMap.computeIfAbsent(attributeMapping.getFetchableName(), fetchBuilderCreator);
                }
                return;
            });
        }
        return new CompleteResultBuilderEntityJpa(this.navigablePath, this.entityDescriptor, this.lockMode, discriminatorFetchBuilder, explicitFetchBuilderMap);
    }
}
