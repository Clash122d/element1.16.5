// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import java.util.Map;
import java.util.IdentityHashMap;
import java.util.HashSet;
import java.io.IOException;
import java.util.Set;
import java.util.HashMap;

final class IndexReaderV2 extends IndexReaderImpl
{
    static final int MIN_VERSION = 6;
    static final int MAX_VERSION = 12;
    private static final byte NULL_TARGET_TAG = 0;
    private static final byte FIELD_TAG = 1;
    private static final byte METHOD_TAG = 2;
    private static final byte METHOD_PARAMETER_TAG = 3;
    private static final byte CLASS_TAG = 4;
    private static final byte EMPTY_TYPE_TAG = 5;
    private static final byte CLASS_EXTENDS_TYPE_TAG = 6;
    private static final byte TYPE_PARAMETER_TAG = 7;
    private static final byte TYPE_PARAMETER_BOUND_TAG = 8;
    private static final byte METHOD_PARAMETER_TYPE_TAG = 9;
    private static final byte THROWS_TYPE_TAG = 10;
    private static final byte RECORD_COMPONENT_TAG = 11;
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
    private static final int HAS_ENCLOSING_METHOD = 1;
    private final PackedDataInputStream input;
    private final int version;
    private byte[][] byteTable;
    private String[] stringTable;
    private DotName[] nameTable;
    private Type[] typeTable;
    private Type[][] typeListTable;
    private AnnotationInstance[] annotationTable;
    private MethodInternal[] methodTable;
    private FieldInternal[] fieldTable;
    private RecordComponentInternal[] recordComponentTable;
    private HashMap<DotName, Set<DotName>> users;
    
    IndexReaderV2(final PackedDataInputStream input, final int version) {
        this.input = input;
        this.version = version;
    }
    
    @Override
    Index read() throws IOException {
        try {
            final PackedDataInputStream stream = this.input;
            final int annotationsSize = stream.readPackedU32();
            final int implementorsSize = stream.readPackedU32();
            int subinterfacesSize = 0;
            if (this.version >= 11) {
                subinterfacesSize = stream.readPackedU32();
            }
            final int subclassesSize = stream.readPackedU32();
            int usersSize = 0;
            if (this.version >= 10) {
                usersSize = stream.readPackedU32();
                this.users = new HashMap<DotName, Set<DotName>>(usersSize);
            }
            this.readByteTable(stream);
            this.readStringTable(stream);
            this.readNameTable(stream);
            this.typeTable = new Type[stream.readPackedU32() + 1];
            this.typeListTable = new Type[stream.readPackedU32() + 1][];
            this.annotationTable = new AnnotationInstance[stream.readPackedU32() + 1];
            this.readTypeTable(stream);
            this.readTypeListTable(stream);
            if (this.version >= 10) {
                this.readUsers(stream, usersSize);
            }
            this.readMethodTable(stream);
            this.readFieldTable(stream);
            if (this.version >= 10) {
                this.readRecordComponentTable(stream);
            }
            return this.readClasses(stream, annotationsSize, implementorsSize, subinterfacesSize, subclassesSize);
        }
        finally {
            this.byteTable = null;
            this.stringTable = null;
            this.nameTable = null;
            this.typeTable = null;
            this.typeListTable = null;
            this.annotationTable = null;
            this.methodTable = null;
            this.fieldTable = null;
            this.recordComponentTable = null;
            this.users = null;
        }
    }
    
    private void readUsers(final PackedDataInputStream stream, final int usersSize) throws IOException {
        for (int i = 0; i < usersSize; ++i) {
            final DotName user = this.nameTable[stream.readPackedU32()];
            final int usesCount = stream.readPackedU32();
            final Set<DotName> uses = new HashSet<DotName>(usesCount);
            for (int j = 0; j < usesCount; ++j) {
                uses.add(this.nameTable[stream.readPackedU32()]);
            }
            this.users.put(user, uses);
        }
    }
    
    private void readByteTable(final PackedDataInputStream stream) throws IOException {
        final int size = stream.readPackedU32() + 1;
        final byte[][] byteTable2 = new byte[size][];
        this.byteTable = byteTable2;
        final byte[][] byteTable = byteTable2;
        for (int i = 1; i < size; ++i) {
            final int len = stream.readPackedU32();
            stream.readFully(byteTable[i] = new byte[len], 0, len);
        }
    }
    
    private void readStringTable(final PackedDataInputStream stream) throws IOException {
        final int size = stream.readPackedU32() + 1;
        final String[] stringTable2 = new String[size];
        this.stringTable = stringTable2;
        final String[] stringTable = stringTable2;
        for (int i = 1; i < size; ++i) {
            stringTable[i] = stream.readUTF();
        }
    }
    
    private void readNameTable(final PackedDataInputStream stream) throws IOException {
        final int entries = stream.readPackedU32() + 1;
        int lastDepth = -1;
        DotName curr = null;
        this.nameTable = new DotName[entries];
        for (int i = 1; i < entries; ++i) {
            if (this.version >= 11) {
                int prefixOffset = stream.readPackedU32();
                final boolean inner = (prefixOffset & 0x1) == 0x1;
                prefixOffset >>= 1;
                final int prefixPosition = (prefixOffset == 0) ? 0 : (i - prefixOffset);
                final DotName prefix = this.nameTable[prefixPosition];
                final String local = this.stringTable[stream.readPackedU32()];
                this.nameTable[i] = new DotName(prefix, local, true, inner);
            }
            else {
                int depth = stream.readPackedU32();
                final boolean inner = (depth & 0x1) == 0x1;
                depth >>= 1;
                final String local2 = this.stringTable[stream.readPackedU32()];
                if (depth <= lastDepth) {
                    while (lastDepth-- >= depth) {
                        assert curr != null;
                        curr = curr.prefix();
                    }
                }
                curr = (this.nameTable[i] = new DotName(curr, local2, true, inner));
                lastDepth = depth;
            }
        }
    }
    
    private void readTypeTable(final PackedDataInputStream stream) throws IOException {
        final Map<TypeVariableReference, Integer> references = new IdentityHashMap<TypeVariableReference, Integer>();
        for (int i = 1; i < this.typeTable.length; ++i) {
            this.typeTable[i] = this.readTypeEntry(stream, references);
        }
        for (final Map.Entry<TypeVariableReference, Integer> entry : references.entrySet()) {
            final TypeVariableReference reference = entry.getKey();
            final Integer position = entry.getValue();
            assert position != null;
            assert this.typeTable[position] instanceof TypeVariable;
            reference.setTarget((TypeVariable)this.typeTable[position]);
        }
    }
    
    private int findNextNull(final Object[] array, int start) {
        while (start < array.length) {
            if (array[start] == null) {
                return start;
            }
            ++start;
        }
        return array.length;
    }
    
    private void readTypeListTable(final PackedDataInputStream stream) throws IOException {
        final Type[][] typeListTable = this.typeListTable;
        for (int i = this.findNextNull(typeListTable, 1); i < typeListTable.length; i = this.findNextNull(typeListTable, i)) {
            typeListTable[i] = this.readTypeListEntry(stream);
        }
    }
    
    private AnnotationInstance[] readAnnotations(final PackedDataInputStream stream, final AnnotationTarget target) throws IOException {
        final int size = stream.readPackedU32();
        if (size == 0) {
            return AnnotationInstance.EMPTY_ARRAY;
        }
        final AnnotationInstance[] annotations = new AnnotationInstance[size];
        for (int i = 0; i < size; ++i) {
            final int reference = stream.readPackedU32();
            if (this.annotationTable[reference] == null) {
                this.annotationTable[reference] = this.readAnnotationEntry(stream, target);
            }
            annotations[i] = this.annotationTable[reference];
        }
        return annotations;
    }
    
    private AnnotationValue[] readAnnotationValues(final PackedDataInputStream stream) throws IOException {
        final int numValues = stream.readPackedU32();
        final AnnotationValue[] values = (numValues > 0) ? new AnnotationValue[numValues] : AnnotationValue.EMPTY_ARRAY;
        for (int i = 0; i < numValues; ++i) {
            final AnnotationValue value = this.readAnnotationValue(stream);
            values[i] = value;
        }
        return values;
    }
    
    private AnnotationValue readAnnotationValue(final PackedDataInputStream stream) throws IOException {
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
                value = new AnnotationValue.ClassValue(name, this.typeTable[stream.readPackedU32()]);
                break;
            }
            case 11: {
                value = new AnnotationValue.EnumValue(name, this.nameTable[stream.readPackedU32()], this.stringTable[stream.readPackedU32()]);
                break;
            }
            case 12: {
                value = new AnnotationValue.ArrayValue(name, this.readAnnotationValues(stream));
                break;
            }
            case 13: {
                final int reference = stream.readPackedU32();
                AnnotationInstance nestedInstance = this.annotationTable[reference];
                if (nestedInstance == null) {
                    final AnnotationInstance[] annotationTable = this.annotationTable;
                    final int n = reference;
                    final AnnotationInstance annotationEntry = this.readAnnotationEntry(stream, null);
                    annotationTable[n] = annotationEntry;
                    nestedInstance = annotationEntry;
                }
                value = new AnnotationValue.NestedAnnotation(name, nestedInstance);
                break;
            }
            default: {
                throw new IllegalStateException("Invalid annotation value tag:" + tag);
            }
        }
        return value;
    }
    
    private AnnotationInstance readAnnotationEntry(final PackedDataInputStream stream, final AnnotationTarget caller) throws IOException {
        final DotName name = this.nameTable[stream.readPackedU32()];
        final AnnotationTarget target = this.readAnnotationTarget(stream, caller);
        final AnnotationValue[] values = this.readAnnotationValues(stream);
        boolean visible = true;
        if (this.version >= 11) {
            visible = stream.readBoolean();
        }
        return AnnotationInstance.create(name, visible, target, values);
    }
    
    private Type[] readTypeListReference(final PackedDataInputStream stream) throws IOException {
        final int reference = stream.readPackedU32();
        final Type[] types = this.typeListTable[reference];
        if (types != null) {
            return types;
        }
        return this.typeListTable[reference] = this.readTypeListEntry(stream);
    }
    
    private Type[] readTypeListEntry(final PackedDataInputStream stream) throws IOException {
        final int size = stream.readPackedU32();
        if (size == 0) {
            return Type.EMPTY_ARRAY;
        }
        final Type[] types = new Type[size];
        for (int i = 0; i < size; ++i) {
            types[i] = this.typeTable[stream.readPackedU32()];
        }
        return types;
    }
    
    private Type readTypeEntry(final PackedDataInputStream stream, final Map<TypeVariableReference, Integer> references) throws IOException {
        final Type.Kind kind = Type.Kind.fromOrdinal(stream.readUnsignedByte());
        switch (kind) {
            case CLASS: {
                final DotName name = this.nameTable[stream.readPackedU32()];
                final AnnotationInstance[] annotations = this.readAnnotations(stream, null);
                return new ClassType(name, annotations);
            }
            case ARRAY: {
                final int dimensions = stream.readPackedU32();
                final Type component = this.typeTable[stream.readPackedU32()];
                final AnnotationInstance[] annotations2 = this.readAnnotations(stream, null);
                return new ArrayType(component, dimensions, annotations2);
            }
            case PRIMITIVE: {
                final int primitive = stream.readUnsignedByte();
                final Type type = PrimitiveType.fromOridinal(primitive);
                final AnnotationInstance[] annotations2 = this.readAnnotations(stream, null);
                return (annotations2.length > 0) ? type.copyType(annotations2) : type;
            }
            case VOID: {
                final Type type2 = VoidType.VOID;
                final AnnotationInstance[] annotations = this.readAnnotations(stream, null);
                return (annotations.length > 0) ? type2.copyType(annotations) : type2;
            }
            case TYPE_VARIABLE: {
                final String identifier = this.stringTable[stream.readPackedU32()];
                final Type[] bounds = this.readTypeListReference(stream);
                final AnnotationInstance[] annotations2 = this.readAnnotations(stream, null);
                return new TypeVariable(identifier, bounds, annotations2);
            }
            case UNRESOLVED_TYPE_VARIABLE: {
                final String identifier = this.stringTable[stream.readPackedU32()];
                final AnnotationInstance[] annotations = this.readAnnotations(stream, null);
                return new UnresolvedTypeVariable(identifier, annotations);
            }
            case WILDCARD_TYPE: {
                final boolean isExtends = stream.readPackedU32() == 1;
                final Type bound = this.typeTable[stream.readPackedU32()];
                final AnnotationInstance[] annotations2 = this.readAnnotations(stream, null);
                return new WildcardType(bound, isExtends, annotations2);
            }
            case PARAMETERIZED_TYPE: {
                final DotName name = this.nameTable[stream.readPackedU32()];
                final int reference = stream.readPackedU32();
                final Type owner = this.typeTable[reference];
                final Type[] parameters = this.readTypeListReference(stream);
                final AnnotationInstance[] annotations3 = this.readAnnotations(stream, null);
                return new ParameterizedType(name, parameters, owner, annotations3);
            }
            case TYPE_VARIABLE_REFERENCE: {
                final String identifier = this.stringTable[stream.readPackedU32()];
                final int position = stream.readPackedU32();
                DotName className = null;
                if (this.version >= 12) {
                    className = this.nameTable[stream.readPackedU32()];
                }
                final AnnotationInstance[] annotations4 = this.readAnnotations(stream, null);
                final TypeVariableReference reference2 = new TypeVariableReference(identifier, null, annotations4, className);
                references.put(reference2, position);
                return reference2;
            }
            default: {
                throw new IllegalStateException("Unrecognized type: " + kind);
            }
        }
    }
    
    private AnnotationTarget readAnnotationTarget(final PackedDataInputStream stream, final AnnotationTarget caller) throws IOException {
        final byte tag = stream.readByte();
        switch (tag) {
            case 0: {
                return null;
            }
            case 1:
            case 2:
            case 4:
            case 11: {
                return caller;
            }
            case 3: {
                final short parameter = (short)stream.readPackedU32();
                return new MethodParameterInfo((MethodInfo)caller, parameter);
            }
            case 5: {
                final Type target = this.typeTable[stream.readPackedU32()];
                final boolean isReceiver = stream.readPackedU32() == 1;
                return new EmptyTypeTarget(caller, target, isReceiver);
            }
            case 6: {
                final Type target = this.typeTable[stream.readPackedU32()];
                final int pos = stream.readPackedU32();
                return new ClassExtendsTypeTarget(caller, target, pos);
            }
            case 7: {
                final Type target = this.typeTable[stream.readPackedU32()];
                final int pos = stream.readPackedU32();
                return new TypeParameterTypeTarget(caller, target, pos);
            }
            case 8: {
                final Type target = this.typeTable[stream.readPackedU32()];
                final int pos = stream.readPackedU32();
                final int bound = stream.readPackedU32();
                return new TypeParameterBoundTypeTarget(caller, target, pos, bound);
            }
            case 9: {
                final Type target = this.typeTable[stream.readPackedU32()];
                final int pos = stream.readPackedU32();
                return new MethodParameterTypeTarget(caller, target, pos);
            }
            case 10: {
                final Type target = this.typeTable[stream.readPackedU32()];
                final int pos = stream.readPackedU32();
                return new ThrowsTypeTarget(caller, target, pos);
            }
            default: {
                throw new IllegalStateException("Invalid tag: " + tag);
            }
        }
    }
    
    private void readMethodTable(final PackedDataInputStream stream) throws IOException {
        final int size = stream.readPackedU32() + 1;
        this.methodTable = new MethodInternal[size];
        for (int i = 1; i < size; ++i) {
            this.methodTable[i] = this.readMethodEntry(stream);
        }
    }
    
    private void readFieldTable(final PackedDataInputStream stream) throws IOException {
        final int size = stream.readPackedU32() + 1;
        this.fieldTable = new FieldInternal[size];
        for (int i = 1; i < size; ++i) {
            this.fieldTable[i] = this.readFieldEntry(stream);
        }
    }
    
    private void readRecordComponentTable(final PackedDataInputStream stream) throws IOException {
        final int size = stream.readPackedU32() + 1;
        this.recordComponentTable = new RecordComponentInternal[size];
        for (int i = 1; i < size; ++i) {
            this.recordComponentTable[i] = this.readRecordComponentEntry(stream);
        }
    }
    
    private MethodInternal readMethodEntry(final PackedDataInputStream stream) throws IOException {
        final byte[] name = this.byteTable[stream.readPackedU32()];
        final short flags = (short)stream.readPackedU32();
        final Type[] typeParameters = this.typeListTable[stream.readPackedU32()];
        final int reference = stream.readPackedU32();
        final Type receiverType = this.typeTable[reference];
        final Type returnType = this.typeTable[stream.readPackedU32()];
        Type[] descriptorParameters;
        final Type[] parameters = descriptorParameters = this.typeListTable[stream.readPackedU32()];
        if (this.version >= 11) {
            descriptorParameters = this.typeListTable[stream.readPackedU32()];
        }
        final Type[] exceptions = this.typeListTable[stream.readPackedU32()];
        AnnotationValue defaultValue = null;
        if (this.version >= 7) {
            final boolean hasDefaultValue = stream.readByte() > 0;
            if (hasDefaultValue) {
                defaultValue = this.readAnnotationValue(stream);
            }
        }
        byte[][] methodParameterBytes = MethodInternal.EMPTY_PARAMETER_NAMES;
        if (this.version >= 8) {
            final int size = stream.readPackedU32();
            if (size > 0) {
                methodParameterBytes = new byte[size][];
                for (int i = 0; i < size; ++i) {
                    methodParameterBytes[i] = this.byteTable[stream.readPackedU32()];
                }
            }
        }
        final MethodInfo methodInfo = new MethodInfo();
        final AnnotationInstance[] annotations = this.readAnnotations(stream, methodInfo);
        final MethodInternal methodInternal = new MethodInternal(name, methodParameterBytes, descriptorParameters, returnType, flags, receiverType, typeParameters, exceptions, annotations, defaultValue);
        methodInfo.setMethodInternal(methodInternal);
        methodInfo.setParameters(parameters);
        return methodInternal;
    }
    
    private FieldInternal readFieldEntry(final PackedDataInputStream stream) throws IOException {
        final byte[] name = this.byteTable[stream.readPackedU32()];
        final short flags = (short)stream.readPackedU32();
        final Type type = this.typeTable[stream.readPackedU32()];
        final FieldInfo fieldInfo = new FieldInfo();
        final AnnotationInstance[] annotations = this.readAnnotations(stream, fieldInfo);
        final FieldInternal fieldInternal = new FieldInternal(name, type, flags, annotations);
        fieldInfo.setFieldInternal(fieldInternal);
        return fieldInternal;
    }
    
    private RecordComponentInternal readRecordComponentEntry(final PackedDataInputStream stream) throws IOException {
        final byte[] name = this.byteTable[stream.readPackedU32()];
        final Type type = this.typeTable[stream.readPackedU32()];
        final RecordComponentInfo recordComponentInfo = new RecordComponentInfo();
        final AnnotationInstance[] annotations = this.readAnnotations(stream, recordComponentInfo);
        final RecordComponentInternal recordComponentInternal = new RecordComponentInternal(name, type, annotations);
        recordComponentInfo.setRecordComponentInternal(recordComponentInternal);
        return recordComponentInternal;
    }
    
    private ClassInfo readClassEntry(final PackedDataInputStream stream, final Map<DotName, List<AnnotationInstance>> masterAnnotations) throws IOException {
        final DotName name = this.nameTable[stream.readPackedU32()];
        final short flags = (short)stream.readPackedU32();
        boolean hasNoArgsConstructor = false;
        if (this.version >= 11) {
            hasNoArgsConstructor = stream.readBoolean();
        }
        final Type superType = this.typeTable[stream.readPackedU32()];
        final Type[] typeParameters = this.typeListTable[stream.readPackedU32()];
        final Type[] interfaceTypes = this.typeListTable[stream.readPackedU32()];
        boolean hasEnclosingMethod = false;
        boolean hasNesting = false;
        if (this.version >= 9) {
            final int nestingMask = stream.readUnsignedByte();
            if (nestingMask > 0) {
                hasNesting = true;
                hasEnclosingMethod = ((nestingMask & 0x2) == 0x2);
            }
        }
        else {
            hasNesting = (hasEnclosingMethod = true);
        }
        DotName enclosingClass = null;
        ClassInfo.EnclosingMethodInfo enclosingMethod = null;
        String simpleName = null;
        if (hasNesting) {
            enclosingClass = this.nameTable[stream.readPackedU32()];
            simpleName = this.stringTable[stream.readPackedU32()];
            enclosingMethod = (hasEnclosingMethod ? this.readEnclosingMethod(stream) : null);
        }
        Set<DotName> memberClasses = null;
        if (this.version >= 11) {
            final int memberClassesCount = stream.readPackedU32();
            if (memberClassesCount > 0) {
                memberClasses = new HashSet<DotName>(memberClassesCount);
                for (int i = 0; i < memberClassesCount; ++i) {
                    memberClasses.add(this.nameTable[stream.readPackedU32()]);
                }
            }
        }
        Set<DotName> permittedSubclasses = null;
        if (this.version >= 12) {
            final int permittedSubclassesCount = stream.readPackedU32();
            if (permittedSubclassesCount > 0) {
                permittedSubclasses = new HashSet<DotName>(permittedSubclassesCount);
                for (int j = 0; j < permittedSubclassesCount; ++j) {
                    permittedSubclasses.add(this.nameTable[stream.readPackedU32()]);
                }
            }
        }
        final int size = stream.readPackedU32();
        final Map<DotName, List<AnnotationInstance>> annotations = (size > 0) ? new HashMap<DotName, List<AnnotationInstance>>(size) : Collections.emptyMap();
        final ClassInfo clazz = new ClassInfo(name, superType, flags, interfaceTypes);
        clazz.setHasNoArgsConstructor(hasNoArgsConstructor);
        clazz.setTypeParameters(typeParameters);
        if (hasNesting) {
            clazz.setEnclosingMethod(enclosingMethod);
            clazz.setInnerClassInfo(enclosingClass, simpleName, this.version >= 9);
        }
        if (memberClasses != null) {
            clazz.setMemberClasses(memberClasses);
        }
        if (permittedSubclasses != null) {
            clazz.setPermittedSubclasses(permittedSubclasses);
        }
        final FieldInternal[] fields = this.readClassFields(stream, clazz);
        clazz.setFieldArray(fields);
        if (this.version >= 10) {
            clazz.setFieldPositionArray(this.byteTable[stream.readPackedU32()]);
        }
        final MethodInternal[] methods = this.readClassMethods(stream, clazz);
        clazz.setMethodArray(methods);
        if (this.version >= 10) {
            clazz.setMethodPositionArray(this.byteTable[stream.readPackedU32()]);
        }
        if (this.version >= 10) {
            final RecordComponentInternal[] recordComponents = this.readClassRecordComponents(stream, clazz);
            clazz.setRecordComponentArray(recordComponents);
            clazz.setRecordComponentPositionArray(this.byteTable[stream.readPackedU32()]);
        }
        for (int k = 0; k < size; ++k) {
            final List<AnnotationInstance> instances = this.convertToList(this.readAnnotations(stream, clazz));
            if (instances.size() > 0) {
                final DotName annotationName = instances.get(0).name();
                annotations.put(annotationName, instances);
                this.addToMaster(masterAnnotations, annotationName, instances);
            }
        }
        clazz.setAnnotations(annotations);
        return clazz;
    }
    
    private ModuleInfo readModuleEntry(final PackedDataInputStream stream, final ClassInfo moduleInfoClass) throws IOException {
        final DotName moduleName = this.nameTable[stream.readPackedU32()];
        final short moduleFlags = (short)stream.readPackedU32();
        final String moduleVersion = this.stringTable[stream.readPackedU32()];
        final DotName mainClass = this.nameTable[stream.readPackedU32()];
        final ModuleInfo module = new ModuleInfo(moduleInfoClass, moduleName, moduleFlags, moduleVersion);
        module.setMainClass(mainClass);
        final int requiredCount = stream.readPackedU32();
        final List<ModuleInfo.RequiredModuleInfo> requires = Utils.listOfCapacity(requiredCount);
        for (int i = 0; i < requiredCount; ++i) {
            final DotName name = this.nameTable[stream.readPackedU32()];
            final short flags = (short)stream.readPackedU32();
            final String version = this.stringTable[stream.readPackedU32()];
            requires.add(new ModuleInfo.RequiredModuleInfo(name, flags, version));
        }
        module.setRequires(requires);
        final int exportedCount = stream.readPackedU32();
        final List<ModuleInfo.ExportedPackageInfo> exports = Utils.listOfCapacity(exportedCount);
        for (int j = 0; j < exportedCount; ++j) {
            final DotName source = this.nameTable[stream.readPackedU32()];
            final short flags2 = (short)stream.readPackedU32();
            final List<DotName> targets = this.readDotNames(stream);
            exports.add(new ModuleInfo.ExportedPackageInfo(source, flags2, targets));
        }
        module.setExports(exports);
        module.setUses(this.readDotNames(stream));
        final int openedCount = stream.readPackedU32();
        final List<ModuleInfo.OpenedPackageInfo> opens = Utils.listOfCapacity(openedCount);
        for (int k = 0; k < openedCount; ++k) {
            final DotName source2 = this.nameTable[stream.readPackedU32()];
            final short flags3 = (short)stream.readPackedU32();
            final List<DotName> targets2 = this.readDotNames(stream);
            opens.add(new ModuleInfo.OpenedPackageInfo(source2, flags3, targets2));
        }
        module.setOpens(opens);
        final int providedCount = stream.readPackedU32();
        final List<ModuleInfo.ProvidedServiceInfo> provides = Utils.listOfCapacity(providedCount);
        for (int l = 0; l < providedCount; ++l) {
            final DotName service = this.nameTable[stream.readPackedU32()];
            final List<DotName> providers = this.readDotNames(stream);
            provides.add(new ModuleInfo.ProvidedServiceInfo(service, providers));
        }
        module.setProvides(provides);
        module.setPackages(this.readDotNames(stream));
        return module;
    }
    
    private List<DotName> readDotNames(final PackedDataInputStream stream) throws IOException {
        final int size = stream.readPackedU32();
        final List<DotName> names = Utils.listOfCapacity(size);
        for (int i = 0; i < size; ++i) {
            names.add(this.nameTable[stream.readPackedU32()]);
        }
        return names;
    }
    
    private void addToMaster(final Map<DotName, List<AnnotationInstance>> masterAnnotations, final DotName name, final List<AnnotationInstance> annotations) {
        final List<AnnotationInstance> entry = masterAnnotations.get(name);
        if (entry == null) {
            masterAnnotations.put(name, new ArrayList<AnnotationInstance>(annotations));
            return;
        }
        entry.addAll(annotations);
    }
    
    private List<AnnotationInstance> convertToList(final AnnotationInstance[] annotationInstances) {
        if (annotationInstances.length == 0) {
            return Collections.emptyList();
        }
        return new ImmutableArrayList<AnnotationInstance>(annotationInstances);
    }
    
    private void addClassToMap(final HashMap<DotName, List<ClassInfo>> map, final DotName name, final ClassInfo currentClass) {
        List<ClassInfo> list = map.get(name);
        if (list == null) {
            list = new ArrayList<ClassInfo>();
            map.put(name, list);
        }
        list.add(currentClass);
    }
    
    private FieldInternal[] readClassFields(final PackedDataInputStream stream, final ClassInfo clazz) throws IOException {
        final int len = stream.readPackedU32();
        final FieldInternal[] fields = (len > 0) ? new FieldInternal[len] : FieldInternal.EMPTY_ARRAY;
        for (int i = 0; i < len; ++i) {
            final FieldInternal field = this.fieldTable[stream.readPackedU32()];
            this.updateAnnotationTargetInfo(field.annotationArray(), clazz);
            fields[i] = field;
        }
        return fields;
    }
    
    private RecordComponentInternal[] readClassRecordComponents(final PackedDataInputStream stream, final ClassInfo clazz) throws IOException {
        final int len = stream.readPackedU32();
        final RecordComponentInternal[] recordComponents = (len > 0) ? new RecordComponentInternal[len] : RecordComponentInternal.EMPTY_ARRAY;
        for (int i = 0; i < len; ++i) {
            final RecordComponentInternal recordComponent = this.recordComponentTable[stream.readPackedU32()];
            this.updateAnnotationTargetInfo(recordComponent.annotationArray(), clazz);
            recordComponents[i] = recordComponent;
        }
        return recordComponents;
    }
    
    private MethodInternal[] readClassMethods(final PackedDataInputStream stream, final ClassInfo clazz) throws IOException {
        final int len = stream.readPackedU32();
        final MethodInternal[] methods = (len > 0) ? new MethodInternal[len] : MethodInternal.EMPTY_ARRAY;
        for (int i = 0; i < len; ++i) {
            final MethodInternal method = this.methodTable[stream.readPackedU32()];
            this.updateAnnotationTargetInfo(method.annotationArray(), clazz);
            methods[i] = method;
            if (this.version < 11 && method.parameterTypesArray().length == 0 && Arrays.equals(Utils.INIT_METHOD_NAME, method.nameBytes())) {
                clazz.setHasNoArgsConstructor(true);
            }
        }
        return methods;
    }
    
    private void updateAnnotationTargetInfo(final AnnotationInstance[] annotations, final ClassInfo clazz) {
        for (final AnnotationInstance annotation : annotations) {
            AnnotationTarget target = annotation.target();
            if (target instanceof TypeTarget) {
                target = ((TypeTarget)target).enclosingTarget();
            }
            if (target instanceof MethodInfo) {
                ((MethodInfo)target).setClassInfo(clazz);
            }
            else if (target instanceof MethodParameterInfo) {
                ((MethodParameterInfo)target).method().setClassInfo(clazz);
            }
            else if (target instanceof FieldInfo) {
                ((FieldInfo)target).setClassInfo(clazz);
            }
            else if (target instanceof RecordComponentInfo) {
                ((RecordComponentInfo)target).setClassInfo(clazz);
            }
        }
    }
    
    private ClassInfo.EnclosingMethodInfo readEnclosingMethod(final PackedDataInputStream stream) throws IOException {
        if (this.version < 9 && stream.readUnsignedByte() != 1) {
            return null;
        }
        final String eName = this.stringTable[stream.readPackedU32()];
        final DotName eClass = this.nameTable[stream.readPackedU32()];
        final Type returnType = this.typeTable[stream.readPackedU32()];
        final Type[] parameters = this.typeListTable[stream.readPackedU32()];
        return new ClassInfo.EnclosingMethodInfo(eName, returnType, parameters, eClass);
    }
    
    private Index readClasses(final PackedDataInputStream stream, final int annotationsSize, final int implementorsSize, final int subinterfacesSize, final int subclassesSize) throws IOException {
        final int classesSize = stream.readPackedU32();
        final HashMap<DotName, ClassInfo> classes = new HashMap<DotName, ClassInfo>(classesSize);
        final HashMap<DotName, List<ClassInfo>> subclasses = new HashMap<DotName, List<ClassInfo>>(subclassesSize);
        final HashMap<DotName, List<ClassInfo>> subinterfaces = new HashMap<DotName, List<ClassInfo>>(subinterfacesSize);
        final HashMap<DotName, List<ClassInfo>> implementors = new HashMap<DotName, List<ClassInfo>>(implementorsSize);
        final HashMap<DotName, List<AnnotationInstance>> masterAnnotations = new HashMap<DotName, List<AnnotationInstance>>(annotationsSize);
        for (int i = 0; i < classesSize; ++i) {
            final ClassInfo clazz = this.readClassEntry(stream, masterAnnotations);
            this.addClassToMap(subclasses, clazz.superName(), clazz);
            for (final Type interfaceType : clazz.interfaceTypeArray()) {
                if (Modifier.isInterface(clazz.flags())) {
                    this.addClassToMap(subinterfaces, interfaceType.name(), clazz);
                }
                this.addClassToMap(implementors, interfaceType.name(), clazz);
            }
            classes.put(clazz.name(), clazz);
        }
        Map<DotName, List<ClassInfo>> users = null;
        if (this.version >= 10) {
            users = new HashMap<DotName, List<ClassInfo>>(this.users.size());
            for (final Map.Entry<DotName, Set<DotName>> entry : this.users.entrySet()) {
                final List<ClassInfo> usedBy = new ArrayList<ClassInfo>(entry.getValue().size());
                users.put(entry.getKey(), usedBy);
                for (final DotName usedByName : entry.getValue()) {
                    usedBy.add(classes.get(usedByName));
                }
            }
        }
        else {
            users = Collections.emptyMap();
        }
        final Map<DotName, ModuleInfo> modules = (this.version >= 10) ? this.readModules(stream, masterAnnotations) : Collections.emptyMap();
        return Index.create(masterAnnotations, subclasses, subinterfaces, implementors, classes, modules, users);
    }
    
    private Map<DotName, ModuleInfo> readModules(final PackedDataInputStream stream, final Map<DotName, List<AnnotationInstance>> masterAnnotations) throws IOException {
        final int modulesSize = stream.readPackedU32();
        final Map<DotName, ModuleInfo> modules = (modulesSize > 0) ? new HashMap<DotName, ModuleInfo>(modulesSize) : Collections.emptyMap();
        for (int i = 0; i < modulesSize; ++i) {
            final ClassInfo clazz = this.readClassEntry(stream, masterAnnotations);
            final ModuleInfo module = this.readModuleEntry(stream, clazz);
            modules.put(module.name(), module);
        }
        return modules;
    }
}
