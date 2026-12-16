// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ImplicitAttributeFetchBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.FetchBuilder;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.FetchMemento;

public class ImplicitAttributeFetchMemento implements FetchMemento
{
    private final NavigablePath navigablePath;
    private final AttributeMapping attributeMapping;
    
    public ImplicitAttributeFetchMemento(final NavigablePath navigablePath, final AttributeMapping attributeMapping) {
        this.navigablePath = navigablePath;
        this.attributeMapping = attributeMapping;
    }
    
    @Override
    public FetchBuilder resolve(final Parent parent, final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        return new ImplicitAttributeFetchBuilder(this.navigablePath, this.attributeMapping);
    }
    
    @Override
    public NavigablePath getNavigablePath() {
        return this.navigablePath;
    }
}
