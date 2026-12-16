// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

import java.math.BigDecimal;

public class NumberConvertor implements Convertor<Object>
{
    private Class<?> resultClass;
    
    public NumberConvertor(final Class<?> resultClass) {
        this.resultClass = resultClass;
    }
    
    @Override
    public Object convert(final Object result) {
        final String res = (String)result;
        if (this.resultClass.isAssignableFrom(Long.class)) {
            final Object obj = Long.parseLong(res);
            return obj;
        }
        if (this.resultClass.isAssignableFrom(Integer.class)) {
            final Object obj = Integer.parseInt(res);
            return obj;
        }
        if (this.resultClass.isAssignableFrom(Float.class)) {
            final Object obj = Float.parseFloat(res);
            return obj;
        }
        if (this.resultClass.isAssignableFrom(Double.class)) {
            final Object obj = Double.parseDouble(res);
            return obj;
        }
        if (this.resultClass.isAssignableFrom(BigDecimal.class)) {
            final Object obj = new BigDecimal(res);
            return obj;
        }
        throw new IllegalStateException("Wrong value type!");
    }
}
