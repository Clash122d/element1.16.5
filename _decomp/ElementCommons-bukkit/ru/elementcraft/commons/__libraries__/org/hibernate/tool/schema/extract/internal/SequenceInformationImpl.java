// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.SequenceInformation;

public class SequenceInformationImpl implements SequenceInformation
{
    private final QualifiedSequenceName sequenceName;
    private final Number startValue;
    private final Number minValue;
    private final Number maxValue;
    private final Number incrementValue;
    
    public SequenceInformationImpl(final QualifiedSequenceName sequenceName, final Number startValue, final Number minValue, final Number maxValue, final Number incrementValue) {
        this.sequenceName = sequenceName;
        this.startValue = startValue;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.incrementValue = incrementValue;
    }
    
    @Override
    public QualifiedSequenceName getSequenceName() {
        return this.sequenceName;
    }
    
    @Override
    public Number getStartValue() {
        return this.startValue;
    }
    
    @Override
    public Number getMinValue() {
        return this.minValue;
    }
    
    @Override
    public Number getMaxValue() {
        return this.maxValue;
    }
    
    @Override
    public Number getIncrementValue() {
        return this.incrementValue;
    }
}
