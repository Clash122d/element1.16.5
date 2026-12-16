// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;

public class SizeSourceImpl implements SizeSource
{
    private final Integer length;
    private final Integer scale;
    private final Integer precision;
    
    public SizeSourceImpl(final Integer length, final Integer scale, final Integer precision) {
        this.length = length;
        this.scale = scale;
        this.precision = precision;
    }
    
    @Override
    public Integer getLength() {
        return this.length;
    }
    
    @Override
    public Integer getPrecision() {
        return this.precision;
    }
    
    @Override
    public Integer getScale() {
        return this.scale;
    }
}
