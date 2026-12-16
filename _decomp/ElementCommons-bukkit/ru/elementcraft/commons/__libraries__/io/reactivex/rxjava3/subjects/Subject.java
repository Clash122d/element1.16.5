// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subjects;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.CheckReturnValue;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public abstract class Subject<T> extends Observable<T> implements Observer<T>
{
    @CheckReturnValue
    public abstract boolean hasObservers();
    
    @CheckReturnValue
    public abstract boolean hasThrowable();
    
    @CheckReturnValue
    public abstract boolean hasComplete();
    
    @CheckReturnValue
    @Nullable
    public abstract Throwable getThrowable();
    
    @CheckReturnValue
    @NonNull
    public final Subject<T> toSerialized() {
        if (this instanceof SerializedSubject) {
            return this;
        }
        return new SerializedSubject<T>(this);
    }
}
