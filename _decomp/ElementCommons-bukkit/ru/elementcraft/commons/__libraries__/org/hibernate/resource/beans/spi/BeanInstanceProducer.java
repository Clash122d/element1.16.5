// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi;

public interface BeanInstanceProducer
{
     <B> B produceBeanInstance(final Class<B> p0);
    
     <B> B produceBeanInstance(final String p0, final Class<B> p1);
}
