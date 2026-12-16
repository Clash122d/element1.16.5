// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteFetchBuilderEntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityValuedFetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;

public class FetchMementoEntityStandard implements FetchMemento
{
    private final NavigablePath navigablePath;
    private final EntityValuedFetchable attributeMapping;
    private final List<String> columnNames;
    
    public FetchMementoEntityStandard(final NavigablePath navigablePath, final EntityValuedFetchable attributeMapping, final List<String> columnNames) {
        this.navigablePath = navigablePath;
        this.attributeMapping = attributeMapping;
        this.columnNames = columnNames;
    }
    
    @Override
    public FetchBuilder resolve(final Parent parent, final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        return new CompleteFetchBuilderEntityValuedModelPart(this.navigablePath, this.attributeMapping, this.columnNames);
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
}
