// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public interface PostDeleteEventListener extends PostActionEventListener
{
    void onPostDelete(final PostDeleteEvent p0);
}
