// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class DoubleReplayConvertor implements Convertor<Double>
{
    private Double nullValue;
    
    public DoubleReplayConvertor() {
    }
    
    public DoubleReplayConvertor(final Double nullValue) {
        this.nullValue = nullValue;
    }
    
    @Override
    public Double convert(final Object obj) {
        if (obj == null || obj.toString().isEmpty()) {
            return this.nullValue;
        }
        return Double.valueOf(obj.toString());
    }
}
