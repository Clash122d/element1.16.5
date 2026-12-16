// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.objectmapping;

import java.lang.reflect.Array;
import java.lang.invoke.MethodType;
import java.util.function.Supplier;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.serialize.SerializationException;
import java.lang.reflect.Constructor;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.spongepowered.configurate.util.Types;
import java.lang.reflect.AnnotatedElement;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import java.lang.reflect.AnnotatedType;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;

final class RecordFieldDiscoverer implements FieldDiscoverer<Object[]>
{
    static final RecordFieldDiscoverer INSTANCE;
    private static final MethodHandles.Lookup LOOKUP;
    private static final MethodHandle CLASS_IS_RECORD;
    private static final MethodHandle CLASS_GET_RECORD_COMPONENTS;
    private static final MethodHandle RECORD_COMPONENT_GET_ANNOTATED_TYPE;
    private static final MethodHandle RECORD_COMPONENT_GET_NAME;
    private static final MethodHandle RECORD_COMPONENT_GET_ACCESSOR;
    
    private RecordFieldDiscoverer() {
    }
    
    @Override
    public <V> InstanceFactory<Object[]> discover(final AnnotatedType target, final FieldCollector<Object[], V> collector) throws SerializationException {
        if (RecordFieldDiscoverer.CLASS_IS_RECORD != null && RecordFieldDiscoverer.CLASS_GET_RECORD_COMPONENTS != null && RecordFieldDiscoverer.RECORD_COMPONENT_GET_ANNOTATED_TYPE != null && RecordFieldDiscoverer.RECORD_COMPONENT_GET_NAME != null && RecordFieldDiscoverer.RECORD_COMPONENT_GET_ACCESSOR != null) {
            final Class<?> clazz = GenericTypeReflector.erase(target.getType());
            try {
                if (RecordFieldDiscoverer.CLASS_IS_RECORD.invoke((Class)clazz)) {
                    final AnnotatedElement[] recordComponents = RecordFieldDiscoverer.CLASS_GET_RECORD_COMPONENTS.invoke((Class)clazz);
                    final Class<?>[] constructorParams = new Class[recordComponents.length];
                    for (int i = 0, recordComponentsLength = recordComponents.length; i < recordComponentsLength; ++i) {
                        final AnnotatedElement component = recordComponents[i];
                        final Method accessor = RecordFieldDiscoverer.RECORD_COMPONENT_GET_ACCESSOR.invoke(component);
                        accessor.setAccessible(true);
                        final String name = RecordFieldDiscoverer.RECORD_COMPONENT_GET_NAME.invoke(component);
                        final AnnotatedType genericType = RecordFieldDiscoverer.RECORD_COMPONENT_GET_ANNOTATED_TYPE.invoke(component);
                        constructorParams[i] = GenericTypeReflector.erase(genericType.getType());
                        final Field backingField = clazz.getDeclaredField(name);
                        backingField.setAccessible(true);
                        final AnnotatedType resolvedType = GenericTypeReflector.resolveExactType(genericType, target);
                        final AnnotatedElement annotationContainer = Types.combinedAnnotations(component, backingField, accessor);
                        final int targetIdx = i;
                        final String name2 = name;
                        final AnnotatedType type = resolvedType;
                        final AnnotatedElement annotations = annotationContainer;
                        final FieldData.Deserializer<Object[]> deserializer = (intermediate, el, implicitSupplier) -> {
                            if (el != null) {
                                intermediate[targetIdx] = el;
                            }
                            else {
                                intermediate[targetIdx] = implicitSupplier.get();
                            }
                            return;
                        };
                        Objects.requireNonNull(accessor);
                        collector.accept(name2, type, annotations, deserializer, x$0 -> rec$.invoke(x$0, new Object[0]));
                    }
                    final Constructor<?> clazzConstructor = clazz.getDeclaredConstructor(constructorParams);
                    clazzConstructor.setAccessible(true);
                    return new InstanceFactory<Object[]>() {
                        @Override
                        public Object[] begin() {
                            return new Object[recordComponents.length];
                        }
                        
                        @Override
                        public Object complete(final Object[] intermediate) throws SerializationException {
                            for (int i = 0, length = intermediate.length; i < length; ++i) {
                                if (intermediate[i] == null && constructorParams[i].isPrimitive()) {
                                    intermediate[i] = Types.defaultValue(constructorParams[i]);
                                }
                            }
                            try {
                                return clazzConstructor.newInstance(intermediate);
                            }
                            catch (final InstantiationException | IllegalAccessException | InvocationTargetException e) {
                                throw new SerializationException(target.getType(), e);
                            }
                        }
                        
                        @Override
                        public boolean canCreateInstances() {
                            return true;
                        }
                    };
                }
            }
            catch (final SerializationException ex) {
                throw ex;
            }
            catch (final Throwable t) {}
        }
        return null;
    }
    
    static {
        INSTANCE = new RecordFieldDiscoverer();
        LOOKUP = MethodHandles.lookup();
        MethodHandle classIsRecord = null;
        MethodHandle classGetRecordComponents = null;
        MethodHandle recordComponentGetAnnotatedType = null;
        MethodHandle recordComponentGetName = null;
        MethodHandle recordComponentGetAccessor = null;
        try {
            classIsRecord = RecordFieldDiscoverer.LOOKUP.findVirtual(Class.class, "isRecord", MethodType.methodType(Boolean.TYPE));
            final Class<?> recordComponent = Class.forName("java.lang.reflect.RecordComponent");
            final Class<?> recordComponentArray = Array.newInstance(recordComponent, 0).getClass();
            classGetRecordComponents = RecordFieldDiscoverer.LOOKUP.findVirtual(Class.class, "getRecordComponents", MethodType.methodType(recordComponentArray));
            recordComponentGetAnnotatedType = RecordFieldDiscoverer.LOOKUP.findVirtual(recordComponent, "getAnnotatedType", MethodType.methodType(AnnotatedType.class));
            recordComponentGetAccessor = RecordFieldDiscoverer.LOOKUP.findVirtual(recordComponent, "getAccessor", MethodType.methodType(Method.class));
            recordComponentGetName = RecordFieldDiscoverer.LOOKUP.findVirtual(recordComponent, "getName", MethodType.methodType(String.class));
        }
        catch (final Exception ex) {}
        CLASS_IS_RECORD = classIsRecord;
        CLASS_GET_RECORD_COMPONENTS = classGetRecordComponents;
        RECORD_COMPONENT_GET_ANNOTATED_TYPE = recordComponentGetAnnotatedType;
        RECORD_COMPONENT_GET_NAME = recordComponentGetName;
        RECORD_COMPONENT_GET_ACCESSOR = recordComponentGetAccessor;
    }
}
