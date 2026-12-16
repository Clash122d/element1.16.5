// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.FieldElement;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.Field;

public class BigRealField implements Field<BigReal>, Serializable
{
    private static final long serialVersionUID = 4756431066541037559L;
    
    private BigRealField() {
    }
    
    public static BigRealField getInstance() {
        return LazyHolder.INSTANCE;
    }
    
    public BigReal getOne() {
        return BigReal.ONE;
    }
    
    public BigReal getZero() {
        return BigReal.ZERO;
    }
    
    public Class<? extends FieldElement<BigReal>> getRuntimeClass() {
        return BigReal.class;
    }
    
    private Object readResolve() {
        return LazyHolder.INSTANCE;
    }
    
    private static class LazyHolder
    {
        private static final BigRealField INSTANCE;
        
        static {
            INSTANCE = new BigRealField(null);
        }
    }
}
