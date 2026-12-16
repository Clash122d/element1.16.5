// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.data;

import java.util.stream.Stream;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import ru.cwcode.tkach.minedi.annotation.Required;
import ru.cwcode.tkach.minedi.annotation.Scope;
import ru.cwcode.tkach.minedi.utils.ReflectionUtils;
import java.util.List;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.lang.annotation.Annotation;
import java.util.Set;
import ru.cwcode.tkach.minedi.DiContainer;

public class BeanData
{
    private final DiContainer diContainer;
    private final Class<?> clazz;
    private final Set<Annotation> annotations;
    private final HashMap<Field, Object> beanFields;
    String scope;
    private List<BeanDependency> dependencies;
    
    public BeanData(final Class<?> clazz, final DiContainer diContainer) {
        this.beanFields = new HashMap<Field, Object>();
        this.dependencies = List.of();
        this.diContainer = diContainer;
        this.clazz = clazz;
        this.annotations = ReflectionUtils.getAnnotations(clazz);
        final Scope scopeAnnotation = clazz.getAnnotation(Scope.class);
        this.scope = ((scopeAnnotation == null) ? "singleton" : scopeAnnotation.value());
    }
    
    public boolean isAnnotationPresent(final Class<? extends Annotation> annotation) {
        return this.annotations.stream().anyMatch(x -> x.annotationType().equals(annotation));
    }
    
    public void searchForDependencies() {
        this.diContainer.getApplication().getLogger().info("Searching for dependencies of " + String.valueOf(this.clazz));
        if (this.clazz.isInterface()) {
            this.dependencies = List.of();
            return;
        }
        final Set<BeanDependency> fieldDependencies = new HashSet<BeanDependency>((Collection<? extends BeanDependency>)ReflectionUtils.getFields(this.clazz).stream().filter(x -> this.diContainer.isBean(x.getType())).map(x -> new BeanDependency(x.getType(), x.isAnnotationPresent(Required.class))).toList());
        if (this.clazz.getDeclaredConstructors().length == 1) {
            final Stream<Class<?>> stream = Arrays.stream(this.clazz.getDeclaredConstructors()[0].getParameterTypes());
            final DiContainer diContainer = this.diContainer;
            Objects.requireNonNull(diContainer);
            final List<BeanDependency> constructorDependencies = stream.filter(diContainer::isBean).map(x -> new BeanDependency(x, true)).toList();
            fieldDependencies.addAll(constructorDependencies);
        }
        this.dependencies = new ArrayList<BeanDependency>(fieldDependencies);
    }
    
    public DiContainer getDiContainer() {
        return this.diContainer;
    }
    
    public Class<?> getClazz() {
        return this.clazz;
    }
    
    public Set<Annotation> getAnnotations() {
        return this.annotations;
    }
    
    public HashMap<Field, Object> getBeanFields() {
        return this.beanFields;
    }
    
    public String getScope() {
        return this.scope;
    }
    
    public List<BeanDependency> getDependencies() {
        return this.dependencies;
    }
    
    public void setDependencies(final List<BeanDependency> dependencies) {
        this.dependencies = dependencies;
    }
}
