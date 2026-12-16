// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchableContainer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilderLegacy;
import java.util.function.BiConsumer;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteFetchBuilderEntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicFetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.dynamic.DynamicResultBuilderEntityStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;

public class FetchMementoHbmStandard implements FetchMemento, Parent
{
    private static final String ELEMENT_PREFIX = "element.";
    private final NavigablePath navigablePath;
    private final String ownerTableAlias;
    private final String tableAlias;
    private final List<String> keyColumnNames;
    private final LockMode lockMode;
    private final FetchParentMemento parent;
    private final Map<String, FetchMemento> fetchMementoMap;
    private final Fetchable fetchable;
    
    public FetchMementoHbmStandard(final NavigablePath navigablePath, final String ownerTableAlias, final String tableAlias, final List<String> keyColumnNames, final LockMode lockMode, final FetchParentMemento parent, final Map<String, FetchMemento> fetchMementoMap, final Fetchable fetchable) {
        this.navigablePath = navigablePath;
        this.ownerTableAlias = ownerTableAlias;
        this.tableAlias = tableAlias;
        this.keyColumnNames = keyColumnNames;
        this.lockMode = lockMode;
        this.parent = parent;
        this.fetchMementoMap = fetchMementoMap;
        this.fetchable = fetchable;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public FetchBuilder resolve(final Parent parent, final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        final Map<String, FetchBuilder> fetchBuilderMap = new HashMap<String, FetchBuilder>();
        this.fetchMementoMap.forEach((attrName, fetchMemento) -> fetchBuilderMap.put(attrName, fetchMemento.resolve(this, querySpaceConsumer, context)));
        DynamicResultBuilderEntityStandard resultBuilder;
        if (this.fetchable instanceof PluralAttributeMapping) {
            resultBuilder = new DynamicResultBuilderEntityStandard((EntityMappingType)((PluralAttributeMapping)this.fetchable).getElementDescriptor().getPartMappingType(), this.tableAlias, this.navigablePath);
            final FetchBuilder element = fetchBuilderMap.get("element");
            if (element != null) {
                if (element instanceof DynamicFetchBuilder) {
                    resultBuilder.addIdColumnAliases((String[])((DynamicFetchBuilder)element).getColumnAliases().toArray(new String[0]));
                }
                else {
                    resultBuilder.addIdColumnAliases((String[])((CompleteFetchBuilderEntityValuedModelPart)element).getColumnAliases().toArray(new String[0]));
                }
            }
            final FetchBuilder index = fetchBuilderMap.get("index");
            if (index != null) {
                resultBuilder.addFetchBuilder(CollectionPart.Nature.INDEX.getName(), index);
            }
            for (final Map.Entry<String, FetchBuilder> entry : fetchBuilderMap.entrySet()) {
                if (entry.getKey().startsWith("element.")) {
                    resultBuilder.addFetchBuilder(entry.getKey().substring("element.".length()), entry.getValue());
                }
            }
        }
        else {
            resultBuilder = new DynamicResultBuilderEntityStandard(((ToOneAttributeMapping)this.fetchable).getEntityMappingType(), this.tableAlias, this.navigablePath);
            final Map<String, FetchBuilder> map = fetchBuilderMap;
            final DynamicResultBuilderEntityStandard obj = resultBuilder;
            Objects.requireNonNull(obj);
            map.forEach(obj::addFetchBuilder);
        }
        return new DynamicFetchBuilderLegacy(this.tableAlias, this.ownerTableAlias, this.fetchable.getFetchableName(), this.keyColumnNames, fetchBuilderMap, resultBuilder);
    }
    
    public interface FetchParentMemento
    {
        NavigablePath getNavigablePath();
        
        FetchableContainer getFetchableContainer();
    }
}
