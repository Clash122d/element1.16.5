// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jdk14;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.Annotated;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.NativeImageUtil;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AnnotationIntrospector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanDescription;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationContext;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.PropertyName;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonCreator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.PotentialCreator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;

public class JDK14Util
{
    public static String[] getRecordFieldNames(final Class<?> recordType) {
        return RecordAccessor.instance().getRecordFieldNames(recordType);
    }
    
    public static PotentialCreator findCanonicalRecordConstructor(final MapperConfig<?> config, final AnnotatedClass recordClass, final List<PotentialCreator> constructors) {
        final RawTypeName[] recordFields = RecordAccessor.instance().getRecordFields(recordClass.getRawType());
        if (recordFields == null) {
            return null;
        }
        final int argCount = recordFields.length;
        if (argCount == 0) {
            final AnnotatedConstructor defCtor = recordClass.getDefaultConstructor();
            if (defCtor != null) {
                return new PotentialCreator(defCtor, null);
            }
        }
    Label_0056:
        for (final PotentialCreator ctor : constructors) {
            if (ctor.paramCount() != argCount) {
                continue;
            }
            for (int i = 0; i < argCount; ++i) {
                if (!ctor.creator().getRawParameterType(i).equals(recordFields[i].rawType)) {
                    continue Label_0056;
                }
            }
            final PropertyName[] implicits = new PropertyName[argCount];
            for (int j = 0; j < argCount; ++j) {
                implicits[j] = PropertyName.construct(recordFields[j].name);
            }
            return ctor.introspectParamNames(config, implicits);
        }
        throw new IllegalArgumentException("Failed to find the canonical Record constructor of type " + ClassUtil.getTypeDescription(recordClass.getType()));
    }
    
    @Deprecated
    public static AnnotatedConstructor findRecordConstructor(final DeserializationContext ctxt, final BeanDescription beanDesc, final List<String> names) {
        return findRecordConstructor(beanDesc.getClassInfo(), ctxt.getAnnotationIntrospector(), ctxt.getConfig(), names);
    }
    
    @Deprecated
    public static AnnotatedConstructor findRecordConstructor(final AnnotatedClass recordClass, final AnnotationIntrospector intr, final MapperConfig<?> config, final List<String> names) {
        return new CreatorLocator(config, recordClass).locate(names);
    }
    
    static class RecordAccessor
    {
        private final Method RECORD_GET_RECORD_COMPONENTS;
        private final Method RECORD_COMPONENT_GET_NAME;
        private final Method RECORD_COMPONENT_GET_TYPE;
        private static final RecordAccessor INSTANCE;
        private static final RuntimeException PROBLEM;
        
        private RecordAccessor() throws RuntimeException {
            try {
                this.RECORD_GET_RECORD_COMPONENTS = Class.class.getMethod("getRecordComponents", (Class<?>[])new Class[0]);
                final Class<?> c = Class.forName("java.lang.reflect.RecordComponent");
                this.RECORD_COMPONENT_GET_NAME = c.getMethod("getName", (Class<?>[])new Class[0]);
                this.RECORD_COMPONENT_GET_TYPE = c.getMethod("getType", (Class<?>[])new Class[0]);
            }
            catch (final Exception e) {
                throw new RuntimeException(String.format("Failed to access Methods needed to support `java.lang.Record`: (%s) %s", e.getClass().getName(), e.getMessage()), e);
            }
        }
        
        public static RecordAccessor instance() {
            if (RecordAccessor.PROBLEM != null) {
                throw RecordAccessor.PROBLEM;
            }
            return RecordAccessor.INSTANCE;
        }
        
        public String[] getRecordFieldNames(final Class<?> recordType) throws IllegalArgumentException {
            final Object[] components = this.recordComponents(recordType);
            if (components == null) {
                return null;
            }
            final String[] names = new String[components.length];
            for (int i = 0; i < components.length; ++i) {
                try {
                    names[i] = (String)this.RECORD_COMPONENT_GET_NAME.invoke(components[i], new Object[0]);
                }
                catch (final Exception e) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", i, components.length, ClassUtil.nameOf(recordType)), e);
                }
            }
            return names;
        }
        
        public RawTypeName[] getRecordFields(final Class<?> recordType) throws IllegalArgumentException {
            final Object[] components = this.recordComponents(recordType);
            if (components == null) {
                return null;
            }
            final RawTypeName[] results = new RawTypeName[components.length];
            for (int i = 0; i < components.length; ++i) {
                String name;
                try {
                    name = (String)this.RECORD_COMPONENT_GET_NAME.invoke(components[i], new Object[0]);
                }
                catch (final Exception e) {
                    throw new IllegalArgumentException(String.format("Failed to access name of field #%d (of %d) of Record type %s", i, components.length, ClassUtil.nameOf(recordType)), e);
                }
                Class<?> type;
                try {
                    type = (Class)this.RECORD_COMPONENT_GET_TYPE.invoke(components[i], new Object[0]);
                }
                catch (final Exception e2) {
                    throw new IllegalArgumentException(String.format("Failed to access type of field #%d (of %d) of Record type %s", i, components.length, ClassUtil.nameOf(recordType)), e2);
                }
                results[i] = new RawTypeName(type, name);
            }
            return results;
        }
        
        protected Object[] recordComponents(final Class<?> recordType) throws IllegalArgumentException {
            try {
                return (Object[])this.RECORD_GET_RECORD_COMPONENTS.invoke(recordType, new Object[0]);
            }
            catch (final Exception e) {
                if (NativeImageUtil.isUnsupportedFeatureError(e)) {
                    return null;
                }
                throw new IllegalArgumentException("Failed to access RecordComponents of type " + ClassUtil.nameOf(recordType));
            }
        }
        
        static {
            RuntimeException prob = null;
            RecordAccessor inst = null;
            try {
                inst = new RecordAccessor();
            }
            catch (final RuntimeException e) {
                prob = e;
            }
            INSTANCE = inst;
            PROBLEM = prob;
        }
    }
    
    @Deprecated
    static class RawTypeName
    {
        public final Class<?> rawType;
        public final String name;
        
        public RawTypeName(final Class<?> rt, final String n) {
            this.rawType = rt;
            this.name = n;
        }
    }
    
    @Deprecated
    static class CreatorLocator
    {
        protected final AnnotatedClass _recordClass;
        protected final MapperConfig<?> _config;
        protected final AnnotationIntrospector _intr;
        protected final List<AnnotatedConstructor> _constructors;
        protected final AnnotatedConstructor _primaryConstructor;
        protected final RawTypeName[] _recordFields;
        
        CreatorLocator(final MapperConfig<?> config, final AnnotatedClass recordClass) {
            this._recordClass = recordClass;
            this._intr = config.getAnnotationIntrospector();
            this._config = config;
            this._recordFields = RecordAccessor.instance().getRecordFields(recordClass.getRawType());
            if (this._recordFields == null) {
                this._constructors = recordClass.getConstructors();
                this._primaryConstructor = null;
            }
            else {
                final int argCount = this._recordFields.length;
                AnnotatedConstructor primary = null;
                if (argCount == 0) {
                    primary = recordClass.getDefaultConstructor();
                    this._constructors = Collections.singletonList(primary);
                }
                else {
                    this._constructors = recordClass.getConstructors();
                Label_0109:
                    for (final AnnotatedConstructor ctor : this._constructors) {
                        if (ctor.getParameterCount() != argCount) {
                            continue;
                        }
                        for (int i = 0; i < argCount; ++i) {
                            if (!ctor.getRawParameterType(i).equals(this._recordFields[i].rawType)) {
                                continue Label_0109;
                            }
                        }
                        primary = ctor;
                        break;
                    }
                }
                if (primary == null) {
                    throw new IllegalArgumentException("Failed to find the canonical Record constructor of type " + ClassUtil.getTypeDescription(this._recordClass.getType()));
                }
                this._primaryConstructor = primary;
            }
        }
        
        public AnnotatedConstructor locate(final List<String> names) {
            for (final AnnotatedConstructor ctor : this._constructors) {
                final JsonCreator.Mode creatorMode = this._intr.findCreatorAnnotation(this._config, ctor);
                if (null != creatorMode) {
                    if (JsonCreator.Mode.DISABLED == creatorMode) {
                        continue;
                    }
                    if (JsonCreator.Mode.DELEGATING == creatorMode) {
                        return null;
                    }
                    if (ctor != this._primaryConstructor) {
                        return null;
                    }
                    continue;
                }
            }
            if (this._recordFields == null) {
                return null;
            }
            for (final RawTypeName field : this._recordFields) {
                names.add(field.name);
            }
            return this._primaryConstructor;
        }
    }
}
