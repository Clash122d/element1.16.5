// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Set;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Iterator;
import java.io.IOException;
import java.io.BufferedOutputStream;
import java.util.TreeMap;
import java.io.OutputStream;

final class IndexWriterV1 extends IndexWriterImpl
{
    private static final int MAGIC = -1161945323;
    static final int MIN_VERSION = 1;
    static final int MAX_VERSION = 3;
    private static final byte FIELD_TAG = 1;
    private static final byte METHOD_TAG = 2;
    private static final byte METHOD_PARAMETER_TAG = 3;
    private static final byte CLASS_TAG = 4;
    private static final int AVALUE_BYTE = 1;
    private static final int AVALUE_SHORT = 2;
    private static final int AVALUE_INT = 3;
    private static final int AVALUE_CHAR = 4;
    private static final int AVALUE_FLOAT = 5;
    private static final int AVALUE_DOUBLE = 6;
    private static final int AVALUE_LONG = 7;
    private static final int AVALUE_BOOLEAN = 8;
    private static final int AVALUE_STRING = 9;
    private static final int AVALUE_CLASS = 10;
    private static final int AVALUE_ENUM = 11;
    private static final int AVALUE_ARRAY = 12;
    private static final int AVALUE_NESTED = 13;
    private final OutputStream out;
    private final int version;
    private StrongInternPool<String> pool;
    StrongInternPool.Index poolIndex;
    private TreeMap<DotName, Integer> classTable;
    
    IndexWriterV1(final OutputStream out, final int version) {
        this.out = out;
        this.version = version;
    }
    
    @Override
    int write(final Index index) throws IOException {
        if (this.version < 1 || this.version > 3) {
            throw new UnsupportedVersion("Can't write index version " + this.version + "; this IndexWriterV1 only supports index versions " + 1 + "-" + 3);
        }
        final PackedDataOutputStream stream = new PackedDataOutputStream(new BufferedOutputStream(this.out));
        stream.writeInt(-1161945323);
        stream.writeByte(this.version);
        this.buildTables(index);
        this.writeClassTable(stream);
        this.writeStringTable(stream);
        this.writeClasses(stream, index);
        stream.flush();
        return stream.size();
    }
    
    private void writeStringTable(final PackedDataOutputStream stream) throws IOException {
        stream.writePackedU32(this.pool.size());
        for (final String string : this.pool) {
            stream.writeUTF(string);
        }
    }
    
    private void writeClassTable(final PackedDataOutputStream stream) throws IOException {
        stream.writePackedU32(this.classTable.size());
        int pos = 1;
        for (final Map.Entry<DotName, Integer> entry : this.classTable.entrySet()) {
            entry.setValue(pos++);
            final DotName name = entry.getKey();
            assert name.isComponentized();
            int nameDepth = 0;
            for (DotName prefix = name.prefix(); prefix != null; prefix = prefix.prefix()) {
                ++nameDepth;
            }
            stream.writePackedU32(nameDepth);
            stream.writeUTF(name.local());
        }
    }
    
    private int positionOf(final String string) {
        final int i = this.poolIndex.positionOf(string) - 1;
        if (i < 0) {
            throw new IllegalStateException();
        }
        return i;
    }
    
    private int positionOf(DotName className) {
        className = this.downgradeName(className);
        final Integer i = this.classTable.get(className);
        if (i == null) {
            throw new IllegalStateException("Class not found in class table:" + className);
        }
        return i;
    }
    
    private void writeClasses(final PackedDataOutputStream stream, final Index index) throws IOException {
        final Collection<ClassInfo> classes = index.getKnownClasses();
        stream.writePackedU32(classes.size());
        for (final ClassInfo clazz : classes) {
            stream.writePackedU32(this.positionOf(clazz.name()));
            stream.writePackedU32((clazz.superName() == null) ? 0 : this.positionOf(clazz.superName()));
            stream.writeShort(clazz.flags());
            if (this.version >= 3) {
                stream.writeBoolean(clazz.hasNoArgsConstructor());
            }
            final DotName[] interfaces = clazz.interfaces();
            stream.writePackedU32(interfaces.length);
            for (final DotName intf : interfaces) {
                stream.writePackedU32(this.positionOf(intf));
            }
            final Set<Map.Entry<DotName, List<AnnotationInstance>>> entrySet = clazz.annotationsMap().entrySet();
            stream.writePackedU32(entrySet.size());
            for (final Map.Entry<DotName, List<AnnotationInstance>> entry : entrySet) {
                stream.writePackedU32(this.positionOf(entry.getKey()));
                final List<AnnotationInstance> instances = entry.getValue();
                stream.writePackedU32(instances.size());
                for (final AnnotationInstance instance : instances) {
                    final AnnotationTarget target = instance.target();
                    if (target instanceof FieldInfo) {
                        final FieldInfo field = (FieldInfo)target;
                        stream.writeByte(1);
                        stream.writePackedU32(this.positionOf(field.name()));
                        this.writeType(stream, field.type());
                        stream.writeShort(field.flags());
                    }
                    else if (target instanceof MethodInfo) {
                        final MethodInfo method = (MethodInfo)target;
                        stream.writeByte(2);
                        stream.writePackedU32(this.positionOf(method.name()));
                        stream.writePackedU32(method.copyParameters().length);
                        for (int i = 0; i < method.copyParameters().length; ++i) {
                            this.writeType(stream, method.copyParameters()[i]);
                        }
                        this.writeType(stream, method.returnType());
                        stream.writeShort(method.flags());
                    }
                    else if (target instanceof MethodParameterInfo) {
                        final MethodParameterInfo param = (MethodParameterInfo)target;
                        final MethodInfo method2 = param.method();
                        stream.writeByte(3);
                        stream.writePackedU32(this.positionOf(method2.name()));
                        stream.writePackedU32(method2.copyParameters().length);
                        for (int j = 0; j < method2.copyParameters().length; ++j) {
                            this.writeType(stream, method2.copyParameters()[j]);
                        }
                        this.writeType(stream, method2.returnType());
                        stream.writeShort(method2.flags());
                        stream.writePackedU32(param.position());
                    }
                    else {
                        if (!(target instanceof ClassInfo)) {
                            throw new IllegalStateException("Unknown target");
                        }
                        stream.writeByte(4);
                    }
                    final Collection<AnnotationValue> values = instance.values();
                    this.writeAnnotationValues(stream, values);
                }
            }
        }
    }
    
    private void writeAnnotationValues(final PackedDataOutputStream stream, final Collection<AnnotationValue> values) throws IOException {
        stream.writePackedU32(values.size());
        for (final AnnotationValue value : values) {
            this.writeAnnotationValue(stream, value);
        }
    }
    
    private void writeAnnotationValue(final PackedDataOutputStream stream, final AnnotationValue value) throws IOException {
        stream.writePackedU32(this.positionOf(value.name()));
        if (value instanceof AnnotationValue.ByteValue) {
            stream.writeByte(1);
            stream.writeByte(value.asByte() & 0xFF);
        }
        else if (value instanceof AnnotationValue.ShortValue) {
            stream.writeByte(2);
            stream.writePackedU32(value.asShort() & 0xFFFF);
        }
        else if (value instanceof AnnotationValue.IntegerValue) {
            stream.writeByte(3);
            stream.writePackedU32(value.asInt());
        }
        else if (value instanceof AnnotationValue.CharacterValue) {
            stream.writeByte(4);
            stream.writePackedU32(value.asChar());
        }
        else if (value instanceof AnnotationValue.FloatValue) {
            stream.writeByte(5);
            stream.writeFloat(value.asFloat());
        }
        else if (value instanceof AnnotationValue.DoubleValue) {
            stream.writeByte(6);
            stream.writeDouble(value.asDouble());
        }
        else if (value instanceof AnnotationValue.LongValue) {
            stream.writeByte(7);
            stream.writeLong(value.asLong());
        }
        else if (value instanceof AnnotationValue.BooleanValue) {
            stream.writeByte(8);
            stream.writeBoolean(value.asBoolean());
        }
        else if (value instanceof AnnotationValue.StringValue) {
            stream.writeByte(9);
            stream.writePackedU32(this.positionOf(value.asString()));
        }
        else if (value instanceof AnnotationValue.ClassValue) {
            stream.writeByte(10);
            this.writeType(stream, value.asClass());
        }
        else if (value instanceof AnnotationValue.EnumValue) {
            stream.writeByte(11);
            stream.writePackedU32(this.positionOf(value.asEnumType()));
            stream.writePackedU32(this.positionOf(value.asEnum()));
        }
        else if (value instanceof AnnotationValue.ArrayValue) {
            final AnnotationValue[] array = value.asArray();
            final int length = array.length;
            stream.writeByte(12);
            stream.writePackedU32(length);
            for (int i = 0; i < length; ++i) {
                this.writeAnnotationValue(stream, array[i]);
            }
        }
        else if (value instanceof AnnotationValue.NestedAnnotation) {
            final AnnotationInstance instance = value.asNested();
            final Collection<AnnotationValue> values = instance.values();
            stream.writeByte(13);
            stream.writePackedU32(this.positionOf(instance.name()));
            this.writeAnnotationValues(stream, values);
        }
    }
    
    private void writeType(final PackedDataOutputStream stream, final Type type) throws IOException {
        stream.writeByte(type.kind().ordinal());
        stream.writePackedU32(this.positionOf(type.name()));
    }
    
    private void buildTables(final Index index) {
        this.pool = StrongInternPool.forStrings();
        this.classTable = new TreeMap<DotName, Integer>();
        for (final ClassInfo clazz : index.getKnownClasses()) {
            this.addClassName(clazz.name());
            if (clazz.superName() != null) {
                this.addClassName(clazz.superName());
            }
            for (final DotName intf : clazz.interfaces()) {
                this.addClassName(intf);
            }
            for (final Map.Entry<DotName, List<AnnotationInstance>> entry : clazz.annotationsMap().entrySet()) {
                this.addClassName(entry.getKey());
                for (final AnnotationInstance instance : entry.getValue()) {
                    final AnnotationTarget target = instance.target();
                    if (target instanceof FieldInfo) {
                        final FieldInfo field = (FieldInfo)target;
                        this.intern(field.name());
                        this.addClassName(field.type().name());
                    }
                    else if (target instanceof MethodInfo) {
                        final MethodInfo method = (MethodInfo)target;
                        this.intern(method.name());
                        for (final Type type : method.copyParameters()) {
                            this.addClassName(type.name());
                        }
                        this.addClassName(method.returnType().name());
                    }
                    else if (target instanceof MethodParameterInfo) {
                        final MethodParameterInfo param = (MethodParameterInfo)target;
                        this.intern(param.method().name());
                        for (final Type type : param.method().copyParameters()) {
                            this.addClassName(type.name());
                        }
                        this.addClassName(param.method().returnType().name());
                    }
                    for (final AnnotationValue value : instance.values()) {
                        this.buildAValueEntries(index, value);
                    }
                }
            }
        }
        this.poolIndex = this.pool.index();
    }
    
    private void buildAValueEntries(final Index index, final AnnotationValue value) {
        this.intern(value.name());
        if (value instanceof AnnotationValue.StringValue) {
            this.intern(value.asString());
        }
        else if (value instanceof AnnotationValue.ClassValue) {
            this.addClassName(value.asClass().name());
        }
        else if (value instanceof AnnotationValue.EnumValue) {
            this.addClassName(value.asEnumType());
            this.intern(value.asEnum());
        }
        else if (value instanceof AnnotationValue.ArrayValue) {
            for (final AnnotationValue entry : value.asArray()) {
                this.buildAValueEntries(index, entry);
            }
        }
        else if (value instanceof AnnotationValue.NestedAnnotation) {
            final AnnotationInstance instance = value.asNested();
            final Collection<AnnotationValue> values = instance.values();
            this.addClassName(instance.name());
            for (final AnnotationValue entry : values) {
                this.buildAValueEntries(index, entry);
            }
        }
    }
    
    private String intern(final String name) {
        return this.pool.intern(name);
    }
    
    private void addClassName(DotName name) {
        name = this.downgradeName(name);
        if (!this.classTable.containsKey(name)) {
            this.classTable.put(name, null);
        }
        final DotName prefix = name.prefix();
        if (prefix != null) {
            this.addClassName(prefix);
        }
    }
    
    private DotName downgradeName(DotName name) {
        DotName n = name;
        StringBuilder builder = null;
        while (n.isInner()) {
            if (builder == null) {
                builder = new StringBuilder();
            }
            builder.insert(0, n.local()).insert(0, '$');
            if (!n.prefix().isInner()) {
                builder.insert(0, n.prefix().local());
                name = new DotName(n.prefix().prefix(), builder.toString(), true, false);
            }
            n = n.prefix();
        }
        return name;
    }
}
