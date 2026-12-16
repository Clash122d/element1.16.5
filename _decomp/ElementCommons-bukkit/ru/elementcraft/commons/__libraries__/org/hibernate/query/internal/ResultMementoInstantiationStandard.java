// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteResultBuilderInstantiation;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ResultMementoInstantiation;

public class ResultMementoInstantiationStandard implements ResultMementoInstantiation
{
    private final JavaType<?> instantiatedJtd;
    private final List<ArgumentMemento> argumentMementos;
    
    public ResultMementoInstantiationStandard(final JavaType<?> instantiatedJtd, final List<ArgumentMemento> argumentMementos) {
        this.instantiatedJtd = instantiatedJtd;
        this.argumentMementos = argumentMementos;
    }
    
    @Override
    public ResultBuilder resolve(final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        final List<ResultBuilder> argumentBuilders = (List<ResultBuilder>)CollectionHelper.arrayList(this.argumentMementos.size());
        this.argumentMementos.forEach(argumentMemento -> argumentBuilders.add(argumentMemento.resolve(querySpaceConsumer, context)));
        return new CompleteResultBuilderInstantiation(this.instantiatedJtd, argumentBuilders);
    }
}
