// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class OrdinalParameterDescriptor<T> extends AbstractParameterDescriptor<T>
{
    private final int label;
    private final int valuePosition;
    
    public OrdinalParameterDescriptor(final int label, final int valuePosition, final BindableType<T> expectedType, final int[] sourceLocations) {
        super(sourceLocations, expectedType);
        this.label = label;
        this.valuePosition = valuePosition;
    }
    
    @Override
    public Integer getPosition() {
        return this.label;
    }
    
    public int getValuePosition() {
        return this.valuePosition;
    }
}
