// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactoryObserver;

public class SessionFactoryObserverChain implements SessionFactoryObserver
{
    private List<SessionFactoryObserver> observers;
    
    public void addObserver(final SessionFactoryObserver observer) {
        if (this.observers == null) {
            this.observers = new ArrayList<SessionFactoryObserver>();
        }
        this.observers.add(observer);
    }
    
    @Override
    public void sessionFactoryCreated(final SessionFactory factory) {
        if (this.observers == null) {
            return;
        }
        for (final SessionFactoryObserver observer : this.observers) {
            observer.sessionFactoryCreated(factory);
        }
    }
    
    @Override
    public void sessionFactoryClosing(final SessionFactory factory) {
        if (this.observers == null) {
            return;
        }
        final int size = this.observers.size();
        for (int index = size - 1; index >= 0; --index) {
            this.observers.get(index).sessionFactoryClosing(factory);
        }
    }
    
    @Override
    public void sessionFactoryClosed(final SessionFactory factory) {
        if (this.observers == null) {
            return;
        }
        final int size = this.observers.size();
        for (int index = size - 1; index >= 0; --index) {
            this.observers.get(index).sessionFactoryClosed(factory);
        }
    }
}
