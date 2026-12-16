// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public interface PostCommitDeleteEventListener extends PostDeleteEventListener
{
    void onPostDeleteCommitFailed(final PostDeleteEvent p0);
}
