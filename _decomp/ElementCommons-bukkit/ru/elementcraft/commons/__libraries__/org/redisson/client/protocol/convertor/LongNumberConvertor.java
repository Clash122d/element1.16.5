// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

import java.math.BigDecimal;

public class LongNumberConvertor implements Convertor<Object>
{
    private Class<?> resultClass;
    
    public LongNumberConvertor(final Class<?> resultClass) {
        this.resultClass = resultClass;
    }
    
    @Override
    public Object convert(final Object result) {
        if (result instanceof Long) {
            final Long res = (Long)result;
            if (this.resultClass.isAssignableFrom(Long.class)) {
                return res;
            }
            if (this.resultClass.isAssignableFrom(Integer.class)) {
                return res.intValue();
            }
            if (this.resultClass.isAssignableFrom(BigDecimal.class)) {
                return new BigDecimal(res);
            }
        }
        if (result instanceof Double) {
            final Double res2 = (Double)result;
            if (this.resultClass.isAssignableFrom(Float.class)) {
                return ((Double)result).floatValue();
            }
            if (this.resultClass.isAssignableFrom(Double.class)) {
                return res2;
            }
        }
        throw new IllegalStateException("Wrong value type!");
    }
}
