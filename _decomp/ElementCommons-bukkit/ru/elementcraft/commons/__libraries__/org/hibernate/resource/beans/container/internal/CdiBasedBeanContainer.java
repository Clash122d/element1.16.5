// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.internal;

import jakarta.enterprise.inject.spi.BeanManager;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.container.spi.BeanContainer;

public interface CdiBasedBeanContainer extends BeanContainer
{
    BeanManager getUsableBeanManager();
}
