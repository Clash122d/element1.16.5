// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.List;

class ProcessedBindingData
{
    private final List<CreationListener> creationListeners;
    private final List<Runnable> uninitializedBindings;
    private final List<Runnable> delayedUninitializedBindings;
    
    ProcessedBindingData() {
        this.creationListeners = (List<CreationListener>)Lists.newArrayList();
        this.uninitializedBindings = (List<Runnable>)Lists.newArrayList();
        this.delayedUninitializedBindings = (List<Runnable>)Lists.newArrayList();
    }
    
    void addCreationListener(final CreationListener listener) {
        this.creationListeners.add(listener);
    }
    
    void addUninitializedBinding(final Runnable runnable) {
        this.uninitializedBindings.add(runnable);
    }
    
    void addDelayedUninitializedBinding(final Runnable runnable) {
        this.delayedUninitializedBindings.add(runnable);
    }
    
    void initializeBindings() {
        for (final Runnable initializer : this.uninitializedBindings) {
            initializer.run();
        }
    }
    
    void runCreationListeners(final Errors errors) {
        for (final CreationListener creationListener : this.creationListeners) {
            creationListener.notify(errors);
        }
    }
    
    void initializeDelayedBindings() {
        for (final Runnable initializer : this.delayedUninitializedBindings) {
            initializer.run();
        }
    }
}
