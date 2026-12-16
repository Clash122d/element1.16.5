// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi;

import java.io.Serializable;

public interface Callback extends Serializable
{
    CallbackType getCallbackType();
    
    boolean performCallback(final Object p0);
}
