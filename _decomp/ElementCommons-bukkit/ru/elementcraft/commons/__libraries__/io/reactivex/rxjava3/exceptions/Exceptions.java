// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public final class Exceptions
{
    private Exceptions() {
        throw new IllegalStateException("No instances!");
    }
    
    @NonNull
    public static RuntimeException propagate(@NonNull final Throwable t) {
        throw ExceptionHelper.wrapOrThrow(t);
    }
    
    public static void throwIfFatal(@NonNull final Throwable t) {
        if (t instanceof VirtualMachineError) {
            throw (VirtualMachineError)t;
        }
        if (t instanceof ThreadDeath) {
            throw (ThreadDeath)t;
        }
        if (t instanceof LinkageError) {
            throw (LinkageError)t;
        }
    }
}
