// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteFetchBuilderBasicPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMementoBasic;

public class FetchMementoBasicStandard implements FetchMementoBasic
{
    private final NavigablePath navigablePath;
    private final BasicValuedModelPart fetchedAttribute;
    private final String columnAlias;
    
    public FetchMementoBasicStandard(final NavigablePath navigablePath, final BasicValuedModelPart fetchedAttribute, final String columnAlias) {
        this.navigablePath = navigablePath;
        this.fetchedAttribute = fetchedAttribute;
        this.columnAlias = columnAlias;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    public BasicValuedModelPart getFetchedAttribute() {
        return this.fetchedAttribute;
    }
    
    public String getColumnAlias() {
        return this.columnAlias;
    }
    
    @Override
    public FetchBuilder resolve(final FetchMemento.Parent parent, final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        return new CompleteFetchBuilderBasicPart(this.navigablePath, this.fetchedAttribute, this.columnAlias);
    }
}
