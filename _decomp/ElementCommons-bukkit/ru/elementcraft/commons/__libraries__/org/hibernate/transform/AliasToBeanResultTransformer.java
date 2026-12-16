// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.transform;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyChainedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyMapImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyFieldImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBasicImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.PropertyAccessStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Setter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TypedTupleTransformer;

@Deprecated
public class AliasToBeanResultTransformer<T> implements ResultTransformer<T>, TypedTupleTransformer<T>
{
    private final Class<T> resultClass;
    private boolean isInitialized;
    private String[] aliases;
    private Setter[] setters;
    
    public AliasToBeanResultTransformer(final Class<T> resultClass) {
        if (resultClass == null) {
            throw new IllegalArgumentException("resultClass cannot be null");
        }
        this.isInitialized = false;
        this.resultClass = resultClass;
    }
    
    @Override
    public Class<T> getTransformedType() {
        return this.resultClass;
    }
    
    @Override
    public T transformTuple(final Object[] tuple, final String[] aliases) {
        T result;
        try {
            if (!this.isInitialized) {
                this.initialize(aliases);
            }
            else {
                this.check(aliases);
            }
            result = this.resultClass.newInstance();
            for (int i = 0; i < aliases.length; ++i) {
                if (this.setters[i] != null) {
                    this.setters[i].set(result, tuple[i]);
                }
            }
        }
        catch (final InstantiationException | IllegalAccessException e) {
            throw new HibernateException("Could not instantiate resultclass: " + this.resultClass.getName());
        }
        return result;
    }
    
    private void initialize(final String[] aliases) {
        final PropertyAccessStrategyChainedImpl propertyAccessStrategy = new PropertyAccessStrategyChainedImpl(new PropertyAccessStrategy[] { PropertyAccessStrategyBasicImpl.INSTANCE, PropertyAccessStrategyFieldImpl.INSTANCE, PropertyAccessStrategyMapImpl.INSTANCE });
        this.aliases = new String[aliases.length];
        this.setters = new Setter[aliases.length];
        for (int i = 0; i < aliases.length; ++i) {
            final String alias = aliases[i];
            if (alias != null) {
                this.aliases[i] = alias;
                this.setters[i] = propertyAccessStrategy.buildPropertyAccess(this.resultClass, alias, true).getSetter();
            }
        }
        this.isInitialized = true;
    }
    
    private void check(final String[] aliases) {
        if (!Arrays.equals(aliases, this.aliases)) {
            throw new IllegalStateException("aliases are different from what is cached; aliases=" + Arrays.asList(aliases) + " cached=" + Arrays.asList(this.aliases));
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AliasToBeanResultTransformer<?> that = (AliasToBeanResultTransformer<?>)o;
        return this.resultClass.equals(that.resultClass) && Arrays.equals(this.aliases, that.aliases);
    }
    
    @Override
    public int hashCode() {
        int result = this.resultClass.hashCode();
        result = 31 * result + ((this.aliases != null) ? Arrays.hashCode(this.aliases) : 0);
        return result;
    }
}
