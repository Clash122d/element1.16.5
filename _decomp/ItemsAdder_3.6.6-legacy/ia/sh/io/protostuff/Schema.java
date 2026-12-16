// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

public interface Schema<T>
{
    String getFieldName(final int p0);
    
    int getFieldNumber(final String p0);
    
    boolean isInitialized(final T p0);
    
    T newMessage();
    
    String messageName();
    
    String messageFullName();
    
    Class<? super T> typeClass();
    
    void mergeFrom(final Input p0, final T p1);
    
    void writeTo(final Output p0, final T p1);
}
