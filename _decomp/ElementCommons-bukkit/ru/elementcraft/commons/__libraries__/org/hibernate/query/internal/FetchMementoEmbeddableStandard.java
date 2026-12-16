// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteFetchBuilderEmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;

public class FetchMementoEmbeddableStandard implements FetchMemento
{
    private final NavigablePath navigablePath;
    private final EmbeddableValuedModelPart attributeMapping;
    private final List<String> columnNames;
    
    public FetchMementoEmbeddableStandard(final NavigablePath navigablePath, final EmbeddableValuedModelPart attributeMapping, final List<String> columnNames) {
        this.navigablePath = navigablePath;
        this.attributeMapping = attributeMapping;
        this.columnNames = columnNames;
    }
    
    @Override
    public FetchBuilder resolve(final Parent parent, final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        return new CompleteFetchBuilderEmbeddableValuedModelPart(this.navigablePath, this.attributeMapping, this.columnNames);
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    public EmbeddableValuedModelPart getAttributeMapping() {
        return this.attributeMapping;
    }
    
    public List<String> getColumnNames() {
        return this.columnNames;
    }
}
