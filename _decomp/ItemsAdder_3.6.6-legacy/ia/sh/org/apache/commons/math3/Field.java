// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3;

public interface Field<T>
{
    T getZero();
    
    T getOne();
    
    Class<? extends FieldElement<T>> getRuntimeClass();
}
