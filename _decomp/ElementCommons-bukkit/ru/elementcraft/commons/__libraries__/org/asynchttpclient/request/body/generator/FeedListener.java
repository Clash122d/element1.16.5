// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.generator;

public interface FeedListener
{
    void onContentAdded();
    
    void onError(final Throwable p0);
}
