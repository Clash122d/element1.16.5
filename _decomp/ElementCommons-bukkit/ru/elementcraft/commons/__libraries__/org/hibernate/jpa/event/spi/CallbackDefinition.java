// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import java.io.Serializable;

public interface CallbackDefinition extends Serializable
{
    Callback createCallback(final ManagedBeanRegistry p0);
}
