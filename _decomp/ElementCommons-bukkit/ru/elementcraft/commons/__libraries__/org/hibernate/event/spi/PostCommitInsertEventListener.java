// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public interface PostCommitInsertEventListener extends PostInsertEventListener
{
    void onPostInsertCommitFailed(final PostInsertEvent p0);
}
