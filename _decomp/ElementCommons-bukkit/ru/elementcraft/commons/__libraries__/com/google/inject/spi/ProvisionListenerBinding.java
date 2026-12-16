// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Binder;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.inject.matcher.Matcher;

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
