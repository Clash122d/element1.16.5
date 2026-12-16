// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultSetMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ResultMemento;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.NamedResultSetMappingMemento;

public class NamedResultSetMappingMementoImpl implements NamedResultSetMappingMemento
{
    private final String name;
    private final List<ResultMemento> resultMementos;
    
    public NamedResultSetMappingMementoImpl(final String name, final List<ResultMemento> resultMementos) {
        this.name = name;
        this.resultMementos = resultMementos;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public void resolve(final ResultSetMapping resultSetMapping, final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        this.resultMementos.forEach(memento -> resultSetMapping.addResultBuilder(memento.resolve(querySpaceConsumer, context)));
    }
}
