// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation.injector;

import ru.elementcraft.commons.__libraries__.litecommands.contextual.Contextual;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.TypeBind;
import ru.elementcraft.commons.__libraries__.panda_std.function.ThrowingFunction;
import ru.elementcraft.commons.__libraries__.litecommands.handle.LiteException;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.litecommands.injector.bind.AnnotationBind;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import java.lang.reflect.Parameter;

class InjectorContextProcessor<SENDER>
{
    private final LiteInjectorSettings<SENDER> settings;
    
    InjectorContextProcessor(final LiteInjectorSettings<SENDER> settings) {
        this.settings = settings;
    }
    
    Option<?> extract(final Parameter parameter, final Invocation<SENDER> invocation) {
        final Class<?> typeOfParameter = parameter.getType();
        for (final Annotation annotation : parameter.getAnnotations()) {
            final Option<AnnotationBind<?, SENDER, ?>> annotationBind = this.settings.getAnnotationBind(annotation.annotationType(), parameter.getType());
            if (!annotationBind.isEmpty()) {
                return Option.of(this.handleExtract(annotationBind.get(), invocation, parameter, annotation));
            }
        }
        return this.settings.getContextualBind(typeOfParameter).map(contextual -> contextual.extract(invocation.handle(), invocation)).map(result -> result.orThrow(LiteException::new)).orElse(() -> this.extract(parameter));
    }
    
    private <TYPE, ANNOTATION extends Annotation> Object handleExtract(final AnnotationBind<TYPE, SENDER, ANNOTATION> annotationBind, final Invocation<SENDER> invocation, final Parameter parameter, final Annotation annotation) {
        return annotationBind.extract(invocation, parameter, (ANNOTATION)annotation);
    }
    
    Option<Object> extract(final Parameter parameter) {
        final Class<?> type = parameter.getType();
        return this.settings.getTypeBind(type).map(typeBind -> typeBind.extract(parameter));
    }
    
    LiteInjectorSettings<SENDER> settings() {
        return this.settings;
    }
}
