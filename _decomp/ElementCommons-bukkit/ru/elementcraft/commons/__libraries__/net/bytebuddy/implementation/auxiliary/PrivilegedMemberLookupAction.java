// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.auxiliary;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import java.util.Collection;
import java.lang.reflect.Type;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ModifierContributor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import java.security.PrivilegedExceptionAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.scaffold.TypeValidation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ByteBuddy;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.FieldAccessor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodCall;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.dynamic.DynamicType;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.MethodAccessorFactory;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.ClassFileVersion;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.RandomString;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;

public enum PrivilegedMemberLookupAction implements AuxiliaryType
{
    FOR_PUBLIC_METHOD("getMethod", "name", (Class<?>)String.class, "parameters", (Class<?>)Class[].class), 
    FOR_DECLARED_METHOD("getDeclaredMethod", "name", (Class<?>)String.class, "parameters", (Class<?>)Class[].class), 
    FOR_PUBLIC_CONSTRUCTOR("getConstructor", "parameters", (Class<?>)Class[].class), 
    FOR_DECLARED_CONSTRUCTOR("getDeclaredConstructor", "parameters", (Class<?>)Class[].class);
    
    private static final String TYPE_FIELD = "type";
    private static final MethodDescription.InDefinedShape DEFAULT_CONSTRUCTOR;
    private final MethodDescription.InDefinedShape methodDescription;
    private final Map<String, Class<?>> fields;
    
    private PrivilegedMemberLookupAction(final String name, final String field, final Class<?> type) {
        try {
            this.methodDescription = new MethodDescription.ForLoadedMethod(Class.class.getMethod(name, type));
        }
        catch (final NoSuchMethodException exception) {
            throw new IllegalStateException("Could not locate method: " + name, exception);
        }
        this.fields = Collections.singletonMap(field, type);
    }
    
    private PrivilegedMemberLookupAction(final String name, final String firstField, final Class<?> firstType, final String secondField, final Class<?> secondType) {
        try {
            this.methodDescription = new MethodDescription.ForLoadedMethod(Class.class.getMethod(name, firstType, secondType));
        }
        catch (final NoSuchMethodException exception) {
            throw new IllegalStateException("Could not locate method: " + name, exception);
        }
        (this.fields = new LinkedHashMap<String, Class<?>>()).put(firstField, firstType);
        this.fields.put(secondField, secondType);
    }
    
    public static AuxiliaryType of(final MethodDescription methodDescription) {
        if (methodDescription.isConstructor()) {
            return methodDescription.isPublic() ? PrivilegedMemberLookupAction.FOR_PUBLIC_CONSTRUCTOR : PrivilegedMemberLookupAction.FOR_DECLARED_CONSTRUCTOR;
        }
        if (methodDescription.isMethod()) {
            return methodDescription.isPublic() ? PrivilegedMemberLookupAction.FOR_PUBLIC_METHOD : PrivilegedMemberLookupAction.FOR_DECLARED_METHOD;
        }
        throw new IllegalStateException("Cannot load constant for type initializer: " + methodDescription);
    }
    
    public String getSuffix() {
        return RandomString.hashOf(this.name().hashCode());
    }
    
    public DynamicType make(final String auxiliaryTypeName, final ClassFileVersion classFileVersion, final MethodAccessorFactory methodAccessorFactory) {
        Implementation.Composable constructor = MethodCall.invoke(PrivilegedMemberLookupAction.DEFAULT_CONSTRUCTOR).andThen(FieldAccessor.ofField("type").setsArgumentAt(0));
        int index = 1;
        for (final String field : this.fields.keySet()) {
            constructor = constructor.andThen(FieldAccessor.ofField(field).setsArgumentAt(index++));
        }
        DynamicType.Builder<?> builder = new ByteBuddy(classFileVersion).with(TypeValidation.DISABLED).subclass(PrivilegedExceptionAction.class, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(auxiliaryTypeName).modifiers(PrivilegedMemberLookupAction.DEFAULT_TYPE_MODIFIER).defineConstructor(Visibility.PUBLIC).withParameters(CompoundList.of((Type)Class.class, new ArrayList<Type>(this.fields.values()))).intercept(constructor).method(ElementMatchers.named("run")).intercept(MethodCall.invoke(this.methodDescription).onField("type").withField((String[])this.fields.keySet().toArray(new String[0]))).defineField("type", Class.class, Visibility.PRIVATE);
        for (final Map.Entry<String, Class<?>> entry : this.fields.entrySet()) {
            builder = builder.defineField(entry.getKey(), entry.getValue(), Visibility.PRIVATE);
        }
        return builder.make();
    }
    
    static {
        DEFAULT_CONSTRUCTOR = (MethodDescription.InDefinedShape)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor()).getOnly();
    }
}
