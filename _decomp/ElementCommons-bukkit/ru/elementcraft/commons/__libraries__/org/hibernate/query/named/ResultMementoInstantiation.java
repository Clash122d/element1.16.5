// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.named;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.internal.ResultSetMappingResolutionContext;
import java.util.function.Consumer;

public interface ResultMementoInstantiation extends ResultMemento
{
    public static class ArgumentMemento
    {
        private final ResultMemento argumentMemento;
        
        public ArgumentMemento(final ResultMemento argumentMemento) {
            this.argumentMemento = argumentMemento;
        }
        
        public ResultBuilder resolve(final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
            return this.argumentMemento.resolve(querySpaceConsumer, context);
        }
    }
}
