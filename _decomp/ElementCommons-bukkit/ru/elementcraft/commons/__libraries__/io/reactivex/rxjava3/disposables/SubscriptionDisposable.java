// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Subscription;

final class SubscriptionDisposable extends ReferenceDisposable<Subscription>
{
    private static final long serialVersionUID = -707001650852963139L;
    
    SubscriptionDisposable(final Subscription value) {
        super(value);
    }
    
    @Override
    protected void onDisposed(@NonNull final Subscription value) {
        value.cancel();
    }
}
