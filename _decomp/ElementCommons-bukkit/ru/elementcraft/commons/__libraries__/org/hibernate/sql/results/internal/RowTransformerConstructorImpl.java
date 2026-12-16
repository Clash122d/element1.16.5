// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmExpressibleAccessor;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.InstantiationException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TupleElement;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;

public class RowTransformerConstructorImpl<T> implements RowTransformer<T>
{
    private final Class<T> type;
    private final Constructor<T> constructor;
    
    public RowTransformerConstructorImpl(final Class<T> type, final TupleMetadata tupleMetadata) {
        this.type = type;
        final List<TupleElement<?>> elements = tupleMetadata.getList();
        final Class<?>[] sig = new Class[elements.size()];
        for (int i = 0; i < elements.size(); ++i) {
            sig[i] = resolveElementJavaType(elements.get(i));
        }
        try {
            (this.constructor = type.getDeclaredConstructor(sig)).setAccessible(true);
        }
        catch (final Exception e) {
            throw new InstantiationException("Cannot instantiate query result type ", type, e);
        }
    }
    
    private static Class<?> resolveElementJavaType(final TupleElement<?> element) {
        if (element instanceof SqmExpressibleAccessor) {
            final SqmExpressible<?> expressible = ((SqmExpressibleAccessor)element).getExpressible();
            if (expressible != null && expressible.getExpressibleJavaType() != null) {
                return expressible.getExpressibleJavaType().getJavaTypeClass();
            }
        }
        return element.getJavaType();
    }
    
    @Override
    public T transformRow(final Object[] row) {
        try {
            return this.constructor.newInstance(row);
        }
        catch (final Exception e) {
            throw new InstantiationException("Cannot instantiate query result type", this.type, e);
        }
    }
    
    @Override
    public int determineNumberOfResultElements(final int rawElementCount) {
        return 1;
    }
}
