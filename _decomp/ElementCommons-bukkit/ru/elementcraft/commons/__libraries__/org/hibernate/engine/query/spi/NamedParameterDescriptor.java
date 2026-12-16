// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class NamedParameterDescriptor<T> extends AbstractParameterDescriptor<T>
{
    private final String name;
    
    public NamedParameterDescriptor(final String name, final BindableType<T> expectedType, final int[] sourceLocations) {
        super(sourceLocations, expectedType);
        this.name = name;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final NamedParameterDescriptor<?> that = (NamedParameterDescriptor<?>)o;
        return this.getName().equals(that.getName());
    }
    
    @Override
    public int hashCode() {
        return this.getName().hashCode();
    }
}
