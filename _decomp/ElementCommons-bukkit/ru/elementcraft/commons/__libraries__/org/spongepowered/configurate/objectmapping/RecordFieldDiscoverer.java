// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping;

import java.lang.reflect.Array;
import java.lang.invoke.MethodType;
import java.util.function.Supplier;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.serialize.SerializationException;
import java.lang.reflect.Constructor;
import java.lang.reflect.RecordComponent;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.Types;
import java.lang.reflect.AnnotatedElement;
import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.GenericTypeReflector;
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
                    return new InstanceFactory<Object[]>(this, recordComponents, constructorParams, clazzConstructor, target) {
                        @Override
                        public Object[] begin() {
                            // 
                            // This method could not be decompiled.
                            // 
                            // Original Bytecode:
                            // 
                            //     1: nop            
                            //     2: nop            
                            //     3: iconst_m1      
                            //     4: nop            
                            //     5: imul           
                            //     6: nop            
                            //     7: nop            
                            //     8: nop            
                            // 
                            // The error that occurred was:
                            // 
                            // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
                            //     at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
                            //     at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
                            //     at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
                            //     at java.base/java.util.Objects.checkIndex(Objects.java:385)
                            //     at java.base/java.util.ArrayList.remove(ArrayList.java:551)
                            //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
                            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:604)
                            //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
                            //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
                            //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:425)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:479)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:425)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
                            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
                            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
                            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
                            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
                            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
                            // 
                            throw new IllegalStateException("An error occurred while decompiling this method.");
                        }
                        
                        @Override
                        public Object complete(final Object[] intermediate) throws SerializationException {
                            // 
                            // This method could not be decompiled.
                            // 
                            // Could not show original bytecode, likely due to the same error.
                            // 
                            // The error that occurred was:
                            // 
                            // com.strobel.assembler.metadata.MethodBodyParseException: An error occurred while parsing the bytecode of method 'ru/elementcraft/commons/__libraries__/org/spongepowered/configurate/objectmapping/RecordFieldDiscoverer$1.complete:([Ljava/lang/Object;)Ljava/lang/Object;'.
                            //     at com.strobel.assembler.metadata.MethodReader.readBody(MethodReader.java:67)
                            //     at com.strobel.assembler.metadata.MethodDefinition.tryLoadBody(MethodDefinition.java:729)
                            //     at com.strobel.assembler.metadata.MethodDefinition.getBody(MethodDefinition.java:83)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:194)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:425)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:479)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:425)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
                            //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
                            //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
                            //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
                            //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
                            //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
                            //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
                            // Caused by: java.lang.ClassCastException
                            // 
                            throw new IllegalStateException("An error occurred while decompiling this method.");
                        }
                        
                        @Override
                        public boolean canCreateInstances() {
                            // 
                            // This method could not be decompiled.
                            // 
                            // Original Bytecode:
                            // 
                            //     1: nop            
                            // 
                            // The error that occurred was:
                            // 
                            // java.lang.NullPointerException
                            // 
                            throw new IllegalStateException("An error occurred while decompiling this method.");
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
