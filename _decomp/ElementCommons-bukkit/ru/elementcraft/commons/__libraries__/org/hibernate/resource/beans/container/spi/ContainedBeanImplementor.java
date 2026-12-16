// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi;

public interface ContainedBeanImplementor<B> extends ContainedBean<B>
{
    void initialize();
    
    void release();
}
