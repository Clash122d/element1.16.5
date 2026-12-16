// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;

public class KryoBufferOverflowException extends KryoException
{
    public KryoBufferOverflowException() {
    }
    
    public KryoBufferOverflowException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public KryoBufferOverflowException(final String message) {
        super(message);
    }
    
    public KryoBufferOverflowException(final Throwable cause) {
        super(cause);
    }
}
