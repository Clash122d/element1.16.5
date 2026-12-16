// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public interface PostCommitUpdateEventListener extends PostUpdateEventListener
{
    void onPostUpdateCommitFailed(final PostUpdateEvent p0);
}
