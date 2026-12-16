// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata;

import java.util.Arrays;
import com.twelvemonkeys.util.CollectionUtil;
import java.lang.reflect.Array;
import com.twelvemonkeys.lang.Validate;

public abstract class AbstractEntry implements Entry
{
    private final Object identifier;
    private final Object value;
    
    protected AbstractEntry(final Object identifier, final Object value) {
        Validate.notNull(identifier, "identifier");
        this.identifier = identifier;
        this.value = value;
    }
    
    @Override
    public final Object getIdentifier() {
        return this.identifier;
    }
    
    protected String getNativeIdentifier() {
        return String.valueOf(this.getIdentifier());
    }
    
    @Override
    public String getFieldName() {
        return null;
    }
    
    @Override
    public Object getValue() {
        return this.value;
    }
    
    @Override
    public String getValueAsString() {
        final int valueCount = this.valueCount();
        if (valueCount == 0 && this.value != null && this.value.getClass().isArray() && Array.getLength(this.value) == 0) {
            return "";
        }
        if (valueCount > 1) {
            if (valueCount < 16) {
                return arrayToString(this.value);
            }
            final String arrayToString = arrayToString(CollectionUtil.subArray(this.value, 0, 4));
            return String.format("%s ... %s (%d)", arrayToString.substring(0, arrayToString.length() - 1), arrayToString(CollectionUtil.subArray(this.value, valueCount - 4, 4)).substring(1), valueCount);
        }
        else {
            if (this.value != null && this.value.getClass().isArray() && Array.getLength(this.value) == 1) {
                return String.valueOf(Array.get(this.value, 0));
            }
            return String.valueOf(this.value);
        }
    }
    
    private static String arrayToString(final Object o) {
        final Class<?> componentType = o.getClass().getComponentType();
        if (!componentType.isPrimitive()) {
            return Arrays.toString((Object[])o);
        }
        if (componentType.equals(Boolean.TYPE)) {
            return Arrays.toString((boolean[])o);
        }
        if (componentType.equals(Byte.TYPE)) {
            return Arrays.toString((byte[])o);
        }
        if (componentType.equals(Character.TYPE)) {
            return new String((char[])o);
        }
        if (componentType.equals(Double.TYPE)) {
            return Arrays.toString((double[])o);
        }
        if (componentType.equals(Float.TYPE)) {
            return Arrays.toString((float[])o);
        }
        if (componentType.equals(Integer.TYPE)) {
            return Arrays.toString((int[])o);
        }
        if (componentType.equals(Long.TYPE)) {
            return Arrays.toString((long[])o);
        }
        if (componentType.equals(Short.TYPE)) {
            return Arrays.toString((short[])o);
        }
        throw new AssertionError((Object)("Unknown type: " + componentType));
    }
    
    @Override
    public String getTypeName() {
        if (this.value == null) {
            return null;
        }
        return this.value.getClass().getSimpleName();
    }
    
    @Override
    public int valueCount() {
        if (this.value != null && this.value.getClass().isArray()) {
            return Array.getLength(this.value);
        }
        return 1;
    }
    
    @Override
    public int hashCode() {
        return this.identifier.hashCode() + ((this.value != null) ? (31 * this.value.hashCode()) : 0);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AbstractEntry)) {
            return false;
        }
        final AbstractEntry abstractEntry = (AbstractEntry)o;
        return this.identifier.equals(abstractEntry.identifier) && ((this.value == null && abstractEntry.value == null) || (this.value != null && this.valueEquals(abstractEntry)));
    }
    
    private boolean valueEquals(final AbstractEntry abstractEntry) {
        return this.value.getClass().isArray() ? arrayEquals(this.value, abstractEntry.value) : this.value.equals(abstractEntry.value);
    }
    
    static boolean arrayEquals(final Object o, final Object o2) {
        if (o == o2) {
            return true;
        }
        if (o2 == null || o == null || o.getClass() != o2.getClass()) {
            return false;
        }
        final Class<?> componentType = o.getClass().getComponentType();
        if (!componentType.isPrimitive()) {
            return Arrays.equals((Object[])o, (Object[])o2);
        }
        if (o instanceof byte[]) {
            return Arrays.equals((byte[])o, (byte[])o2);
        }
        if (o instanceof char[]) {
            return Arrays.equals((char[])o, (char[])o2);
        }
        if (o instanceof short[]) {
            return Arrays.equals((short[])o, (short[])o2);
        }
        if (o instanceof int[]) {
            return Arrays.equals((int[])o, (int[])o2);
        }
        if (o instanceof long[]) {
            return Arrays.equals((long[])o, (long[])o2);
        }
        if (o instanceof boolean[]) {
            return Arrays.equals((boolean[])o, (boolean[])o2);
        }
        if (o instanceof float[]) {
            return Arrays.equals((float[])o, (float[])o2);
        }
        if (o instanceof double[]) {
            return Arrays.equals((double[])o, (double[])o2);
        }
        throw new AssertionError((Object)("Unsupported type:" + componentType));
    }
    
    @Override
    public String toString() {
        final String fieldName = this.getFieldName();
        final String s = (fieldName != null) ? String.format("/%s", fieldName) : "";
        final String typeName = this.getTypeName();
        return String.format("%s%s: %s%s", this.getNativeIdentifier(), s, this.getValueAsString(), (typeName != null) ? String.format(" (%s)", typeName) : "");
    }
}
