// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.function.Consumer;
import java.util.Iterator;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Set;
import java.util.List;

public final class AnnotationInstanceBuilder
{
    private static final String VALUE = "value";
    private final DotName annotationType;
    private final boolean runtimeVisible;
    private final List<AnnotationValue> values;
    private final Set<String> alreadyAdded;
    
    AnnotationInstanceBuilder(final DotName annotationType, final boolean runtimeVisible) {
        this.values = new ArrayList<AnnotationValue>();
        this.alreadyAdded = new HashSet<String>();
        this.annotationType = annotationType;
        this.runtimeVisible = runtimeVisible;
    }
    
    public AnnotationInstanceBuilder add(final AnnotationValue value) {
        if (!this.alreadyAdded.add(value.name())) {
            throw new IllegalArgumentException("Annotation member '" + value.name() + "' already added");
        }
        this.values.add(value);
        return this;
    }
    
    public AnnotationInstanceBuilder addAll(final List<AnnotationValue> values) {
        for (final AnnotationValue value : values) {
            this.add(value);
        }
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final boolean value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createBooleanValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final boolean[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createBooleanValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final byte value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createByteValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final byte[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createByteValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final short value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createShortValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final short[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createShortValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final int value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createIntegerValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final int[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createIntegerValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final long value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createLongValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final long[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createLongValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final float value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createFloatValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final float[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createFloatValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final double value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createDoubleValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final double[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createDoubleValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final char value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createCharacterValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final char[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createCharacterValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final String value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createStringValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final String[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createStringValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final Enum<?> value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final DotName enumTypeName = DotName.createSimple(value.getDeclaringClass().getName());
        final String enumValue = value.name();
        this.values.add(AnnotationValue.createEnumValue(name, enumTypeName, enumValue));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final Enum<?>[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            final DotName enumTypeName = DotName.createSimple(values[i].getDeclaringClass().getName());
            final String enumValue = values[i].name();
            array[i] = AnnotationValue.createEnumValue(name, enumTypeName, enumValue);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final Class<? extends Enum<?>> enumType, final String enumValue) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final DotName enumTypeName = DotName.createSimple(enumType.getName());
        this.values.add(AnnotationValue.createEnumValue(name, enumTypeName, enumValue));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final Class<? extends Enum<?>> enumType, final String[] enumValues) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[enumValues.length];
        final DotName enumTypeName = DotName.createSimple(enumType.getName());
        for (int i = 0; i < enumValues.length; ++i) {
            array[i] = AnnotationValue.createEnumValue(name, enumTypeName, enumValues[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final ClassInfo enumType, final String enumValue) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final DotName enumTypeName = enumType.name();
        this.values.add(AnnotationValue.createEnumValue(name, enumTypeName, enumValue));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final ClassInfo enumType, final String[] enumValues) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[enumValues.length];
        final DotName enumTypeName = enumType.name();
        for (int i = 0; i < enumValues.length; ++i) {
            array[i] = AnnotationValue.createEnumValue(name, enumTypeName, enumValues[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final Class<?> value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final Type clazz = Type.create(value);
        this.values.add(AnnotationValue.createClassValue(name, clazz));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final Class<?>[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            final Type clazz = Type.create(values[i]);
            array[i] = AnnotationValue.createClassValue(name, clazz);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final ClassInfo value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final DotName className = value.name();
        final Type jandexClass = Type.create(className, Type.Kind.CLASS);
        this.values.add(AnnotationValue.createClassValue(name, jandexClass));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final ClassInfo[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            final DotName className = values[i].name();
            final Type jandexClass = Type.create(className, Type.Kind.CLASS);
            array[i] = AnnotationValue.createClassValue(name, jandexClass);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    private void validateType(final Type type) {
        final Type.Kind kind = type.kind();
        if (kind == Type.Kind.VOID || kind == Type.Kind.PRIMITIVE || kind == Type.Kind.CLASS) {
            return;
        }
        if (kind == Type.Kind.ARRAY) {
            final Type.Kind element = type.asArrayType().elementType().kind();
            if (element == Type.Kind.PRIMITIVE || element == Type.Kind.CLASS) {
                return;
            }
        }
        throw new IllegalArgumentException("Type can't be present in annotation: " + type);
    }
    
    public AnnotationInstanceBuilder add(final String name, final Type value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.validateType(value);
        this.values.add(AnnotationValue.createClassValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final Type[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            this.validateType(values[i]);
            array[i] = AnnotationValue.createClassValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final AnnotationInstance value) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        this.values.add(AnnotationValue.createNestedAnnotationValue(name, value));
        return this;
    }
    
    public AnnotationInstanceBuilder add(final String name, final AnnotationInstance[] values) {
        if (name == null) {
            throw new IllegalArgumentException("Annotation member name must be set");
        }
        if (!this.alreadyAdded.add(name)) {
            throw new IllegalArgumentException("Annotation member '" + name + "' already added");
        }
        final AnnotationValue[] array = new AnnotationValue[values.length];
        for (int i = 0; i < values.length; ++i) {
            array[i] = AnnotationValue.createNestedAnnotationValue(name, values[i]);
        }
        this.values.add(AnnotationValue.createArrayValue(name, array));
        return this;
    }
    
    public AnnotationInstanceBuilder value(final boolean value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final boolean[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final byte value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final byte[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final short value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final short[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final int value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final int[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final long value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final long[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final float value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final float[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final double value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final double[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final char value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final char[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final String value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final String[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final Enum<?> value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final Enum<?>[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final Class<? extends Enum<?>> enumType, final String enumValue) {
        return this.add("value", enumType, enumValue);
    }
    
    public AnnotationInstanceBuilder value(final Class<? extends Enum<?>> enumType, final String[] enumValues) {
        return this.add("value", enumType, enumValues);
    }
    
    public AnnotationInstanceBuilder value(final ClassInfo enumType, final String enumValue) {
        return this.add("value", enumType, enumValue);
    }
    
    public AnnotationInstanceBuilder value(final ClassInfo enumType, final String[] enumValues) {
        return this.add("value", enumType, enumValues);
    }
    
    public AnnotationInstanceBuilder value(final Class<?> value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final Class<?>[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final ClassInfo value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final ClassInfo[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final Type value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final Type[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder value(final AnnotationInstance value) {
        return this.add("value", value);
    }
    
    public AnnotationInstanceBuilder value(final AnnotationInstance[] values) {
        return this.add("value", values);
    }
    
    public AnnotationInstanceBuilder with(final Consumer<AnnotationInstanceBuilder> action) {
        if (action == null) {
            throw new IllegalArgumentException("AnnotationInstanceBuilder#with action must be set");
        }
        action.accept(this);
        return this;
    }
    
    public AnnotationInstance build() {
        return AnnotationInstance.create(this.annotationType, this.runtimeVisible, null, this.values);
    }
    
    public AnnotationInstance buildWithTarget(final AnnotationTarget target) {
        return AnnotationInstance.create(this.annotationType, this.runtimeVisible, target, this.values);
    }
}
