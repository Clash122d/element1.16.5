// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteResultBuilderEntityStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.BasicValuedFetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderEntityValued;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryLogging;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMementoBasic;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ResultMementoEntity;

public class ResultMementoEntityStandard implements ResultMementoEntity, FetchMemento.Parent
{
    private final String tableAlias;
    private final NavigablePath navigablePath;
    private final EntityMappingType entityDescriptor;
    private final LockMode lockMode;
    private final FetchMementoBasic discriminatorMemento;
    private final Map<String, FetchMemento> fetchMementoMap;
    
    public ResultMementoEntityStandard(final String tableAlias, final EntityMappingType entityDescriptor, final LockMode lockMode, final FetchMementoBasic discriminatorMemento, final Map<String, FetchMemento> fetchMementoMap) {
        this.tableAlias = tableAlias;
        this.navigablePath = new NavigablePath(entityDescriptor.getEntityName());
        this.entityDescriptor = entityDescriptor;
        this.lockMode = lockMode;
        this.discriminatorMemento = discriminatorMemento;
        this.fetchMementoMap = fetchMementoMap;
        QueryLogging.QUERY_LOGGER.debugf("Created ResultMementoEntityStandard - %s", this.navigablePath);
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public ResultBuilderEntityValued resolve(final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        final BasicValuedFetchBuilder discriminatorResultBuilder = (this.discriminatorMemento != null) ? ((BasicValuedFetchBuilder)this.discriminatorMemento.resolve(this, querySpaceConsumer, context)) : null;
        final HashMap<String, FetchBuilder> fetchBuilderMap = new HashMap<String, FetchBuilder>();
        this.fetchMementoMap.forEach((attrName, fetchMemento) -> fetchBuilderMap.put(attrName, fetchMemento.resolve(this, querySpaceConsumer, context)));
        return new CompleteResultBuilderEntityStandard(this.tableAlias, this.navigablePath, this.entityDescriptor, this.lockMode, discriminatorResultBuilder, fetchBuilderMap);
    }
}
