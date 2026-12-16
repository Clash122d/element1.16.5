// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.inject.Binder;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import java.util.List;
import com.sekwah.advancedportals.shadowed.inject.Binding;
import com.sekwah.advancedportals.shadowed.inject.matcher.Matcher;

public final class ProvisionListenerBinding implements Element
{
    private final Object source;
    private final Matcher<? super Binding<?>> bindingMatcher;
    private final List<ProvisionListener> listeners;
    
    ProvisionListenerBinding(final Object source, final Matcher<? super Binding<?>> bindingMatcher, final ProvisionListener[] listeners) {
        this.source = source;
        this.bindingMatcher = bindingMatcher;
        this.listeners = ImmutableList.copyOf(listeners);
    }
    
    public List<ProvisionListener> getListeners() {
        return this.listeners;
    }
    
    public Matcher<? super Binding<?>> getBindingMatcher() {
        return this.bindingMatcher;
    }
    
    @Override
    public Object getSource() {
        return this.source;
    }
    
    @Override
    public <R> R acceptVisitor(final ElementVisitor<R> visitor) {
        return visitor.visit(this);
    }
    
    @Override
    public void applyTo(final Binder binder) {
        binder.withSource(this.getSource()).bindListener(this.bindingMatcher, (ProvisionListener[])this.listeners.toArray(new ProvisionListener[this.listeners.size()]));
    }
}
