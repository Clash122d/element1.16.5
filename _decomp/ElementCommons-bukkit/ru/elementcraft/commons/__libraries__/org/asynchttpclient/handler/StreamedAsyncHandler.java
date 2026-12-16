// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.handler;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;

public interface StreamedAsyncHandler<T> extends AsyncHandler<T>
{
    State onStream(final Publisher<HttpResponseBodyPart> p0);
}
