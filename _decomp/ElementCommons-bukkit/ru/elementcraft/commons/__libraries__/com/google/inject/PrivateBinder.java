// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

import ru.elementcraft.commons.__libraries__.com.google.inject.binder.AnnotatedElementBuilder;

public interface PrivateBinder extends Binder
{
    void expose(final Key<?> key);
    
    AnnotatedElementBuilder expose(final Class<?> type);
    
    AnnotatedElementBuilder expose(final TypeLiteral<?> type);
    
    PrivateBinder withSource(final Object source);
    
    PrivateBinder skipSources(final Class<?>... classesToSkip);
}
