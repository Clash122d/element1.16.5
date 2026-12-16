// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public interface ServiceInitiator<R extends Service>
{
    Class<R> getServiceInitiated();
}
