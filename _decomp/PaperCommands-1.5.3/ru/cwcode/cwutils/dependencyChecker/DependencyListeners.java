// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dependencyChecker;

import java.util.ArrayList;
import java.util.List;

public class DependencyListeners
{
    List<DependencyListener> listeners;
    
    public DependencyListeners() {
        this.listeners = new ArrayList<DependencyListener>();
    }
    
    public void addDependencyListener(final DependencyListener listener) {
        this.listeners.add(listener);
    }
    
    public void handleAdapter(final Class<?> adapterClass, final Object adapter) {
        this.listeners.forEach(x -> x.handleAdapter(adapterClass, adapter));
    }
}
