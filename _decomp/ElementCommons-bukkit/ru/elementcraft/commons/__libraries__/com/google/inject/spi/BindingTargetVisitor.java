// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

public interface BindingTargetVisitor<T, V>
{
    V visit(final InstanceBinding<? extends T> binding);
    
    V visit(final ProviderInstanceBinding<? extends T> binding);
    
    V visit(final ProviderKeyBinding<? extends T> binding);
    
    V visit(final LinkedKeyBinding<? extends T> binding);
    
    V visit(final ExposedBinding<? extends T> binding);
    
    V visit(final UntargettedBinding<? extends T> binding);
    
    V visit(final ConstructorBinding<? extends T> binding);
    
    V visit(final ConvertedConstantBinding<? extends T> binding);
    
    V visit(final ProviderBinding<? extends T> binding);
}
