// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteResultBuilderCollectionStandard;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ModelPartResultMementoCollection;

public class ResultMementoCollectionStandard implements ModelPartResultMementoCollection
{
    private final String tableAlias;
    private final NavigablePath navigablePath;
    private final PluralAttributeMapping pluralAttributeDescriptor;
    
    public ResultMementoCollectionStandard(final String tableAlias, final NavigablePath navigablePath, final PluralAttributeMapping pluralAttributeDescriptor) {
        this.tableAlias = tableAlias;
        this.navigablePath = navigablePath;
        this.pluralAttributeDescriptor = pluralAttributeDescriptor;
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
    
    @Override
    public PluralAttributeMapping getPluralAttributeDescriptor() {
        return this.pluralAttributeDescriptor;
    }
    
    @Override
    public ResultBuilder resolve(final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        return new CompleteResultBuilderCollectionStandard(this.tableAlias, this.navigablePath, this.pluralAttributeDescriptor);
    }
}
