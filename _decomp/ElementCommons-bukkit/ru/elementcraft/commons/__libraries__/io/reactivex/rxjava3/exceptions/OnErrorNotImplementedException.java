// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public final class OnErrorNotImplementedException extends RuntimeException
{
    private static final long serialVersionUID = -6298857009889503852L;
    
    public OnErrorNotImplementedException(final String message, @NonNull final Throwable e) {
        super(message, (e != null) ? e : new NullPointerException());
    }
    
    public OnErrorNotImplementedException(@NonNull final Throwable e) {
        this("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + e, e);
    }
}
