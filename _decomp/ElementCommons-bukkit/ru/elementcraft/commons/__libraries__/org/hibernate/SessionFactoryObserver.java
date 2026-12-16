// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate;

import java.io.Serializable;

public interface SessionFactoryObserver extends Serializable
{
    default void sessionFactoryCreated(final SessionFactory factory) {
    }
    
    default void sessionFactoryClosing(final SessionFactory factory) {
    }
    
    default void sessionFactoryClosed(final SessionFactory factory) {
    }
}
