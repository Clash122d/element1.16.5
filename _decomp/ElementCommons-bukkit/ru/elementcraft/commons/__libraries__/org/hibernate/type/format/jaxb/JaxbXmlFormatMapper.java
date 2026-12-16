// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.format.jaxb;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlAnyElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.XmlRootElement;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypeHelper;
import java.util.List;
import java.io.Writer;
import java.io.StringWriter;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBIntrospector;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.Unmarshaller;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StringBuilderSqlAppender;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.io.Reader;
import java.io.StringReader;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import java.lang.reflect.ParameterizedType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.format.FormatMapper;

public final class JaxbXmlFormatMapper implements FormatMapper
{
    public static final String SHORT_NAME = "jaxb";
    
    @Override
    public <T> T fromString(final CharSequence charSequence, final JavaType<T> javaType, final WrapperOptions wrapperOptions) {
        if (javaType.getJavaType() == String.class || javaType.getJavaType() == Object.class) {
            return (T)charSequence.toString();
        }
        try {
            final StringBuilderSqlAppender appender = null;
            if (Map.class.isAssignableFrom(javaType.getJavaTypeClass())) {
                Class<Object> keyClass;
                Class<Object> valueClass;
                JAXBContext context;
                if (javaType.getJavaType() instanceof ParameterizedType) {
                    final Type[] typeArguments = ((ParameterizedType)javaType.getJavaType()).getActualTypeArguments();
                    keyClass = ReflectHelper.getClass(typeArguments[0]);
                    valueClass = ReflectHelper.getClass(typeArguments[1]);
                    context = JAXBContext.newInstance(MapWrapper.class, keyClass, valueClass);
                }
                else {
                    keyClass = Object.class;
                    valueClass = Object.class;
                    context = JAXBContext.newInstance(MapWrapper.class);
                }
                final Unmarshaller unmarshaller = context.createUnmarshaller();
                final MapWrapper mapWrapper = (MapWrapper)unmarshaller.unmarshal(new StringReader(charSequence.toString()));
                final Collection<Object> elements = mapWrapper.elements;
                final Map<Object, Object> map = CollectionHelper.linkedMapOfSize(elements.size() >> 1);
                final JAXBIntrospector jaxbIntrospector = context.createJAXBIntrospector();
                JAXBElementTransformer keyTransformer;
                JAXBElementTransformer valueTransformer;
                if (javaType instanceof BasicPluralJavaType) {
                    keyTransformer = this.createTransformer(appender, keyClass, "key", null, jaxbIntrospector, wrapperOptions);
                    valueTransformer = this.createTransformer(appender, ((BasicPluralJavaType)javaType).getElementJavaType(), "value", null, jaxbIntrospector, wrapperOptions);
                }
                else {
                    keyTransformer = this.createTransformer(appender, keyClass, "key", null, jaxbIntrospector, wrapperOptions);
                    valueTransformer = this.createTransformer(appender, valueClass, "value", null, jaxbIntrospector, wrapperOptions);
                }
                final Iterator<Object> iterator = elements.iterator();
                while (iterator.hasNext()) {
                    final Object key = keyTransformer.fromJAXBElement(iterator.next(), unmarshaller);
                    final Object value = valueTransformer.fromJAXBElement(iterator.next(), unmarshaller);
                    map.put(key, value);
                }
                return javaType.wrap(map, wrapperOptions);
            }
            if (Collection.class.isAssignableFrom(javaType.getJavaTypeClass())) {
                JAXBContext context;
                Class<Object> valueClass2;
                if (javaType.getJavaType() instanceof ParameterizedType) {
                    final Type[] typeArguments2 = ((ParameterizedType)javaType.getJavaType()).getActualTypeArguments();
                    valueClass2 = ReflectHelper.getClass(typeArguments2[0]);
                    context = JAXBContext.newInstance(CollectionWrapper.class, valueClass2);
                }
                else {
                    valueClass2 = Object.class;
                    context = JAXBContext.newInstance(CollectionWrapper.class);
                }
                final Unmarshaller unmarshaller2 = context.createUnmarshaller();
                final CollectionWrapper collectionWrapper = (CollectionWrapper)unmarshaller2.unmarshal(new StringReader(charSequence.toString()));
                final Collection<Object> elements2 = collectionWrapper.elements;
                final Collection<Object> collection = new ArrayList<Object>(elements2.size());
                final JAXBIntrospector jaxbIntrospector2 = context.createJAXBIntrospector();
                JAXBElementTransformer valueTransformer2;
                if (javaType instanceof BasicPluralJavaType) {
                    valueTransformer2 = this.createTransformer(appender, ((BasicPluralJavaType)javaType).getElementJavaType(), "value", null, jaxbIntrospector2, wrapperOptions);
                }
                else {
                    valueTransformer2 = this.createTransformer(appender, valueClass2, "value", null, jaxbIntrospector2, wrapperOptions);
                }
                for (final Object element : elements2) {
                    final Object value2 = valueTransformer2.fromJAXBElement(element, unmarshaller2);
                    collection.add(value2);
                }
                return javaType.wrap(collection, wrapperOptions);
            }
            if (!javaType.getJavaTypeClass().isArray()) {
                final JAXBContext context = JAXBContext.newInstance(javaType.getJavaTypeClass());
                return (T)context.createUnmarshaller().unmarshal(new StringReader(charSequence.toString()));
            }
            final Class<?> valueClass3 = javaType.getJavaTypeClass().getComponentType();
            final JAXBContext context2 = JAXBContext.newInstance(CollectionWrapper.class, valueClass3);
            final Unmarshaller unmarshaller2 = context2.createUnmarshaller();
            final CollectionWrapper collectionWrapper = (CollectionWrapper)unmarshaller2.unmarshal(new StringReader(charSequence.toString()));
            final Collection<Object> elements2 = collectionWrapper.elements;
            final JAXBIntrospector jaxbIntrospector3 = context2.createJAXBIntrospector();
            JAXBElementTransformer valueTransformer3;
            if (javaType instanceof BasicPluralJavaType) {
                valueTransformer3 = this.createTransformer(appender, ((BasicPluralJavaType)javaType).getElementJavaType(), "value", null, jaxbIntrospector3, wrapperOptions);
            }
            else {
                valueTransformer3 = this.createTransformer(appender, valueClass3, "value", null, jaxbIntrospector3, wrapperOptions);
            }
            final int length = elements2.size();
            if (Object[].class.isAssignableFrom(javaType.getJavaTypeClass())) {
                final Object[] array = (Object[])Array.newInstance(valueClass3, length);
                int i = 0;
                for (final Object element2 : elements2) {
                    final Object value = valueTransformer3.fromJAXBElement(element2, unmarshaller2);
                    array[i] = value;
                    ++i;
                }
                return (T)array;
            }
            final T array2 = (T)Array.newInstance(valueClass3, length);
            int i = 0;
            for (final Object element2 : elements2) {
                final Object value = valueTransformer3.fromJAXBElement(element2, unmarshaller2);
                Array.set(array2, i, value);
                ++i;
            }
            return array2;
        }
        catch (final JAXBException e) {
            throw new IllegalArgumentException("Could not deserialize string to java type: " + javaType, (Throwable)e);
        }
    }
    
    @Override
    public <T> String toString(final T value, final JavaType<T> javaType, final WrapperOptions wrapperOptions) {
        if (javaType.getJavaType() == String.class || javaType.getJavaType() == Object.class) {
            return (String)value;
        }
        try {
            final StringWriter stringWriter = new StringWriter();
            final StringBuilderSqlAppender appender = new StringBuilderSqlAppender();
            if (Map.class.isAssignableFrom(javaType.getJavaTypeClass())) {
                final MapWrapper mapWrapper = new MapWrapper();
                final Map<?, ?> map = (Map<?, ?>)value;
                Class<Object> keyClass;
                Class<Object> valueClass;
                JAXBContext context;
                if (javaType.getJavaType() instanceof ParameterizedType) {
                    final Type[] typeArguments = ((ParameterizedType)javaType.getJavaType()).getActualTypeArguments();
                    keyClass = ReflectHelper.getClass(typeArguments[0]);
                    valueClass = ReflectHelper.getClass(typeArguments[1]);
                    context = JAXBContext.newInstance(MapWrapper.class, keyClass, valueClass);
                }
                else if (map.isEmpty()) {
                    keyClass = Object.class;
                    valueClass = Object.class;
                    context = JAXBContext.newInstance(MapWrapper.class);
                }
                else {
                    final Map.Entry<?, ?> firstEntry = map.entrySet().iterator().next();
                    keyClass = (Class<Object>)firstEntry.getKey().getClass();
                    valueClass = (Class<Object>)firstEntry.getValue().getClass();
                    context = JAXBContext.newInstance(MapWrapper.class, keyClass, valueClass);
                }
                if (!map.isEmpty()) {
                    Object exampleKey = null;
                    Object exampleValue = null;
                    for (final Map.Entry<?, ?> entry : map.entrySet()) {
                        final Object mapKey = entry.getKey();
                        final Object mapValue = entry.getValue();
                        if (exampleKey == null && mapKey != null) {
                            exampleKey = mapKey;
                            if (exampleValue != null) {
                                break;
                            }
                        }
                        if (exampleValue == null && mapValue != null) {
                            exampleValue = mapValue;
                            if (exampleKey != null) {
                                break;
                            }
                            continue;
                        }
                    }
                    final JAXBIntrospector jaxbIntrospector = context.createJAXBIntrospector();
                    final JAXBElementTransformer keyTransformer = this.createTransformer(appender, keyClass, "key", exampleKey, jaxbIntrospector, wrapperOptions);
                    final JAXBElementTransformer valueTransformer = this.createTransformer(appender, valueClass, "value", exampleValue, jaxbIntrospector, wrapperOptions);
                    for (final Map.Entry<?, ?> entry2 : map.entrySet()) {
                        mapWrapper.elements.add(keyTransformer.toJAXBElement(entry2.getKey()));
                        mapWrapper.elements.add(valueTransformer.toJAXBElement(entry2.getValue()));
                    }
                }
                this.createMarshaller(context).marshal(mapWrapper, stringWriter);
            }
            else if (Collection.class.isAssignableFrom(javaType.getJavaTypeClass())) {
                final Collection<?> collection = (Collection<?>)value;
                JAXBContext context;
                Class<Object> valueClass2;
                if (javaType.getJavaType() instanceof ParameterizedType) {
                    final Type[] typeArguments2 = ((ParameterizedType)javaType.getJavaType()).getActualTypeArguments();
                    valueClass2 = ReflectHelper.getClass(typeArguments2[0]);
                    context = JAXBContext.newInstance(CollectionWrapper.class, valueClass2);
                }
                else if (collection.isEmpty()) {
                    valueClass2 = Object.class;
                    context = JAXBContext.newInstance(CollectionWrapper.class);
                }
                else {
                    valueClass2 = (Class<Object>)collection.iterator().next().getClass();
                    context = JAXBContext.newInstance(CollectionWrapper.class, valueClass2);
                }
                CollectionWrapper collectionWrapper;
                if (collection.isEmpty()) {
                    collectionWrapper = new CollectionWrapper();
                }
                else {
                    collectionWrapper = new CollectionWrapper(new ArrayList<Object>(collection.size()));
                    Object exampleValue2 = null;
                    for (final Object o : collection) {
                        if (o != null) {
                            exampleValue2 = o;
                            break;
                        }
                    }
                    JAXBElementTransformer valueTransformer2;
                    if (javaType instanceof BasicPluralJavaType) {
                        valueTransformer2 = this.createTransformer(appender, ((BasicPluralJavaType)javaType).getElementJavaType(), "value", exampleValue2, context.createJAXBIntrospector(), wrapperOptions);
                    }
                    else {
                        valueTransformer2 = this.createTransformer(appender, valueClass2, "value", exampleValue2, context.createJAXBIntrospector(), wrapperOptions);
                    }
                    for (final Object o2 : collection) {
                        collectionWrapper.elements.add(valueTransformer2.toJAXBElement(o2));
                    }
                }
                this.createMarshaller(context).marshal(collectionWrapper, stringWriter);
            }
            else if (javaType.getJavaTypeClass().isArray()) {
                final Class<Object> valueClass3 = (Class<Object>)javaType.getJavaTypeClass().getComponentType();
                final JAXBContext context2 = JAXBContext.newInstance(CollectionWrapper.class, valueClass3);
                CollectionWrapper collectionWrapper2;
                if (Object[].class.isAssignableFrom(javaType.getJavaTypeClass())) {
                    final Object[] array = (Object)value;
                    final List<Object> list = new ArrayList<Object>(array.length);
                    Object exampleElement = null;
                    for (final Object o3 : array) {
                        if (o3 != null) {
                            exampleElement = o3;
                            break;
                        }
                    }
                    JAXBElementTransformer transformer;
                    if (javaType instanceof BasicPluralJavaType) {
                        transformer = this.createTransformer(appender, ((BasicPluralJavaType)javaType).getElementJavaType(), "value", exampleElement, context2.createJAXBIntrospector(), wrapperOptions);
                    }
                    else {
                        transformer = this.createTransformer(appender, valueClass3, "value", exampleElement, context2.createJAXBIntrospector(), wrapperOptions);
                    }
                    for (final Object o4 : array) {
                        list.add(transformer.toJAXBElement(o4));
                    }
                    collectionWrapper2 = new CollectionWrapper(list);
                }
                else {
                    final int length = Array.getLength(value);
                    final List<Object> list = new ArrayList<Object>(length);
                    final JavaTypeJAXBElementTransformer transformer2 = new JavaTypeJAXBElementTransformer(appender, ((BasicPluralJavaType)javaType).getElementJavaType(), "value");
                    for (int i = 0; i < length; ++i) {
                        list.add(transformer2.toJAXBElement(Array.get(value, i)));
                    }
                    collectionWrapper2 = new CollectionWrapper(list);
                }
                this.createMarshaller(context2).marshal(collectionWrapper2, stringWriter);
            }
            else {
                final JAXBContext context = JAXBContext.newInstance(javaType.getJavaTypeClass());
                this.createMarshaller(context).marshal(value, stringWriter);
            }
            return stringWriter.toString();
        }
        catch (final JAXBException e) {
            throw new IllegalArgumentException("Could not serialize object of java type: " + javaType, (Throwable)e);
        }
    }
    
    private JAXBElementTransformer createTransformer(final StringBuilderSqlAppender appender, final Class<?> elementClass, final String tagName, Object exampleElement, final JAXBIntrospector introspector, final WrapperOptions wrapperOptions) {
        final JavaType<Object> elementJavaType = wrapperOptions.getSessionFactory().getTypeConfiguration().getJavaTypeRegistry().findDescriptor(elementClass);
        Label_0065: {
            if (exampleElement == null) {
                if (elementJavaType != null) {
                    if (!JavaTypeHelper.isUnknown(elementJavaType)) {
                        break Label_0065;
                    }
                }
                try {
                    final Constructor<?> declaredConstructor = elementClass.getDeclaredConstructor((Class<?>[])new Class[0]);
                    exampleElement = declaredConstructor.newInstance(new Object[0]);
                }
                catch (final Exception ex) {}
            }
        }
        final QName elementName = (exampleElement == null) ? null : introspector.getElementName(exampleElement);
        if (elementName == null && elementClass != String.class && elementJavaType != null) {
            return this.createTransformer(appender, elementJavaType, tagName, exampleElement, introspector, wrapperOptions);
        }
        return new SimpleJAXBElementTransformer(elementClass, tagName);
    }
    
    private JAXBElementTransformer createTransformer(final StringBuilderSqlAppender appender, final JavaType<?> elementJavaType, final String tagName, Object exampleElement, final JAXBIntrospector introspector, final WrapperOptions wrapperOptions) {
        if (exampleElement == null && JavaTypeHelper.isUnknown(elementJavaType)) {
            try {
                final Constructor<?> declaredConstructor = elementJavaType.getJavaTypeClass().getDeclaredConstructor((Class<?>[])new Class[0]);
                exampleElement = declaredConstructor.newInstance(new Object[0]);
            }
            catch (final Exception ex) {}
        }
        final QName elementName = (exampleElement == null) ? null : introspector.getElementName(exampleElement);
        if (elementName == null && elementJavaType.getJavaTypeClass() != String.class) {
            return new JavaTypeJAXBElementTransformer(appender, elementJavaType, tagName);
        }
        return new SimpleJAXBElementTransformer(elementJavaType.getJavaTypeClass(), tagName);
    }
    
    private Marshaller createMarshaller(final JAXBContext context) throws JAXBException {
        final Marshaller marshaller = context.createMarshaller();
        marshaller.setProperty("jaxb.fragment", true);
        return marshaller;
    }
    
    @XmlRootElement(name = "Map")
    public static class MapWrapper
    {
        @XmlAnyElement
        Collection<Object> elements;
        
        public MapWrapper() {
            this.elements = new ArrayList<Object>();
        }
        
        public MapWrapper(final Collection<Object> elements) {
            this.elements = elements;
        }
    }
    
    @XmlRootElement(name = "Collection")
    public static class CollectionWrapper
    {
        @XmlAnyElement
        Collection<Object> elements;
        
        public CollectionWrapper() {
            this.elements = new ArrayList<Object>();
        }
        
        public CollectionWrapper(final Collection<Object> elements) {
            this.elements = elements;
        }
    }
    
    private static class SimpleJAXBElementTransformer implements JAXBElementTransformer
    {
        private final Class<Object> elementClass;
        private final QName tagName;
        
        public SimpleJAXBElementTransformer(final Class<?> elementClass, final String tagName) {
            this.elementClass = (Class<Object>)elementClass;
            this.tagName = new QName(tagName);
        }
        
        @Override
        public JAXBElement<?> toJAXBElement(final Object o) {
            return new JAXBElement<Object>(this.tagName, this.elementClass, o);
        }
        
        @Override
        public Object fromJAXBElement(final Object element, final Unmarshaller unmarshaller) throws JAXBException {
            final Object valueElement = unmarshaller.unmarshal((Node)element, this.elementClass).getValue();
            Object value;
            if (valueElement instanceof Element) {
                value = ((Element)valueElement).getFirstChild().getTextContent();
            }
            else {
                value = valueElement;
            }
            return value;
        }
    }
    
    private static class JavaTypeJAXBElementTransformer implements JAXBElementTransformer
    {
        private final StringBuilderSqlAppender appender;
        private final JavaType<Object> elementJavaType;
        private final QName tagName;
        
        public JavaTypeJAXBElementTransformer(final StringBuilderSqlAppender appender, final JavaType<?> elementJavaType, final String tagName) {
            this.appender = appender;
            this.elementJavaType = (JavaType<Object>)elementJavaType;
            this.tagName = new QName(tagName);
        }
        
        @Override
        public JAXBElement<?> toJAXBElement(final Object o) {
            String value;
            if (o == null) {
                value = null;
            }
            else {
                this.elementJavaType.appendEncodedString(this.appender, o);
                value = this.appender.toString();
                this.appender.getStringBuilder().setLength();
            }
            return new JAXBElement<Object>(this.tagName, String.class, value);
        }
        
        @Override
        public Object fromJAXBElement(final Object element, final Unmarshaller unmarshaller) throws JAXBException {
            final String value = unmarshaller.unmarshal((Node)element, String.class).getValue();
            return (value == null) ? null : this.elementJavaType.fromEncodedString(value, 0, value.length());
        }
    }
    
    private interface JAXBElementTransformer
    {
        JAXBElement<?> toJAXBElement(final Object p0);
        
        Object fromJAXBElement(final Object p0, final Unmarshaller p1) throws JAXBException;
    }
}
