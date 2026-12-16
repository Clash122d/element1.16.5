// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.io;

import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.KryoException;

public class KryoBufferUnderflowException extends KryoException
{
    public KryoBufferUnderflowException() {
    }
    
    public KryoBufferUnderflowException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public KryoBufferUnderflowException(final String message) {
        super(message);
    }
    
    public KryoBufferUnderflowException(final Throwable cause) {
        super(cause);
    }
}
