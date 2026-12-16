// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.io.IOException;
import java.util.List;
import java.util.HashMap;

final class IndexReaderV1 extends IndexReaderImpl
{
    static final int MIN_VERSION = 2;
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
    private final PackedDataInputStream input;
    private final int version;
    private DotName[] classTable;
    private String[] stringTable;
    private HashMap<DotName, List<AnnotationInstance>> masterAnnotations;
    
    IndexReaderV1(final PackedDataInputStream input, final int version) {
        this.input = input;
        this.version = version;
    }
    
    @Override
    Index read() throws IOException {
        try {
            final PackedDataInputStream stream = this.input;
            this.masterAnnotations = new HashMap<DotName, List<AnnotationInstance>>();
            this.readClassTable(stream);
            this.readStringTable(stream);
            return this.readClasses(stream);
        }
        finally {
            this.classTable = null;
            this.stringTable = null;
            this.masterAnnotations = null;
        }
    }
    
    private Index readClasses(final PackedDataInputStream stream) throws IOException {
        final int entries = stream.readPackedU32();
        final HashMap<DotName, List<ClassInfo>> subclasses = new HashMap<DotName, List<ClassInfo>>();
        final HashMap<DotName, List<ClassInfo>> implementors = new HashMap<DotName, List<ClassInfo>>();
        final HashMap<DotName, ClassInfo> classes = new HashMap<DotName, ClassInfo>();
        final Map<DotName, List<ClassInfo>> users = Collections.emptyMap();
        this.masterAnnotations = new HashMap<DotName, List<AnnotationInstance>>();
        for (int i = 0; i < entries; ++i) {
            final DotName name = this.classTable[stream.readPackedU32()];
            final DotName superName = this.classTable[stream.readPackedU32()];
            final short flags = stream.readShort();
            final boolean hasNoArgsConstructor = this.version >= 3 && stream.readBoolean();
            final int numIntfs = stream.readPackedU32();
            final List<Type> interfaces = new ArrayList<Type>(numIntfs);
            for (int j = 0; j < numIntfs; ++j) {
                interfaces.add(new ClassType(this.classTable[stream.readPackedU32()]));
            }
            final Type[] interfaceTypes = interfaces.toArray(new Type[interfaces.size()]);
            final Map<DotName, List<AnnotationInstance>> annotations = new HashMap<DotName, List<AnnotationInstance>>();
            final Type superClassType = (superName == null) ? null : new ClassType(superName);
            final ClassInfo clazz = new ClassInfo(name, superClassType, flags, interfaceTypes, hasNoArgsConstructor);
            classes.put(name, clazz);
            this.addClassToMap(subclasses, superName, clazz);
            for (final Type interfaceName : interfaces) {
                this.addClassToMap(implementors, interfaceName.name(), clazz);
            }
            this.readAnnotations(stream, annotations, clazz);
            clazz.setAnnotations(annotations);
        }
        return Index.create(this.masterAnnotations, subclasses, implementors, classes, users);
    }
    
    private void readAnnotations(final PackedDataInputStream stream, final Map<DotName, List<AnnotationInstance>> annotations, final ClassInfo clazz) throws IOException {
        for (int numAnnotations = stream.readPackedU32(), j = 0; j < numAnnotations; ++j) {
            final DotName annotationName = this.classTable[stream.readPackedU32()];
            for (int numTargets = stream.readPackedU32(), k = 0; k < numTargets; ++k) {
                final int tag = stream.readPackedU32();
                AnnotationTarget target = null;
                switch (tag) {
                    case 1: {
                        final String name = this.stringTable[stream.readPackedU32()];
                        final Type type = this.readType(stream);
                        final short flags = stream.readShort();
                        target = new FieldInfo(clazz, Utils.toUTF8(name), type, flags);
                        break;
                    }
                    case 2: {
                        target = this.readMethod(clazz, stream);
                        break;
                    }
                    case 3: {
                        final MethodInfo method = this.readMethod(clazz, stream);
                        target = new MethodParameterInfo(method, (short)stream.readPackedU32());
                        break;
                    }
                    case 4: {
                        target = clazz;
                        break;
                    }
                    default: {
                        throw new UnsupportedOperationException();
                    }
                }
                final AnnotationValue[] values = this.readAnnotationValues(stream);
                final AnnotationInstance instance = AnnotationInstance.create(annotationName, target, values);
                this.recordAnnotation(this.masterAnnotations, annotationName, instance);
                this.recordAnnotation(annotations, annotationName, instance);
            }
        }
    }
    
    private AnnotationValue[] readAnnotationValues(final PackedDataInputStream stream) throws IOException {
        final int numValues = stream.readPackedU32();
        final AnnotationValue[] values = new AnnotationValue[numValues];
        for (int i = 0; i < numValues; ++i) {
            final String name = this.stringTable[stream.readPackedU32()];
            final int tag = stream.readByte();
            AnnotationValue value = null;
            switch (tag) {
                case 1: {
                    value = new AnnotationValue.ByteValue(name, stream.readByte());
                    break;
                }
                case 2: {
                    value = new AnnotationValue.ShortValue(name, (short)stream.readPackedU32());
                    break;
                }
                case 3: {
                    value = new AnnotationValue.IntegerValue(name, stream.readPackedU32());
                    break;
                }
                case 4: {
                    value = new AnnotationValue.CharacterValue(name, (char)stream.readPackedU32());
                    break;
                }
                case 5: {
                    value = new AnnotationValue.FloatValue(name, stream.readFloat());
                    break;
                }
                case 6: {
                    value = new AnnotationValue.DoubleValue(name, stream.readDouble());
                    break;
                }
                case 7: {
                    value = new AnnotationValue.LongValue(name, stream.readLong());
                    break;
                }
                case 8: {
                    value = new AnnotationValue.BooleanValue(name, stream.readBoolean());
                    break;
                }
                case 9: {
                    value = new AnnotationValue.StringValue(name, this.stringTable[stream.readPackedU32()]);
                    break;
                }
                case 10: {
                    value = new AnnotationValue.ClassValue(name, this.readType(stream));
                    break;
                }
                case 11: {
                    value = new AnnotationValue.EnumValue(name, this.classTable[stream.readPackedU32()], this.stringTable[stream.readPackedU32()]);
                    break;
                }
                case 12: {
                    value = new AnnotationValue.ArrayValue(name, this.readAnnotationValues(stream));
                    break;
                }
                case 13: {
                    final DotName nestedName = this.classTable[stream.readPackedU32()];
                    final AnnotationInstance nestedInstance = AnnotationInstance.create(nestedName, null, this.readAnnotationValues(stream));
                    value = new AnnotationValue.NestedAnnotation(name, nestedInstance);
                    break;
                }
                default: {
                    throw new IllegalStateException("Invalid annotation value tag:" + tag);
                }
            }
            values[i] = value;
        }
        return values;
    }
    
    private MethodInfo readMethod(final ClassInfo clazz, final PackedDataInputStream stream) throws IOException {
        final String name = this.stringTable[stream.readPackedU32()];
        final int numArgs = stream.readPackedU32();
        final List<Type> args = new ArrayList<Type>(numArgs);
        for (int i = 0; i < numArgs; ++i) {
            args.add(this.readType(stream));
        }
        final Type[] parameters = args.toArray(new Type[args.size()]);
        final Type returnType = this.readType(stream);
        final short flags = stream.readShort();
        final byte[] bytes = Utils.toUTF8(name);
        return new MethodInfo(clazz, bytes, MethodInternal.EMPTY_PARAMETER_NAMES, parameters, returnType, flags);
    }
    
    private void recordAnnotation(final Map<DotName, List<AnnotationInstance>> annotations, final DotName annotation, final AnnotationInstance instance) {
        List<AnnotationInstance> list = annotations.get(annotation);
        if (list == null) {
            list = new ArrayList<AnnotationInstance>();
            annotations.put(annotation, list);
        }
        list.add(instance);
    }
    
    private void addClassToMap(final HashMap<DotName, List<ClassInfo>> map, final DotName name, final ClassInfo currentClass) {
        List<ClassInfo> list = map.get(name);
        if (list == null) {
            list = new ArrayList<ClassInfo>();
            map.put(name, list);
        }
        list.add(currentClass);
    }
    
    private Type readType(final PackedDataInputStream stream) throws IOException {
        final Type.Kind kind = Type.Kind.fromOrdinal(stream.readByte());
        final DotName name = this.classTable[stream.readPackedU32()];
        return Type.create(name, kind);
    }
    
    private void readStringTable(final PackedDataInputStream stream) throws IOException {
        final int entries = stream.readPackedU32();
        this.stringTable = new String[entries];
        for (int i = 0; i < entries; ++i) {
            this.stringTable[i] = stream.readUTF();
        }
    }
    
    private void readClassTable(final PackedDataInputStream stream) throws IOException {
        int entries = stream.readPackedU32();
        int lastDepth = -1;
        DotName curr = null;
        this.classTable = new DotName[++entries];
        for (int i = 1; i < entries; ++i) {
            final int depth = stream.readPackedU32();
            final String local = stream.readUTF();
            if (depth <= lastDepth) {
                while (lastDepth-- >= depth) {
                    curr = curr.prefix();
                }
            }
            curr = (this.classTable[i] = new DotName(curr, local, true, false));
            lastDepth = depth;
        }
    }
}
