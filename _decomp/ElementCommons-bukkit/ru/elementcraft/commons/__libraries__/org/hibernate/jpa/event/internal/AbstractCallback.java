// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.CallbackType;
import ru.elementcraft.commons.__libraries__.org.hibernate.jpa.event.spi.Callback;

abstract class AbstractCallback implements Callback
{
    private final CallbackType callbackType;
    
    AbstractCallback(final CallbackType callbackType) {
        this.callbackType = callbackType;
    }
    
    @Override
    public CallbackType getCallbackType() {
        return this.callbackType;
    }
}
