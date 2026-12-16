// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.injector;

import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.AnnotationBind;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.TypeBind;
import java.util.function.Supplier;

public interface InjectorSettings<CONTEXT>
{
     <T> InjectorSettings<CONTEXT> typeBind(final Class<T> p0, final Supplier<T> p1);
    
    InjectorSettings<CONTEXT> typeUnsafeBind(final Class<?> p0, final TypeBind<?> p1);
    
     <T> InjectorSettings<CONTEXT> typeBind(final Class<T> p0, final TypeBind<T> p1);
    
     <T, A extends Annotation> InjectorSettings<CONTEXT> annotationBind(final Class<T> p0, final Class<A> p1, final AnnotationBind<T, CONTEXT, A> p2);
    
     <T> InjectorSettings<CONTEXT> contextualBind(final Class<T> p0, final Contextual<CONTEXT, T> p1);
    
    Injector<CONTEXT> create();
}
