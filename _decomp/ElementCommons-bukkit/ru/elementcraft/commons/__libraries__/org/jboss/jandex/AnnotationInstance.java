// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Comparator;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Annotation;

public final class AnnotationInstance
{
    static final NameComparator NAME_COMPARATOR;
    static final AnnotationInstance[] EMPTY_ARRAY;
    private final DotName name;
    private final AnnotationTarget target;
    private final AnnotationValue[] values;
    private final boolean runtimeVisible;
    
    private AnnotationInstance(final DotName name, final AnnotationTarget target, final AnnotationValue[] values, final boolean runtimeVisible) {
        this.name = name;
        this.target = target;
        this.values = ((values != null && values.length > 0) ? values : AnnotationValue.EMPTY_ARRAY);
        this.runtimeVisible = runtimeVisible;
    }
    
    static AnnotationInstance create(final AnnotationInstance instance, final AnnotationTarget target) {
        return new AnnotationInstance(instance.name, target, instance.values, instance.runtimeVisible);
    }
    
    public static AnnotationInstanceBuilder builder(final Class<? extends Annotation> annotationType) {
        if (annotationType == null) {
            throw new IllegalArgumentException("Annotation type can't be null");
        }
        final DotName name = DotName.createSimple(annotationType.getName());
        final boolean visible = annotationType.isAnnotationPresent(Retention.class) && annotationType.getAnnotation(Retention.class).value() == RetentionPolicy.RUNTIME;
        return new AnnotationInstanceBuilder(name, visible);
    }
    
    public static AnnotationInstanceBuilder builder(final ClassInfo annotationType) {
        if (annotationType == null) {
            throw new IllegalArgumentException("Annotation type can't be null");
        }
        final DotName name = annotationType.name();
        final boolean visible = annotationType.hasDeclaredAnnotation(DotName.RETENTION_NAME) && annotationType.declaredAnnotation(DotName.RETENTION_NAME).value().asString().equals("RUNTIME");
        return new AnnotationInstanceBuilder(name, visible);
    }
    
    public static AnnotationInstanceBuilder builder(final DotName annotationType) {
        return builder(annotationType, true);
    }
    
    public static AnnotationInstanceBuilder builder(final DotName annotationType, final boolean runtimeVisible) {
        if (annotationType == null) {
            throw new IllegalArgumentException("Annotation type can't be null");
        }
        return new AnnotationInstanceBuilder(annotationType, runtimeVisible);
    }
    
    public static AnnotationInstance create(final DotName name, final AnnotationTarget target, final AnnotationValue[] values) {
        return create(name, true, target, values);
    }
    
    public static AnnotationInstance create(final DotName name, final boolean visible, final AnnotationTarget target, AnnotationValue[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Name can't be null");
        }
        if (values == null) {
            throw new IllegalArgumentException("Values can't be null");
        }
        values = values.clone();
        Arrays.sort(values, new Comparator<AnnotationValue>() {
            @Override
            public int compare(final AnnotationValue o1, final AnnotationValue o2) {
                return o1.name().compareTo(o2.name());
            }
        });
        return new AnnotationInstance(name, target, values, visible);
    }
    
    public static AnnotationInstance create(final DotName name, final AnnotationTarget target, final List<AnnotationValue> values) {
        return create(name, true, target, values);
    }
    
    public static AnnotationInstance create(final DotName name, final boolean visible, final AnnotationTarget target, final List<AnnotationValue> values) {
        if (name == null) {
            throw new IllegalArgumentException("Name can't be null");
        }
        if (values == null) {
            throw new IllegalArgumentException("Values can't be null");
        }
        return create(name, visible, target, values.toArray(AnnotationValue.EMPTY_ARRAY));
    }
    
    static AnnotationInstance binarySearch(final AnnotationInstance[] annotations, final DotName name) {
        final AnnotationInstance key = new AnnotationInstance(name, null, null, false);
        final int i = Arrays.binarySearch(annotations, key, AnnotationInstance.NAME_COMPARATOR);
        return (i >= 0) ? annotations[i] : null;
    }
    
    public DotName name() {
        return this.name;
    }
    
    public AnnotationTarget target() {
        return this.target;
    }
    
    public AnnotationValue value(final String name) {
        final int result = Arrays.binarySearch(this.values, name, new Comparator<Object>() {
            @Override
            public int compare(final Object o1, final Object o2) {
                return ((AnnotationValue)o1).name().compareTo(name);
            }
        });
        return (result >= 0) ? this.values[result] : null;
    }
    
    public AnnotationValue value() {
        return this.value("value");
    }
    
    public AnnotationValue valueWithDefault(final IndexView index, final String name) {
        final ClassInfo definition = index.getClassByName(this.name);
        if (definition == null) {
            throw new IllegalArgumentException("Index did not contain annotation definition: " + this.name);
        }
        final AnnotationValue result = this.value(name);
        if (result != null) {
            return result;
        }
        final MethodInfo method = definition.method(name, new Type[0]);
        return (method == null) ? null : method.defaultValue();
    }
    
    public AnnotationValue valueWithDefault(final IndexView index) {
        return this.valueWithDefault(index, "value");
    }
    
    public List<AnnotationValue> valuesWithDefaults(final IndexView index) {
        final ClassInfo definition = index.getClassByName(this.name);
        if (definition == null) {
            throw new IllegalArgumentException("Index did not contain annotation definition: " + this.name);
        }
        final List<MethodInfo> methods = definition.methods();
        final ArrayList<AnnotationValue> result = new ArrayList<AnnotationValue>(methods.size());
        for (final MethodInfo method : methods) {
            AnnotationValue value = this.value(method.name());
            if (value == null) {
                value = method.defaultValue();
            }
            if (value != null) {
                result.add(value);
            }
        }
        return Collections.unmodifiableList((List<? extends AnnotationValue>)result);
    }
    
    public List<AnnotationValue> values() {
        return new ImmutableArrayList<AnnotationValue>(this.values);
    }
    
    AnnotationValue[] valueArray() {
        return this.values;
    }
    
    public boolean runtimeVisible() {
        return this.runtimeVisible;
    }
    
    public String toString(final boolean simple) {
        final StringBuilder builder = new StringBuilder("@").append(simple ? this.name.local() : this.name);
        if (simple && this.values.length == 1 && this.values[0].name().equals("value")) {
            builder.append("(");
            builder.append(this.values[0].toString(false));
            builder.append(')');
        }
        else if (this.values.length > 0) {
            builder.append("(");
            for (int i = 0; i < this.values.length; ++i) {
                builder.append(this.values[i]);
                if (i < this.values.length - 1) {
                    builder.append(",");
                }
            }
            builder.append(')');
        }
        return builder.toString();
    }
    
    @Override
    public String toString() {
        return this.toString(true);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AnnotationInstance instance = (AnnotationInstance)o;
        return this.target == instance.target && this.name.equals(instance.name) && Arrays.equals(this.values, instance.values);
    }
    
    @Override
    public int hashCode() {
        int result = this.name.hashCode();
        result = 31 * result + Arrays.hashCode(this.values);
        if (this.target != null) {
            switch (this.target.kind()) {
                case CLASS: {
                    result = 31 * result + this.target.asClass().name().hashCode();
                    break;
                }
                case METHOD: {
                    result = 31 * result + this.target.asMethod().declaringClass().name().hashCode();
                    result = 31 * result + this.target.asMethod().name().hashCode();
                    break;
                }
                case FIELD: {
                    result = 31 * result + this.target.asField().declaringClass().name().hashCode();
                    result = 31 * result + this.target.asField().name().hashCode();
                    break;
                }
                case METHOD_PARAMETER: {
                    result = 31 * result + this.target.asMethodParameter().method().declaringClass().name().hashCode();
                    result = 31 * result + this.target.asMethodParameter().method().name().hashCode();
                    result = 31 * result + this.target.asMethodParameter().position();
                    break;
                }
                case RECORD_COMPONENT: {
                    result = 31 * result + this.target.asRecordComponent().declaringClass().name().hashCode();
                    result = 31 * result + this.target.asRecordComponent().name().hashCode();
                    break;
                }
                case TYPE: {
                    if (this.target.asType().target() != null) {
                        result = 31 * result + this.target.asType().target().name().hashCode();
                        break;
                    }
                    break;
                }
            }
        }
        return result;
    }
    
    public boolean equivalentTo(final AnnotationInstance other) {
        return this == other || (other != null && this.name.equals(other.name) && Arrays.equals(this.values, other.values));
    }
    
    public int equivalenceHashCode() {
        int result = this.name.hashCode();
        result = 31 * result + Arrays.hashCode(this.values);
        return result;
    }
    
    public AnnotationInstanceEquivalenceProxy createEquivalenceProxy() {
        return new AnnotationInstanceEquivalenceProxy(this);
    }
    
    static {
        NAME_COMPARATOR = new NameComparator();
        EMPTY_ARRAY = new AnnotationInstance[0];
    }
    
    static class NameComparator implements Comparator<AnnotationInstance>
    {
        @Override
        public int compare(final AnnotationInstance instance1, final AnnotationInstance instance2) {
            return instance1.name().compareTo(instance2.name());
        }
    }
}
