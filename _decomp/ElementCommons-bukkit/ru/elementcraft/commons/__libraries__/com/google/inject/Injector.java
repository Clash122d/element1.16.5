// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InjectionPoint;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.Element;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.TypeConverterBinding;
import java.util.Set;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;

public interface Injector
{
    void injectMembers(final Object instance);
    
     <T> MembersInjector<T> getMembersInjector(final TypeLiteral<T> typeLiteral);
    
     <T> MembersInjector<T> getMembersInjector(final Class<T> type);
    
    Map<Key<?>, Binding<?>> getBindings();
    
    Map<Key<?>, Binding<?>> getAllBindings();
    
     <T> Binding<T> getBinding(final Key<T> key);
    
     <T> Binding<T> getBinding(final Class<T> type);
    
     <T> Binding<T> getExistingBinding(final Key<T> key);
    
     <T> List<Binding<T>> findBindingsByType(final TypeLiteral<T> type);
    
     <T> Provider<T> getProvider(final Key<T> key);
    
     <T> Provider<T> getProvider(final Class<T> type);
    
     <T> T getInstance(final Key<T> key);
    
     <T> T getInstance(final Class<T> type);
    
    Injector getParent();
    
    Injector createChildInjector(final Iterable<? extends Module> modules);
    
    Injector createChildInjector(final Module... modules);
    
    Map<Class<? extends Annotation>, Scope> getScopeBindings();
    
    Set<TypeConverterBinding> getTypeConverterBindings();
    
    List<Element> getElements();
    
    Map<TypeLiteral<?>, List<InjectionPoint>> getAllMembersInjectorInjectionPoints();
}
