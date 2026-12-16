// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.dependency;

import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import net.skinsrestorer.shadow.injector.utils.InjectorUtils;
import java.util.Iterator;
import net.skinsrestorer.shadow.injector.handlers.instantiation.SimpleResolution;
import java.lang.annotation.Annotation;
import net.skinsrestorer.shadow.injector.handlers.instantiation.Resolution;
import net.skinsrestorer.shadow.injector.context.ResolutionContext;
import java.util.HashMap;
import java.util.Map;
import net.skinsrestorer.shadow.injector.handlers.Handler;

public class SavedAnnotationsHandler implements Handler
{
    private Map<Class<?>, Object> storedValues;
    
    public SavedAnnotationsHandler() {
        this.storedValues = new HashMap<Class<?>, Object>();
    }
    
    @Override
    public Resolution<?> resolve(final ResolutionContext context) {
        for (final Annotation annotation : context.getIdentifier().getAnnotations()) {
            final Object o;
            if ((o = this.storedValues.get(annotation.annotationType())) != null) {
                return new SimpleResolution<Object>(o);
            }
        }
        return null;
    }
    
    @Override
    public void onAnnotation(final Class<? extends Annotation> annotation, final Object object) {
        InjectorUtils.checkNotNull(object, "Object may not be null");
        if (this.storedValues.containsKey(annotation)) {
            throw new InjectorException("Value already registered for @" + annotation.getSimpleName());
        }
        this.storedValues.put(annotation, object);
    }
}
