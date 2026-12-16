// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.unmarshaller.UnmarshallingContext;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.WhiteSpaceProcessor;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.FilterTransducer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.NonElement;
import javax.xml.namespace.QName;
import ru.elementcraft.commons.__libraries__.jakarta.activation.MimeType;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimePropertyInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.SchemaTypeTransducer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.InlineBinaryTransducer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.MimeTypedTransducer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ID;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Transducer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeNonElementRef;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeTypeInfoSet;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.TypeInfoSet;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ArrayInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.runtime.IllegalAnnotationException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ElementInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.RegistryInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.ClassInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.EnumLeafInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.runtime.RuntimeNonElement;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.Locatable;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.annotation.AnnotationReader;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.annotation.RuntimeAnnotationReader;
import ru.elementcraft.commons.__libraries__.com.sun.istack.Nullable;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.JAXBContextImpl;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import java.lang.reflect.Type;

public class RuntimeModelBuilder extends ModelBuilder<Type, Class, Field, Method>
{
    @Nullable
    public final JAXBContextImpl context;
    
    public RuntimeModelBuilder(final JAXBContextImpl context, final RuntimeAnnotationReader annotationReader, final Map<Class, Class> subclassReplacements, final String defaultNamespaceRemap) {
        super(annotationReader, Utils.REFLECTION_NAVIGATOR, subclassReplacements, defaultNamespaceRemap);
        this.context = context;
    }
    
    @Override
    public RuntimeNonElement getClassInfo(final Class clazz, final Locatable upstream) {
        return (RuntimeNonElement)super.getClassInfo(clazz, upstream);
    }
    
    @Override
    public RuntimeNonElement getClassInfo(final Class clazz, final boolean searchForSuperClass, final Locatable upstream) {
        return (RuntimeNonElement)super.getClassInfo(clazz, searchForSuperClass, upstream);
    }
    
    @Override
    protected EnumLeafInfo<Type, Class> createEnumLeafInfo(final Class clazz, final Locatable upstream) {
        return new RuntimeEnumLeafInfoImpl<Object, Object>(this, upstream, clazz);
    }
    
    @Override
    protected ClassInfo<Type, Class> createClassInfo(final Class clazz, final Locatable upstream) {
        return new RuntimeClassInfoImpl(this, upstream, clazz);
    }
    
    public ElementInfo<Type, Class> createElementInfo(final RegistryInfo<Type, Class> registryInfo, final Method method) throws IllegalAnnotationException {
        return new RuntimeElementInfoImpl(this, registryInfo, method);
    }
    
    public ArrayInfo<Type, Class> createArrayInfo(final Locatable upstream, final Type arrayType) {
        return new RuntimeArrayInfoImpl(this, upstream, (Class)arrayType);
    }
    
    @Override
    protected TypeInfoSet<Type, Class, Field, Method> createTypeInfoSet() {
        return new RuntimeTypeInfoSetImpl((AnnotationReader<Type, Class, Field, Method>)this.reader);
    }
    
    @Override
    public RuntimeTypeInfoSet link() {
        return (RuntimeTypeInfoSet)super.link();
    }
    
    public static <V> Transducer<V> createTransducer(final RuntimeNonElementRef ref) {
        Transducer<V> t = ref.getTarget().getTransducer();
        final RuntimePropertyInfo src = ref.getSource();
        final ID id = src.id();
        if (id == ID.IDREF) {
            return (Transducer<V>)RuntimeBuiltinLeafInfoImpl.STRING;
        }
        if (id == ID.ID) {
            t = new IDTransducerImpl<V>(t);
        }
        final MimeType emt = src.getExpectedMimeType();
        if (emt != null) {
            t = new MimeTypedTransducer<V>(t, emt);
        }
        if (src.inlineBinaryData()) {
            t = new InlineBinaryTransducer<V>(t);
        }
        if (src.getSchemaType() != null) {
            if (src.getSchemaType().equals(createXSSimpleType())) {
                return (Transducer<V>)RuntimeBuiltinLeafInfoImpl.STRING;
            }
            t = new SchemaTypeTransducer<V>(t, src.getSchemaType());
        }
        return t;
    }
    
    private static QName createXSSimpleType() {
        return new QName("http://www.w3.org/2001/XMLSchema", "anySimpleType");
    }
    
    private static final class IDTransducerImpl<ValueT> extends FilterTransducer<ValueT>
    {
        public IDTransducerImpl(final Transducer<ValueT> core) {
            super(core);
        }
        
        @Override
        public ValueT parse(final CharSequence lexical) throws AccessorException, SAXException {
            final String value = WhiteSpaceProcessor.trim(lexical).toString();
            UnmarshallingContext.getInstance().addToIdTable(value);
            return this.core.parse(value);
        }
    }
}
