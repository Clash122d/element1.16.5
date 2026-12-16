// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Comparator;
import java.util.List;
import java.util.Arrays;

final class RecordComponentInternal
{
    static final RecordComponentInternal[] EMPTY_ARRAY;
    private final byte[] name;
    private Type type;
    private AnnotationInstance[] annotations;
    static final NameComparator NAME_COMPARATOR;
    
    RecordComponentInternal(final byte[] name, final Type type) {
        this(name, type, AnnotationInstance.EMPTY_ARRAY);
    }
    
    RecordComponentInternal(final byte[] name, final Type type, final AnnotationInstance[] annotations) {
        this.name = name;
        this.type = type;
        this.annotations = annotations;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RecordComponentInternal that = (RecordComponentInternal)o;
        return Arrays.equals(this.annotations, that.annotations) && Arrays.equals(this.name, that.name) && this.type.equals(that.type);
    }
    
    @Override
    public int hashCode() {
        int result = Arrays.hashCode(this.name);
        result = 31 * result + this.type.hashCode();
        result = 31 * result + Arrays.hashCode(this.annotations);
        return result;
    }
    
    boolean internEquals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RecordComponentInternal that = (RecordComponentInternal)o;
        return Arrays.equals(this.annotations, that.annotations) && Arrays.equals(this.name, that.name) && this.type.internEquals(that.type);
    }
    
    int internHashCode() {
        int result = Arrays.hashCode(this.name);
        result = 31 * result + this.type.internHashCode();
        result = 31 * result + Arrays.hashCode(this.annotations);
        return result;
    }
    
    final String name() {
        return Utils.fromUTF8(this.name);
    }
    
    final byte[] nameBytes() {
        return this.name;
    }
    
    final Type type() {
        return this.type;
    }
    
    final List<AnnotationInstance> annotations() {
        return new ImmutableArrayList<AnnotationInstance>(this.annotations);
    }
    
    final AnnotationInstance[] annotationArray() {
        return this.annotations;
    }
    
    final AnnotationInstance annotation(final DotName name) {
        return AnnotationInstance.binarySearch(this.annotations, name);
    }
    
    final boolean hasAnnotation(final DotName name) {
        return this.annotation(name) != null;
    }
    
    @Override
    public String toString() {
        return this.type.toString(true) + " " + this.name();
    }
    
    public String toString(final ClassInfo clazz) {
        return this.type.toString(true) + " " + clazz.name() + "." + this.name();
    }
    
    void setType(final Type type) {
        this.type = type;
    }
    
    void setAnnotations(final List<AnnotationInstance> annotations) {
        if (annotations.size() > 0) {
            Arrays.sort(this.annotations = annotations.toArray(new AnnotationInstance[annotations.size()]), AnnotationInstance.NAME_COMPARATOR);
        }
    }
    
    static {
        EMPTY_ARRAY = new RecordComponentInternal[0];
        NAME_COMPARATOR = new NameComparator();
    }
    
    static class NameComparator implements Comparator<RecordComponentInternal>
    {
        private int compare(final byte[] left, final byte[] right) {
            for (int i = 0, j = 0; i < left.length && j < right.length; ++i, ++j) {
                final int a = left[i] & 0xFF;
                final int b = right[j] & 0xFF;
                if (a != b) {
                    return a - b;
                }
            }
            return left.length - right.length;
        }
        
        @Override
        public int compare(final RecordComponentInternal instance, final RecordComponentInternal instance2) {
            return this.compare(instance.name, instance2.name);
        }
    }
}
