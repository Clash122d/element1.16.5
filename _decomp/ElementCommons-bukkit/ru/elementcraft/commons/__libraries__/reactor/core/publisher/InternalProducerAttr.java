// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import ru.elementcraft.commons.__libraries__.reactor.core.Scannable;

class InternalProducerAttr extends Scannable.Attr<Boolean>
{
    static final InternalProducerAttr INSTANCE;
    
    private InternalProducerAttr(final Boolean defaultValue) {
        super(defaultValue);
    }
    
    static {
        INSTANCE = new InternalProducerAttr(true);
    }
}
