// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import java.util.Map;
import java.io.IOException;
import java.io.BufferedOutputStream;
import java.util.TreeMap;
import java.util.HashMap;
import java.io.OutputStream;

final class IndexWriterV2 extends IndexWriterImpl
{
    static final int MIN_VERSION = 6;
    static final int MAX_VERSION = 12;
    private static final int MAGIC = -1161945323;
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
    private static final int NO_ENCLOSING_METHOD = 0;
    private static final int NO_NESTING = 0;
    private static final int HAS_NESTING = 1;
    private final OutputStream out;
    private final int version;
    private NameTable names;
    private HashMap<DotName, Integer> nameTable;
    private TreeMap<String, DotName> sortedNameTable;
    private ReferenceTable<AnnotationInstance> annotationTable;
    private ReferenceTable<Type> typeTable;
    private ReferenceTable<Type[]> typeListTable;
    
    IndexWriterV2(final OutputStream out, final int version) {
        this.out = out;
        this.version = version;
    }
    
    @Override
    int write(final Index index) throws IOException {
        if (this.version < 6 || this.version > 12) {
            throw new UnsupportedVersion("Can't write index version " + this.version + "; this IndexWriterV2 only supports index versions " + 6 + "-" + 12);
        }
        final PackedDataOutputStream stream = new PackedDataOutputStream(new BufferedOutputStream(this.out));
        stream.writeInt(-1161945323);
        stream.writeByte(this.version);
        stream.writePackedU32(index.annotations.size());
        stream.writePackedU32(index.implementors.size());
        if (this.version >= 11) {
            stream.writePackedU32(index.subinterfaces.size());
        }
        stream.writePackedU32(index.subclasses.size());
        if (this.version >= 10) {
            stream.writePackedU32(index.users.size());
        }
        this.buildTables(index);
        this.writeByteTable(stream);
        this.writeStringTable(stream);
        this.writeNameTable(stream);
        stream.writePackedU32(this.typeTable.size());
        stream.writePackedU32(this.typeListTable.size());
        stream.writePackedU32(this.annotationTable.size());
        this.writeTypeTable(stream);
        this.writeTypeListTable(stream);
        if (this.version >= 10) {
            this.writeUsersTable(stream, index.users);
        }
        this.writeMethodTable(stream);
        this.writeFieldTable(stream);
        if (this.version >= 10) {
            this.writeRecordComponentTable(stream);
        }
        this.writeClasses(stream, index);
        if (this.version >= 10) {
            this.writeModules(stream, index);
        }
        stream.flush();
        return stream.size();
    }
    
    private void writeUsersTable(final PackedDataOutputStream stream, final Map<DotName, ClassInfo[]> users) throws IOException {
        for (final Map.Entry<DotName, ClassInfo[]> entry : users.entrySet()) {
            this.writeUsersSet(stream, entry.getKey(), entry.getValue());
        }
    }
    
    private void writeUsersSet(final PackedDataOutputStream stream, final DotName user, final ClassInfo[] uses) throws IOException {
        stream.writePackedU32(this.positionOf(user));
        stream.writePackedU32(uses.length);
        for (final ClassInfo use : uses) {
            stream.writePackedU32(this.positionOf(use.name()));
        }
    }
    
    private void writeStringTable(final PackedDataOutputStream stream) throws IOException {
        final StrongInternPool<String> stringPool = this.names.stringPool();
        stream.writePackedU32(stringPool.size());
        for (final String string : stringPool) {
            stream.writeUTF(string);
        }
    }
    
    private void writeByteTable(final PackedDataOutputStream stream) throws IOException {
        final StrongInternPool<byte[]> bytePool = this.names.bytePool();
        stream.writePackedU32(bytePool.size());
        for (final byte[] bytes : bytePool) {
            stream.writePackedU32(bytes.length);
            stream.write(bytes);
        }
    }
    
    private void writeTypeTable(final PackedDataOutputStream stream) throws IOException {
        final List<Type> types = this.typeTable.list();
        for (final Type type : types) {
            this.writeTypeEntry(stream, type);
        }
    }
    
    private void writeTypeListTable(final PackedDataOutputStream stream) throws IOException {
        final List<Type[]> typeLists = this.typeListTable.list();
        for (final Type[] types : typeLists) {
            if (this.markWritten(types)) {
                this.writeTypeListEntry(stream, types);
            }
        }
    }
    
    private void writeTypeListEntry(final PackedDataOutputStream stream, final Type[] types) throws IOException {
        stream.writePackedU32(types.length);
        for (final Type type : types) {
            stream.writePackedU32(this.positionOf(type));
        }
    }
    
    private void writeMethodTable(final PackedDataOutputStream stream) throws IOException {
        final StrongInternPool<MethodInternal> methodPool = this.names.methodPool();
        stream.writePackedU32(methodPool.size());
        final Iterator<MethodInternal> iterator = methodPool.iterator();
        while (iterator.hasNext()) {
            this.writeMethodEntry(stream, iterator.next());
        }
    }
    
    private void writeFieldTable(final PackedDataOutputStream stream) throws IOException {
        final StrongInternPool<FieldInternal> fieldPool = this.names.fieldPool();
        stream.writePackedU32(fieldPool.size());
        final Iterator<FieldInternal> iterator = fieldPool.iterator();
        while (iterator.hasNext()) {
            this.writeFieldEntry(stream, iterator.next());
        }
    }
    
    private void writeRecordComponentTable(final PackedDataOutputStream stream) throws IOException {
        final StrongInternPool<RecordComponentInternal> recordComponentPool = this.names.recordComponentPool();
        stream.writePackedU32(recordComponentPool.size());
        final Iterator<RecordComponentInternal> iterator = recordComponentPool.iterator();
        while (iterator.hasNext()) {
            this.writeRecordComponentEntry(stream, iterator.next());
        }
    }
    
    private void writeFieldEntry(final PackedDataOutputStream stream, final FieldInternal field) throws IOException {
        stream.writePackedU32(this.positionOf(field.nameBytes()));
        stream.writePackedU32(field.flags());
        stream.writePackedU32(this.positionOf(field.type()));
        this.writeAnnotations(stream, field.annotationArray());
    }
    
    private void writeRecordComponentEntry(final PackedDataOutputStream stream, final RecordComponentInternal recordComponent) throws IOException {
        stream.writePackedU32(this.positionOf(recordComponent.nameBytes()));
        stream.writePackedU32(this.positionOf(recordComponent.type()));
        this.writeAnnotations(stream, recordComponent.annotationArray());
    }
    
    private void writeMethodEntry(final PackedDataOutputStream stream, final MethodInternal method) throws IOException {
        stream.writePackedU32(this.positionOf(method.nameBytes()));
        stream.writePackedU32(method.flags());
        stream.writePackedU32(this.positionOf(method.typeParameterArray()));
        final Type receiverType = method.receiverTypeField();
        stream.writePackedU32((receiverType == null) ? 0 : this.positionOf(receiverType));
        stream.writePackedU32(this.positionOf(method.returnType()));
        stream.writePackedU32(this.positionOf(method.parameterTypesArray()));
        if (this.version >= 11) {
            stream.writePackedU32(this.positionOf(method.descriptorParameterTypesArray()));
        }
        stream.writePackedU32(this.positionOf(method.exceptionArray()));
        if (this.version >= 7) {
            final AnnotationValue defaultValue = method.defaultValue();
            stream.writeByte((defaultValue != null) ? 1 : 0);
            if (defaultValue != null) {
                this.writeAnnotationValue(stream, defaultValue);
            }
        }
        if (this.version >= 8) {
            final byte[][] parameterNamesBytes = method.parameterNamesBytes();
            stream.writePackedU32(parameterNamesBytes.length);
            for (final byte[] parameterName : parameterNamesBytes) {
                stream.writePackedU32(this.positionOf(parameterName));
            }
        }
        this.writeAnnotations(stream, method.annotationArray());
    }
    
    private void writeAnnotation(final PackedDataOutputStream stream, final AnnotationInstance instance) throws IOException {
        stream.writePackedU32(this.positionOf(instance.name()));
        final AnnotationTarget target = instance.target();
        this.writeAnnotationTarget(stream, target);
        this.writeAnnotationValues(stream, instance.values());
        if (this.version >= 11) {
            stream.writeBoolean(instance.runtimeVisible());
        }
    }
    
    private void writeAnnotationTarget(final PackedDataOutputStream stream, final AnnotationTarget target) throws IOException {
        if (target instanceof FieldInfo) {
            stream.writeByte(1);
        }
        else if (target instanceof MethodInfo) {
            stream.writeByte(2);
        }
        else if (target instanceof MethodParameterInfo) {
            final MethodParameterInfo param = (MethodParameterInfo)target;
            stream.writeByte(3);
            stream.writePackedU32(param.position());
        }
        else if (target instanceof ClassInfo) {
            stream.writeByte(4);
        }
        else if (target instanceof TypeTarget) {
            this.writeTypeTarget(stream, (TypeTarget)target);
        }
        else if (target instanceof RecordComponentInfo) {
            stream.writeByte(11);
        }
        else {
            if (target != null) {
                throw new IllegalStateException("Unknown target");
            }
            stream.writeByte(0);
        }
    }
    
    private void writeTypeTarget(final PackedDataOutputStream stream, final TypeTarget typeTarget) throws IOException {
        switch (typeTarget.usage()) {
            case EMPTY: {
                this.writeTypeTargetFields(stream, (byte)5, typeTarget);
                stream.writeByte(typeTarget.asEmpty().isReceiver() ? 1 : 0);
                break;
            }
            case CLASS_EXTENDS: {
                this.writeTypeTargetFields(stream, (byte)6, typeTarget);
                stream.writePackedU32(typeTarget.asClassExtends().position());
                break;
            }
            case METHOD_PARAMETER: {
                this.writeTypeTargetFields(stream, (byte)9, typeTarget);
                stream.writePackedU32(typeTarget.asMethodParameterType().position());
                break;
            }
            case TYPE_PARAMETER: {
                this.writeTypeTargetFields(stream, (byte)7, typeTarget);
                stream.writePackedU32(typeTarget.asTypeParameter().position());
                break;
            }
            case TYPE_PARAMETER_BOUND: {
                this.writeTypeTargetFields(stream, (byte)8, typeTarget);
                stream.writePackedU32(typeTarget.asTypeParameterBound().position());
                stream.writePackedU32(typeTarget.asTypeParameterBound().boundPosition());
                break;
            }
            case THROWS: {
                this.writeTypeTargetFields(stream, (byte)10, typeTarget);
                stream.writePackedU32(typeTarget.asThrows().position());
                break;
            }
        }
    }
    
    private void writeTypeTargetFields(final PackedDataOutputStream stream, final byte tag, final TypeTarget target) throws IOException {
        stream.writeByte(tag);
        final Type type = target.target();
        stream.writePackedU32((type == null) ? 0 : this.positionOf(type));
    }
    
    private void writeNameTable(final PackedDataOutputStream stream) throws IOException {
        stream.writePackedU32(this.nameTable.size());
        int pos = 1;
        for (final Map.Entry<String, DotName> entry : this.sortedNameTable.entrySet()) {
            this.nameTable.put(entry.getValue(), pos);
            final DotName name = entry.getValue();
            assert name.isComponentized();
            if (this.version >= 11) {
                final int prefixPosition = (name.prefix() == null) ? 0 : this.positionOf(name.prefix());
                final int prefixOffset = (prefixPosition == 0) ? 0 : (pos - prefixPosition);
                final int prefixOffsetToWrite = prefixOffset << 1 | (name.isInner() ? 1 : 0);
                stream.writePackedU32(prefixOffsetToWrite);
                stream.writePackedU32(this.positionOf(name.local()));
            }
            else {
                int nameDepth = 0;
                for (DotName prefix = name.prefix(); prefix != null; prefix = prefix.prefix()) {
                    ++nameDepth;
                }
                nameDepth = (nameDepth << 1 | (name.isInner() ? 1 : 0));
                stream.writePackedU32(nameDepth);
                stream.writePackedU32(this.positionOf(name.local()));
            }
            ++pos;
        }
    }
    
    private int positionOf(final String string) {
        final int pos = this.names.positionOf(string);
        if (pos < 1) {
            throw new IllegalStateException("Intern tables incomplete");
        }
        return pos;
    }
    
    private int positionOf(final byte[] bytes) {
        final int pos = this.names.positionOf(bytes);
        if (pos < 1) {
            throw new IllegalStateException("Intern tables incomplete");
        }
        return pos;
    }
    
    private int positionOf(final MethodInternal method) {
        final int pos = this.names.positionOf(method);
        if (pos < 1) {
            throw new IllegalStateException("Intern tables incomplete");
        }
        return pos;
    }
    
    private int positionOf(final FieldInternal field) {
        final int pos = this.names.positionOf(field);
        if (pos < 1) {
            throw new IllegalStateException("Intern tables incomplete");
        }
        return pos;
    }
    
    private int positionOf(final RecordComponentInternal recordComponent) {
        final int pos = this.names.positionOf(recordComponent);
        if (pos < 1) {
            throw new IllegalStateException("Intern tables incomplete");
        }
        return pos;
    }
    
    private int positionOf(final DotName className) {
        final Integer i = this.nameTable.get(className);
        if (i == null) {
            throw new IllegalStateException("Class not found in class table: " + className);
        }
        return i;
    }
    
    private int positionOf(final Type type) {
        return this.typeTable.positionOf(type);
    }
    
    private int positionOf(final Type[] types) {
        return this.typeListTable.positionOf(types);
    }
    
    private int positionOf(final AnnotationInstance instance) {
        return this.annotationTable.positionOf(instance);
    }
    
    private boolean markWritten(final Type[] types) {
        return this.typeListTable.markWritten(types);
    }
    
    private boolean markWritten(final AnnotationInstance annotation) {
        return this.annotationTable.markWritten(annotation);
    }
    
    private void writeClasses(final PackedDataOutputStream stream, final Index index) throws IOException {
        final Collection<ClassInfo> classes = index.getKnownClasses();
        stream.writePackedU32(classes.size());
        for (final ClassInfo clazz : classes) {
            this.writeClassEntry(stream, clazz);
        }
    }
    
    private void writeModules(final PackedDataOutputStream stream, final Index index) throws IOException {
        final Collection<ModuleInfo> modules = index.getKnownModules();
        stream.writePackedU32(modules.size());
        this.addClassName(DotName.createSimple("module-info"));
        for (final ModuleInfo module : modules) {
            this.writeClassEntry(stream, module.moduleInfoClass());
            this.writeModuleEntry(stream, module);
        }
    }
    
    private void writeClassEntry(final PackedDataOutputStream stream, final ClassInfo clazz) throws IOException {
        stream.writePackedU32(this.positionOf(clazz.name()));
        stream.writePackedU32(clazz.flags());
        if (this.version >= 11) {
            stream.writeBoolean(clazz.hasNoArgsConstructor());
        }
        stream.writePackedU32((clazz.superClassType() == null) ? 0 : this.positionOf(clazz.superClassType()));
        stream.writePackedU32(this.positionOf(clazz.typeParameterArray()));
        stream.writePackedU32(this.positionOf(clazz.interfaceTypeArray()));
        final ClassInfo.EnclosingMethodInfo enclosingMethod = clazz.enclosingMethod();
        final boolean hasNesting = clazz.nestingType() != ClassInfo.NestingType.TOP_LEVEL;
        if (this.version >= 9) {
            int mask = 0;
            if (hasNesting) {
                mask = (((enclosingMethod != null) ? 2 : 0) | 0x1);
            }
            stream.writeByte(mask);
        }
        if (hasNesting || this.version < 9) {
            final DotName enclosingClass = clazz.enclosingClass();
            final String simpleName = clazz.nestingSimpleName();
            stream.writePackedU32((enclosingClass == null) ? 0 : this.positionOf(enclosingClass));
            stream.writePackedU32((simpleName == null) ? 0 : this.positionOf(simpleName));
            if (enclosingMethod == null) {
                if (this.version < 9) {
                    stream.writeByte(0);
                }
            }
            else {
                if (this.version < 9) {
                    stream.writeByte(1);
                }
                stream.writePackedU32(this.positionOf(enclosingMethod.name()));
                stream.writePackedU32(this.positionOf(enclosingMethod.enclosingClass()));
                stream.writePackedU32(this.positionOf(enclosingMethod.returnType()));
                stream.writePackedU32(this.positionOf(enclosingMethod.parametersArray()));
            }
        }
        if (this.version >= 11) {
            stream.writePackedU32(clazz.memberClasses().size());
            for (final DotName memberClass : clazz.memberClasses()) {
                stream.writePackedU32(this.positionOf(memberClass));
            }
        }
        if (this.version >= 12) {
            stream.writePackedU32(clazz.permittedSubclasses().size());
            for (final DotName permittedSubclass : clazz.permittedSubclasses()) {
                stream.writePackedU32(this.positionOf(permittedSubclass));
            }
        }
        stream.writePackedU32(clazz.annotationsMap().size());
        final FieldInternal[] fields = clazz.fieldArray();
        stream.writePackedU32(fields.length);
        for (final FieldInternal field : fields) {
            stream.writePackedU32(this.positionOf(field));
        }
        if (this.version >= 10) {
            stream.writePackedU32(this.positionOf(clazz.fieldPositionArray()));
        }
        final MethodInternal[] methods = clazz.methodArray();
        stream.writePackedU32(methods.length);
        for (final MethodInternal method : methods) {
            stream.writePackedU32(this.positionOf(method));
        }
        if (this.version >= 10) {
            stream.writePackedU32(this.positionOf(clazz.methodPositionArray()));
        }
        if (this.version >= 10) {
            final RecordComponentInternal[] recordComponents = clazz.recordComponentArray();
            stream.writePackedU32(recordComponents.length);
            for (final RecordComponentInternal recordComponent : recordComponents) {
                stream.writePackedU32(this.positionOf(recordComponent));
            }
            stream.writePackedU32(this.positionOf(clazz.recordComponentPositionArray()));
        }
        final Set<Map.Entry<DotName, List<AnnotationInstance>>> entrySet = clazz.annotationsMap().entrySet();
        for (final Map.Entry<DotName, List<AnnotationInstance>> entry : entrySet) {
            this.writeAnnotations(stream, entry.getValue());
        }
    }
    
    private void writeModuleEntry(final PackedDataOutputStream stream, final ModuleInfo module) throws IOException {
        stream.writePackedU32(this.positionOf(module.name()));
        stream.writePackedU32(module.flags());
        stream.writePackedU32((module.version() == null) ? 0 : this.positionOf(module.version()));
        stream.writePackedU32((module.mainClass() == null) ? 0 : this.positionOf(module.mainClass()));
        final List<ModuleInfo.RequiredModuleInfo> requires = module.requiresList();
        stream.writePackedU32(requires.size());
        for (final ModuleInfo.RequiredModuleInfo required : requires) {
            stream.writePackedU32(this.positionOf(required.name()));
            stream.writePackedU32(required.flags());
            stream.writePackedU32((required.version() == null) ? 0 : this.positionOf(required.version()));
        }
        final List<ModuleInfo.ExportedPackageInfo> exports = module.exportsList();
        stream.writePackedU32(exports.size());
        for (final ModuleInfo.ExportedPackageInfo exported : exports) {
            stream.writePackedU32(this.positionOf(exported.source()));
            stream.writePackedU32(exported.flags());
            this.writeDotNames(stream, exported.targetsList());
        }
        this.writeDotNames(stream, module.usesList());
        final List<ModuleInfo.OpenedPackageInfo> opens = module.opensList();
        stream.writePackedU32(opens.size());
        for (final ModuleInfo.OpenedPackageInfo opened : opens) {
            stream.writePackedU32(this.positionOf(opened.source()));
            stream.writePackedU32(opened.flags());
            this.writeDotNames(stream, opened.targetsList());
        }
        final List<ModuleInfo.ProvidedServiceInfo> provides = module.providesList();
        stream.writePackedU32(provides.size());
        for (final ModuleInfo.ProvidedServiceInfo provided : provides) {
            stream.writePackedU32(this.positionOf(provided.service()));
            this.writeDotNames(stream, provided.providersList());
        }
        this.writeDotNames(stream, module.packagesList());
    }
    
    private void writeDotNames(final PackedDataOutputStream stream, final List<DotName> names) throws IOException {
        stream.writePackedU32(names.size());
        for (final DotName name : names) {
            stream.writePackedU32(this.positionOf(name));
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
            stream.writePackedU32(this.positionOf(value.asClass()));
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
            for (final AnnotationValue anArray : array) {
                this.writeAnnotationValue(stream, anArray);
            }
        }
        else if (value instanceof AnnotationValue.NestedAnnotation) {
            final AnnotationInstance instance = value.asNested();
            stream.writeByte(13);
            this.writeReferenceOrFull(stream, instance);
        }
    }
    
    private void writeReference(final PackedDataOutputStream stream, final Type type, final boolean nullable) throws IOException {
        if (nullable && type == null) {
            stream.writePackedU32(0);
            return;
        }
        stream.writePackedU32(this.positionOf(type));
    }
    
    private void writeAnnotations(final PackedDataOutputStream stream, final AnnotationInstance[] annotations) throws IOException {
        if (this.version >= 11) {
            stream.writePackedU32(annotations.length);
            for (final AnnotationInstance annotation : annotations) {
                this.writeReferenceOrFull(stream, annotation);
            }
        }
        else {
            int count = 0;
            for (final AnnotationInstance annotation2 : annotations) {
                if (annotation2.runtimeVisible()) {
                    ++count;
                }
            }
            stream.writePackedU32(count);
            if (count > 0) {
                for (final AnnotationInstance annotation2 : annotations) {
                    if (annotation2.runtimeVisible()) {
                        this.writeReferenceOrFull(stream, annotation2);
                    }
                }
            }
        }
    }
    
    private void writeAnnotations(final PackedDataOutputStream stream, final Collection<AnnotationInstance> annotations) throws IOException {
        if (annotations.isEmpty()) {
            this.writeAnnotations(stream, AnnotationInstance.EMPTY_ARRAY);
        }
        else {
            this.writeAnnotations(stream, annotations.toArray(new AnnotationInstance[annotations.size()]));
        }
    }
    
    private void writeReferenceOrFull(final PackedDataOutputStream stream, final AnnotationInstance annotation) throws IOException {
        stream.writePackedU32(this.positionOf(annotation));
        if (this.markWritten(annotation)) {
            this.writeAnnotation(stream, annotation);
        }
    }
    
    private void writeReferenceOrFull(final PackedDataOutputStream stream, final Type[] types) throws IOException {
        stream.writePackedU32(this.positionOf(types));
        if (this.markWritten(types)) {
            this.writeTypeListEntry(stream, types);
        }
    }
    
    private void writeTypeEntry(final PackedDataOutputStream stream, final Type type) throws IOException {
        if (this.version < 11 && type.kind() == Type.Kind.TYPE_VARIABLE_REFERENCE) {
            stream.writeByte(Type.Kind.UNRESOLVED_TYPE_VARIABLE.ordinal());
        }
        else {
            stream.writeByte(type.kind().ordinal());
        }
        switch (type.kind()) {
            case CLASS: {
                stream.writePackedU32(this.positionOf(type.name()));
                break;
            }
            case ARRAY: {
                final ArrayType arrayType = type.asArrayType();
                stream.writePackedU32(arrayType.dimensions());
                this.writeReference(stream, arrayType.component(), false);
                break;
            }
            case PRIMITIVE: {
                stream.writeByte(type.asPrimitiveType().primitive().ordinal());
            }
            case TYPE_VARIABLE: {
                final TypeVariable typeVariable = type.asTypeVariable();
                stream.writePackedU32(this.positionOf(typeVariable.identifier()));
                this.writeReferenceOrFull(stream, typeVariable.boundArray());
                break;
            }
            case UNRESOLVED_TYPE_VARIABLE: {
                stream.writePackedU32(this.positionOf(type.asUnresolvedTypeVariable().identifier()));
                break;
            }
            case WILDCARD_TYPE: {
                final WildcardType wildcardType = type.asWildcardType();
                stream.writePackedU32(wildcardType.isExtends() ? 1 : 0);
                final boolean hasImplicitBound = wildcardType.hasImplicitObjectBound();
                this.writeReference(stream, hasImplicitBound ? null : wildcardType.bound(), hasImplicitBound);
                break;
            }
            case PARAMETERIZED_TYPE: {
                final ParameterizedType parameterizedType = type.asParameterizedType();
                final Type owner = parameterizedType.owner();
                stream.writePackedU32(this.positionOf(parameterizedType.name()));
                this.writeReference(stream, owner, true);
                this.writeReferenceOrFull(stream, parameterizedType.argumentsArray());
                break;
            }
            case TYPE_VARIABLE_REFERENCE: {
                if (this.version < 11) {
                    stream.writePackedU32(this.positionOf(type.asTypeVariableReference().identifier()));
                    break;
                }
                final TypeVariableReference reference = type.asTypeVariableReference();
                stream.writePackedU32(this.positionOf(reference.identifier()));
                stream.writePackedU32(this.positionOf(reference.follow()));
                if (this.version >= 12) {
                    stream.writePackedU32(this.positionOf(reference.internalClassName()));
                    break;
                }
                break;
            }
        }
        this.writeAnnotations(stream, type.annotationArray());
    }
    
    private void buildTables(final Index index) {
        this.nameTable = new HashMap<DotName, Integer>();
        this.sortedNameTable = new TreeMap<String, DotName>();
        this.annotationTable = new ReferenceTable<AnnotationInstance>();
        this.typeTable = new ReferenceTable<Type>();
        this.typeListTable = new ReferenceTable<Type[]>();
        this.names = new NameTable();
        for (final ClassInfo clazz : index.getKnownClasses()) {
            this.addClass(clazz);
        }
        if (this.version >= 10) {
            for (final ModuleInfo module : index.getKnownModules()) {
                this.addClass(module.moduleInfoClass());
                this.addModule(module);
            }
            if (index.users != null) {
                for (final Map.Entry<DotName, ClassInfo[]> entry : index.users.entrySet()) {
                    this.addClassName(entry.getKey());
                    for (final ClassInfo classInfo : entry.getValue()) {
                        this.addClassName(classInfo.name());
                    }
                }
            }
        }
    }
    
    private void addClass(final ClassInfo clazz) {
        this.addClassName(clazz.name());
        if (clazz.superName() != null) {
            this.addClassName(clazz.superName());
        }
        this.addTypeList(clazz.typeParameterArray());
        this.addTypeList(clazz.interfaceTypeArray());
        this.addType(clazz.superClassType());
        final DotName enclosingClass = clazz.enclosingClass();
        if (enclosingClass != null) {
            this.addClassName(enclosingClass);
        }
        final String name = clazz.nestingSimpleName();
        if (name != null) {
            this.addString(name);
        }
        this.addEnclosingMethod(clazz.enclosingMethod());
        for (final DotName memberClass : clazz.memberClasses()) {
            this.addClassName(memberClass);
        }
        for (final DotName permittedSubclass : clazz.permittedSubclasses()) {
            this.addClassName(permittedSubclass);
        }
        this.addMethodList(clazz.methodArray());
        this.names.intern(clazz.methodPositionArray());
        this.addFieldList(clazz.fieldArray());
        this.names.intern(clazz.fieldPositionArray());
        this.addRecordComponentList(clazz.recordComponentArray());
        this.names.intern(clazz.recordComponentPositionArray());
        for (final Map.Entry<DotName, List<AnnotationInstance>> entry : clazz.annotationsMap().entrySet()) {
            this.addClassName(entry.getKey());
            for (final AnnotationInstance instance : entry.getValue()) {
                this.addAnnotation(instance);
            }
        }
    }
    
    private void addModule(final ModuleInfo module) {
        this.addClassName(module.name());
        this.addNullableString(module.version());
        final DotName mainClass = module.mainClass();
        if (mainClass != null) {
            this.addClassName(mainClass);
        }
        for (final ModuleInfo.RequiredModuleInfo required : module.requires()) {
            this.addClassName(required.name());
            this.addNullableString(required.version());
        }
        for (final ModuleInfo.ExportedPackageInfo exported : module.exports()) {
            this.addClassName(exported.source());
            this.addClassNames(exported.targets());
        }
        for (final ModuleInfo.OpenedPackageInfo opened : module.opens()) {
            this.addClassName(opened.source());
            this.addClassNames(opened.targets());
        }
        this.addClassNames(module.uses());
        for (final ModuleInfo.ProvidedServiceInfo provided : module.provides()) {
            this.addClassName(provided.service());
            this.addClassNames(provided.providers());
        }
        this.addClassNames(module.packages());
    }
    
    private void addAnnotation(final AnnotationInstance instance) {
        this.addClassName(instance.name());
        for (final AnnotationValue value : instance.values()) {
            this.buildAValueEntries(value);
        }
        this.addAnnotationTarget(instance.target());
        this.annotationTable.addReference(instance);
    }
    
    private void addAnnotationTarget(final AnnotationTarget target) {
    }
    
    private void addFieldList(final FieldInternal[] fields) {
        for (final FieldInternal field : fields) {
            this.deepIntern(field);
        }
    }
    
    private void deepIntern(final FieldInternal field) {
        this.addType(field.type());
        this.names.intern(field.nameBytes());
        this.names.intern(field);
    }
    
    private void addMethodList(final MethodInternal[] methods) {
        for (final MethodInternal method : methods) {
            this.deepIntern(method);
        }
    }
    
    private void deepIntern(final MethodInternal method) {
        this.addType(method.returnType());
        this.addType(method.receiverTypeField());
        this.addTypeList(method.typeParameterArray());
        this.addTypeList(method.parameterTypesArray());
        this.addTypeList(method.descriptorParameterTypesArray());
        this.addTypeList(method.exceptionArray());
        final AnnotationValue defaultValue = method.defaultValue();
        if (defaultValue != null) {
            this.buildAValueEntries(defaultValue);
        }
        for (final byte[] parameterName : method.parameterNamesBytes()) {
            this.names.intern(parameterName);
        }
        this.names.intern(method.nameBytes());
        this.names.intern(method);
    }
    
    private void addRecordComponentList(final RecordComponentInternal[] recordComponents) {
        for (final RecordComponentInternal recordComponent : recordComponents) {
            this.deepIntern(recordComponent);
        }
    }
    
    private void deepIntern(final RecordComponentInternal recordComponent) {
        this.addType(recordComponent.type());
        this.names.intern(recordComponent.nameBytes());
        this.names.intern(recordComponent);
    }
    
    private void addEnclosingMethod(final ClassInfo.EnclosingMethodInfo enclosingMethod) {
        if (enclosingMethod == null) {
            return;
        }
        this.addString(enclosingMethod.name());
        this.addType(enclosingMethod.returnType());
        this.addTypeList(enclosingMethod.parametersArray());
        this.addClassName(enclosingMethod.enclosingClass());
    }
    
    private void addTypeList(final Type[] types) {
        for (final Type type : types) {
            this.addType(type);
        }
        this.typeListTable.addReference(types);
    }
    
    private void addType(final Type type) {
        if (type == null) {
            return;
        }
        switch (type.kind()) {
            case CLASS: {
                this.addClassName(type.asClassType().name());
                break;
            }
            case ARRAY: {
                this.addType(type.asArrayType().component());
                break;
            }
            case TYPE_VARIABLE: {
                final TypeVariable typeVariable = type.asTypeVariable();
                this.addString(typeVariable.identifier());
                this.addTypeList(typeVariable.boundArray());
                break;
            }
            case UNRESOLVED_TYPE_VARIABLE: {
                this.addString(type.asUnresolvedTypeVariable().identifier());
                break;
            }
            case WILDCARD_TYPE: {
                this.addType(type.asWildcardType().bound());
                break;
            }
            case PARAMETERIZED_TYPE: {
                final ParameterizedType parameterizedType = type.asParameterizedType();
                this.addClassName(parameterizedType.name());
                this.addType(parameterizedType.owner());
                this.addTypeList(parameterizedType.argumentsArray());
                break;
            }
            case TYPE_VARIABLE_REFERENCE: {
                this.addString(type.asTypeVariableReference().identifier());
                this.addClassName(type.asTypeVariableReference().internalClassName());
                break;
            }
        }
        for (final AnnotationInstance instance : type.annotationArray()) {
            this.addAnnotation(instance);
        }
        this.typeTable.addReference(type);
    }
    
    private void buildAValueEntries(final AnnotationValue value) {
        this.addString(value.name());
        if (value instanceof AnnotationValue.StringValue) {
            this.addString(value.asString());
        }
        else if (value instanceof AnnotationValue.ClassValue) {
            this.addType(value.asClass());
        }
        else if (value instanceof AnnotationValue.EnumValue) {
            this.addClassName(value.asEnumType());
            this.addString(value.asEnum());
        }
        else if (value instanceof AnnotationValue.ArrayValue) {
            for (final AnnotationValue entry : value.asArray()) {
                this.buildAValueEntries(entry);
            }
        }
        else if (value instanceof AnnotationValue.NestedAnnotation) {
            final AnnotationInstance instance = value.asNested();
            this.addAnnotation(instance);
        }
    }
    
    private String addNullableString(final String name) {
        if (name != null) {
            return this.addString(name);
        }
        return null;
    }
    
    private String addString(final String name) {
        return this.names.intern(name);
    }
    
    private void addClassNames(final List<DotName> names) {
        for (final DotName name : names) {
            this.addClassName(name);
        }
    }
    
    private void addClassName(final DotName name) {
        if (!this.nameTable.containsKey(name)) {
            this.addString(name.local());
            this.nameTable.put(name, null);
            this.sortedNameTable.put(name.toString(), name);
        }
        final DotName prefix = name.prefix();
        if (prefix != null) {
            this.addClassName(prefix);
        }
    }
    
    static class ReferenceEntry
    {
        private int index;
        private boolean written;
        
        ReferenceEntry(final int index) {
            this.index = index;
        }
    }
    
    static class ReferenceTable<T>
    {
        private IdentityHashMap<T, ReferenceEntry> references;
        private List<T> table;
        private int counter;
        
        ReferenceTable() {
            this.references = new IdentityHashMap<T, ReferenceEntry>();
            this.table = new ArrayList<T>();
            this.counter = 1;
        }
        
        void addReference(final T reference) {
            if (this.references.containsKey(reference)) {
                return;
            }
            final int index = this.counter++;
            this.references.put(reference, new ReferenceEntry(index));
            this.table.add(reference);
        }
        
        private ReferenceEntry getReferenceEntry(final T reference) {
            final ReferenceEntry entry = this.references.get(reference);
            if (entry == null) {
                throw new IllegalStateException("Missing in reference table: " + reference);
            }
            return entry;
        }
        
        int positionOf(final T reference) {
            final ReferenceEntry entry = this.getReferenceEntry(reference);
            return entry.index;
        }
        
        boolean markWritten(final T reference) {
            final ReferenceEntry entry = this.getReferenceEntry(reference);
            final boolean ret = entry.written;
            if (!ret) {
                entry.written = true;
            }
            return !ret;
        }
        
        List<T> list() {
            return this.table;
        }
        
        int size() {
            return this.references.size();
        }
    }
}
