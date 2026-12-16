// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.handlers.instantiation;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import net.skinsrestorer.shadow.injector.context.ResolutionType;
import net.skinsrestorer.shadow.injector.context.StandardResolutionType;
import net.skinsrestorer.shadow.injector.utils.ReflectionUtils;
import java.util.Arrays;
import net.skinsrestorer.shadow.injector.utils.InjectorUtils;
import java.util.Collection;
import java.util.ArrayList;
import net.skinsrestorer.shadow.injector.context.ObjectIdentifier;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.List;
import java.lang.reflect.Constructor;

public class StandardInjection<T> implements Resolution<T>
{
    private final Constructor<T> constructor;
    private final List<Field> fields;
    private SoftReference<List<ObjectIdentifier>> dependencies;
    
    public StandardInjection(final Constructor<T> constructor, final List<Field> fields) {
        this.constructor = constructor;
        this.fields = fields;
    }
    
    @Override
    public List<ObjectIdentifier> getDependencies() {
        List<ObjectIdentifier> depList = (this.dependencies == null) ? null : this.dependencies.get();
        if (depList == null) {
            final List<ObjectIdentifier> constructorDeps = this.buildConstructorDependencies();
            final List<ObjectIdentifier> fieldDeps = this.buildFieldDependencies();
            depList = new ArrayList<ObjectIdentifier>(constructorDeps.size() + fieldDeps.size());
            depList.addAll(constructorDeps);
            depList.addAll(fieldDeps);
            this.dependencies = new SoftReference<List<ObjectIdentifier>>(depList);
        }
        return depList;
    }
    
    @Override
    public T instantiateWith(final Object... values) {
        InjectorUtils.checkArgument(values.length == this.constructor.getParameterTypes().length + this.fields.size(), "Number of values does not correspond to the expected number");
        final int constructorParams = this.constructor.getParameterTypes().length;
        final List<Object> constructorValues = Arrays.asList(values).subList(0, constructorParams);
        final T instance = ReflectionUtils.newInstance(this.constructor, constructorValues.toArray());
        for (int i = 0; i < this.fields.size(); ++i) {
            ReflectionUtils.setField(this.fields.get(i), instance, values[i + constructorParams]);
        }
        return instance;
    }
    
    @Override
    public boolean isInstantiation() {
        return true;
    }
    
    private List<ObjectIdentifier> buildConstructorDependencies() {
        final Type[] parameters = this.constructor.getGenericParameterTypes();
        final Annotation[][] annotations = this.constructor.getParameterAnnotations();
        final List<ObjectIdentifier> dependencies = new ArrayList<ObjectIdentifier>(parameters.length);
        for (int i = 0; i < parameters.length; ++i) {
            dependencies.add(new ObjectIdentifier(StandardResolutionType.SINGLETON, parameters[i], annotations[i]));
        }
        return dependencies;
    }
    
    private List<ObjectIdentifier> buildFieldDependencies() {
        return this.fields.stream().map(f -> new ObjectIdentifier(StandardResolutionType.SINGLETON, f.getGenericType(), f.getAnnotations())).collect((Collector<? super Object, ?, List<ObjectIdentifier>>)Collectors.toList());
    }
}
