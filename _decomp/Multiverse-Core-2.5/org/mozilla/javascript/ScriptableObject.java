// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import org.mozilla.javascript.annotations.JSSetter;
import org.mozilla.javascript.annotations.JSGetter;
import org.mozilla.javascript.annotations.JSStaticFunction;
import org.mozilla.javascript.annotations.JSFunction;
import java.util.HashSet;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import org.mozilla.javascript.annotations.JSConstructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.InvocationTargetException;
import java.util.Comparator;
import java.lang.reflect.Method;
import java.util.Map;
import org.mozilla.javascript.debug.DebuggableObject;
import java.io.Serializable;

public abstract class ScriptableObject implements Scriptable, Serializable, DebuggableObject, ConstProperties
{
    static final long serialVersionUID = 2829861078851942586L;
    public static final int EMPTY = 0;
    public static final int READONLY = 1;
    public static final int DONTENUM = 2;
    public static final int PERMANENT = 4;
    public static final int UNINITIALIZED_CONST = 8;
    public static final int CONST = 13;
    private Scriptable prototypeObject;
    private Scriptable parentScopeObject;
    private transient Slot[] slots;
    private int count;
    private transient ExternalArrayData externalData;
    private transient Slot firstAdded;
    private transient Slot lastAdded;
    private volatile Map<Object, Object> associatedValues;
    private static final int SLOT_QUERY = 1;
    private static final int SLOT_MODIFY = 2;
    private static final int SLOT_MODIFY_CONST = 3;
    private static final int SLOT_MODIFY_GETTER_SETTER = 4;
    private static final int SLOT_CONVERT_ACCESSOR_TO_DATA = 5;
    private static final int INITIAL_SLOT_SIZE = 4;
    private boolean isExtensible;
    private static final Method GET_ARRAY_LENGTH;
    private static final Comparator<Object> KEY_COMPARATOR;
    
    static {
        try {
            GET_ARRAY_LENGTH = ScriptableObject.class.getMethod("getExternalArrayLength", (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException nsm) {
            throw new RuntimeException(nsm);
        }
        KEY_COMPARATOR = new KeyComparator(null);
    }
    
    protected static ScriptableObject buildDataDescriptor(final Scriptable scope, final Object value, final int attributes) {
        final ScriptableObject desc = new NativeObject();
        ScriptRuntime.setBuiltinProtoAndParent(desc, scope, TopLevel.Builtins.Object);
        desc.defineProperty("value", value, 0);
        desc.defineProperty("writable", (attributes & 0x1) == 0x0, 0);
        desc.defineProperty("enumerable", (attributes & 0x2) == 0x0, 0);
        desc.defineProperty("configurable", (attributes & 0x4) == 0x0, 0);
        return desc;
    }
    
    static void checkValidAttributes(final int attributes) {
        final int mask = 15;
        if ((attributes & 0xFFFFFFF0) != 0x0) {
            throw new IllegalArgumentException(String.valueOf(attributes));
        }
    }
    
    public ScriptableObject() {
        this.isExtensible = true;
    }
    
    public ScriptableObject(final Scriptable scope, final Scriptable prototype) {
        this.isExtensible = true;
        if (scope == null) {
            throw new IllegalArgumentException();
        }
        this.parentScopeObject = scope;
        this.prototypeObject = prototype;
    }
    
    public String getTypeOf() {
        return this.avoidObjectDetection() ? "undefined" : "object";
    }
    
    @Override
    public abstract String getClassName();
    
    @Override
    public boolean has(final String name, final Scriptable start) {
        return this.getSlot(name, 0, 1) != null;
    }
    
    @Override
    public boolean has(final int index, final Scriptable start) {
        if (this.externalData != null) {
            return index < this.externalData.getArrayLength();
        }
        return this.getSlot(null, index, 1) != null;
    }
    
    @Override
    public Object get(final String name, final Scriptable start) {
        final Slot slot = this.getSlot(name, 0, 1);
        if (slot == null) {
            return Scriptable.NOT_FOUND;
        }
        return slot.getValue(start);
    }
    
    @Override
    public Object get(final int index, final Scriptable start) {
        if (this.externalData != null) {
            if (index < this.externalData.getArrayLength()) {
                return this.externalData.getArrayElement(index);
            }
            return Scriptable.NOT_FOUND;
        }
        else {
            final Slot slot = this.getSlot(null, index, 1);
            if (slot == null) {
                return Scriptable.NOT_FOUND;
            }
            return slot.getValue(start);
        }
    }
    
    @Override
    public void put(final String name, final Scriptable start, final Object value) {
        if (this.putImpl(name, 0, start, value)) {
            return;
        }
        if (start == this) {
            throw Kit.codeBug();
        }
        start.put(name, start, value);
    }
    
    @Override
    public void put(final int index, final Scriptable start, final Object value) {
        if (this.externalData != null) {
            if (index < this.externalData.getArrayLength()) {
                this.externalData.setArrayElement(index, value);
                return;
            }
            throw new JavaScriptException(ScriptRuntime.newNativeError(Context.getCurrentContext(), this, TopLevel.NativeErrors.RangeError, new Object[] { "External array index out of bounds " }), null, 0);
        }
        else {
            if (this.putImpl(null, index, start, value)) {
                return;
            }
            if (start == this) {
                throw Kit.codeBug();
            }
            start.put(index, start, value);
        }
    }
    
    @Override
    public void delete(final String name) {
        this.checkNotSealed(name, 0);
        this.removeSlot(name, 0);
    }
    
    @Override
    public void delete(final int index) {
        this.checkNotSealed(null, index);
        this.removeSlot(null, index);
    }
    
    @Override
    public void putConst(final String name, final Scriptable start, final Object value) {
        if (this.putConstImpl(name, 0, start, value, 1)) {
            return;
        }
        if (start == this) {
            throw Kit.codeBug();
        }
        if (start instanceof ConstProperties) {
            ((ConstProperties)start).putConst(name, start, value);
        }
        else {
            start.put(name, start, value);
        }
    }
    
    @Override
    public void defineConst(final String name, final Scriptable start) {
        if (this.putConstImpl(name, 0, start, Undefined.instance, 8)) {
            return;
        }
        if (start == this) {
            throw Kit.codeBug();
        }
        if (start instanceof ConstProperties) {
            ((ConstProperties)start).defineConst(name, start);
        }
    }
    
    @Override
    public boolean isConst(final String name) {
        final Slot slot = this.getSlot(name, 0, 1);
        return slot != null && (slot.getAttributes() & 0x5) == 0x5;
    }
    
    @Deprecated
    public final int getAttributes(final String name, final Scriptable start) {
        return this.getAttributes(name);
    }
    
    @Deprecated
    public final int getAttributes(final int index, final Scriptable start) {
        return this.getAttributes(index);
    }
    
    @Deprecated
    public final void setAttributes(final String name, final Scriptable start, final int attributes) {
        this.setAttributes(name, attributes);
    }
    
    @Deprecated
    public void setAttributes(final int index, final Scriptable start, final int attributes) {
        this.setAttributes(index, attributes);
    }
    
    public int getAttributes(final String name) {
        return this.findAttributeSlot(name, 0, 1).getAttributes();
    }
    
    public int getAttributes(final int index) {
        return this.findAttributeSlot(null, index, 1).getAttributes();
    }
    
    public void setAttributes(final String name, final int attributes) {
        this.checkNotSealed(name, 0);
        this.findAttributeSlot(name, 0, 2).setAttributes(attributes);
    }
    
    public void setAttributes(final int index, final int attributes) {
        this.checkNotSealed(null, index);
        this.findAttributeSlot(null, index, 2).setAttributes(attributes);
    }
    
    public void setGetterOrSetter(final String name, final int index, final Callable getterOrSetter, final boolean isSetter) {
        this.setGetterOrSetter(name, index, getterOrSetter, isSetter, false);
    }
    
    private void setGetterOrSetter(final String name, final int index, final Callable getterOrSetter, final boolean isSetter, final boolean force) {
        if (name != null && index != 0) {
            throw new IllegalArgumentException(name);
        }
        if (!force) {
            this.checkNotSealed(name, index);
        }
        GetterSlot gslot;
        if (this.isExtensible()) {
            gslot = (GetterSlot)this.getSlot(name, index, 4);
        }
        else {
            final Slot slot = unwrapSlot(this.getSlot(name, index, 1));
            if (!(slot instanceof GetterSlot)) {
                return;
            }
            gslot = (GetterSlot)slot;
        }
        if (!force) {
            final int attributes = gslot.getAttributes();
            if ((attributes & 0x1) != 0x0) {
                throw Context.reportRuntimeError1("msg.modify.readonly", name);
            }
        }
        if (isSetter) {
            gslot.setter = getterOrSetter;
        }
        else {
            gslot.getter = getterOrSetter;
        }
        gslot.value = Undefined.instance;
    }
    
    public Object getGetterOrSetter(final String name, final int index, final boolean isSetter) {
        if (name != null && index != 0) {
            throw new IllegalArgumentException(name);
        }
        final Slot slot = unwrapSlot(this.getSlot(name, index, 1));
        if (slot == null) {
            return null;
        }
        if (slot instanceof GetterSlot) {
            final GetterSlot gslot = (GetterSlot)slot;
            final Object result = isSetter ? gslot.setter : gslot.getter;
            return (result != null) ? result : Undefined.instance;
        }
        return Undefined.instance;
    }
    
    protected boolean isGetterOrSetter(final String name, final int index, final boolean setter) {
        final Slot slot = unwrapSlot(this.getSlot(name, index, 1));
        if (slot instanceof GetterSlot) {
            if (setter && ((GetterSlot)slot).setter != null) {
                return true;
            }
            if (!setter && ((GetterSlot)slot).getter != null) {
                return true;
            }
        }
        return false;
    }
    
    void addLazilyInitializedValue(final String name, final int index, final LazilyLoadedCtor init, final int attributes) {
        if (name != null && index != 0) {
            throw new IllegalArgumentException(name);
        }
        this.checkNotSealed(name, index);
        final GetterSlot gslot = (GetterSlot)this.getSlot(name, index, 4);
        gslot.setAttributes(attributes);
        gslot.getter = null;
        gslot.setter = null;
        gslot.value = init;
    }
    
    public void setExternalArrayData(final ExternalArrayData array) {
        this.externalData = array;
        if (array == null) {
            this.delete("length");
        }
        else {
            this.defineProperty("length", null, ScriptableObject.GET_ARRAY_LENGTH, null, 3);
        }
    }
    
    public ExternalArrayData getExternalArrayData() {
        return this.externalData;
    }
    
    public Object getExternalArrayLength() {
        return (this.externalData == null) ? 0 : this.externalData.getArrayLength();
    }
    
    @Override
    public Scriptable getPrototype() {
        return this.prototypeObject;
    }
    
    @Override
    public void setPrototype(final Scriptable m) {
        this.prototypeObject = m;
    }
    
    @Override
    public Scriptable getParentScope() {
        return this.parentScopeObject;
    }
    
    @Override
    public void setParentScope(final Scriptable m) {
        this.parentScopeObject = m;
    }
    
    @Override
    public Object[] getIds() {
        return this.getIds(false);
    }
    
    @Override
    public Object[] getAllIds() {
        return this.getIds(true);
    }
    
    @Override
    public Object getDefaultValue(final Class<?> typeHint) {
        return getDefaultValue(this, typeHint);
    }
    
    public static Object getDefaultValue(final Scriptable object, final Class<?> typeHint) {
        Context cx = null;
        for (int i = 0; i < 2; ++i) {
            boolean tryToString;
            if (typeHint == ScriptRuntime.StringClass) {
                tryToString = (i == 0);
            }
            else {
                tryToString = (i == 1);
            }
            String methodName;
            Object[] args;
            if (tryToString) {
                methodName = "toString";
                args = ScriptRuntime.emptyArgs;
            }
            else {
                methodName = "valueOf";
                args = new Object[] { null };
                String hint;
                if (typeHint == null) {
                    hint = "undefined";
                }
                else if (typeHint == ScriptRuntime.StringClass) {
                    hint = "string";
                }
                else if (typeHint == ScriptRuntime.ScriptableClass) {
                    hint = "object";
                }
                else if (typeHint == ScriptRuntime.FunctionClass) {
                    hint = "function";
                }
                else if (typeHint == ScriptRuntime.BooleanClass || typeHint == Boolean.TYPE) {
                    hint = "boolean";
                }
                else {
                    if (typeHint != ScriptRuntime.NumberClass && typeHint != ScriptRuntime.ByteClass && typeHint != Byte.TYPE && typeHint != ScriptRuntime.ShortClass && typeHint != Short.TYPE && typeHint != ScriptRuntime.IntegerClass && typeHint != Integer.TYPE && typeHint != ScriptRuntime.FloatClass && typeHint != Float.TYPE && typeHint != ScriptRuntime.DoubleClass && typeHint != Double.TYPE) {
                        throw Context.reportRuntimeError1("msg.invalid.type", typeHint.toString());
                    }
                    hint = "number";
                }
                args[0] = hint;
            }
            Object v = getProperty(object, methodName);
            if (v instanceof Function) {
                final Function fun = (Function)v;
                if (cx == null) {
                    cx = Context.getContext();
                }
                v = fun.call(cx, fun.getParentScope(), object, args);
                if (v != null) {
                    if (!(v instanceof Scriptable)) {
                        return v;
                    }
                    if (typeHint == ScriptRuntime.ScriptableClass || typeHint == ScriptRuntime.FunctionClass) {
                        return v;
                    }
                    if (tryToString && v instanceof Wrapper) {
                        final Object u = ((Wrapper)v).unwrap();
                        if (u instanceof String) {
                            return u;
                        }
                    }
                }
            }
        }
        final String arg = (typeHint == null) ? "undefined" : typeHint.getName();
        throw ScriptRuntime.typeError1("msg.default.value", arg);
    }
    
    @Override
    public boolean hasInstance(final Scriptable instance) {
        return ScriptRuntime.jsDelegatesTo(instance, this);
    }
    
    public boolean avoidObjectDetection() {
        return false;
    }
    
    protected Object equivalentValues(final Object value) {
        return (this == value) ? Boolean.TRUE : Scriptable.NOT_FOUND;
    }
    
    public static <T extends Scriptable> void defineClass(final Scriptable scope, final Class<T> clazz) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        defineClass(scope, clazz, false, false);
    }
    
    public static <T extends Scriptable> void defineClass(final Scriptable scope, final Class<T> clazz, final boolean sealed) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        defineClass(scope, clazz, sealed, false);
    }
    
    public static <T extends Scriptable> String defineClass(final Scriptable scope, final Class<T> clazz, final boolean sealed, final boolean mapInheritance) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        final BaseFunction ctor = buildClassCtor(scope, clazz, sealed, mapInheritance);
        if (ctor == null) {
            return null;
        }
        final String name = ctor.getClassPrototype().getClassName();
        defineProperty(scope, name, ctor, 2);
        return name;
    }
    
    static <T extends Scriptable> BaseFunction buildClassCtor(final Scriptable scope, final Class<T> clazz, final boolean sealed, final boolean mapInheritance) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        final Method[] methods = FunctionObject.getMethodList(clazz);
        for (int i = 0; i < methods.length; ++i) {
            final Method method = methods[i];
            if (method.getName().equals("init")) {
                final Class[] parmTypes = method.getParameterTypes();
                if (parmTypes.length == 3 && parmTypes[0] == ScriptRuntime.ContextClass && parmTypes[1] == ScriptRuntime.ScriptableClass && parmTypes[2] == Boolean.TYPE && Modifier.isStatic(method.getModifiers())) {
                    final Object[] args = { Context.getContext(), scope, sealed ? Boolean.TRUE : Boolean.FALSE };
                    method.invoke(null, args);
                    return null;
                }
                if (parmTypes.length == 1 && parmTypes[0] == ScriptRuntime.ScriptableClass && Modifier.isStatic(method.getModifiers())) {
                    final Object[] args = { scope };
                    method.invoke(null, args);
                    return null;
                }
            }
        }
        final Constructor[] ctors = clazz.getConstructors();
        Constructor<?> protoCtor = null;
        for (int j = 0; j < ctors.length; ++j) {
            if (ctors[j].getParameterTypes().length == 0) {
                protoCtor = ctors[j];
                break;
            }
        }
        if (protoCtor == null) {
            throw Context.reportRuntimeError1("msg.zero.arg.ctor", clazz.getName());
        }
        final Scriptable proto = (Scriptable)protoCtor.newInstance(ScriptRuntime.emptyArgs);
        final String className = proto.getClassName();
        final Object existing = getProperty(getTopLevelScope(scope), className);
        if (existing instanceof BaseFunction) {
            final Object existingProto = ((BaseFunction)existing).getPrototypeProperty();
            if (existingProto != null && clazz.equals(existingProto.getClass())) {
                return (BaseFunction)existing;
            }
        }
        Scriptable superProto = null;
        if (mapInheritance) {
            final Class<? super T> superClass = clazz.getSuperclass();
            if (ScriptRuntime.ScriptableClass.isAssignableFrom(superClass) && !Modifier.isAbstract(superClass.getModifiers())) {
                final Class<? extends Scriptable> superScriptable = extendsScriptable(superClass);
                final String name = defineClass(scope, superScriptable, sealed, mapInheritance);
                if (name != null) {
                    superProto = getClassPrototype(scope, name);
                }
            }
        }
        if (superProto == null) {
            superProto = getObjectPrototype(scope);
        }
        proto.setPrototype(superProto);
        final String functionPrefix = "jsFunction_";
        final String staticFunctionPrefix = "jsStaticFunction_";
        final String getterPrefix = "jsGet_";
        final String setterPrefix = "jsSet_";
        final String ctorName = "jsConstructor";
        Member ctorMember = findAnnotatedMember(methods, JSConstructor.class);
        if (ctorMember == null) {
            ctorMember = findAnnotatedMember(ctors, JSConstructor.class);
        }
        if (ctorMember == null) {
            ctorMember = FunctionObject.findSingleMethod(methods, "jsConstructor");
        }
        if (ctorMember == null) {
            if (ctors.length == 1) {
                ctorMember = ctors[0];
            }
            else if (ctors.length == 2) {
                if (ctors[0].getParameterTypes().length == 0) {
                    ctorMember = ctors[1];
                }
                else if (ctors[1].getParameterTypes().length == 0) {
                    ctorMember = ctors[0];
                }
            }
            if (ctorMember == null) {
                throw Context.reportRuntimeError1("msg.ctor.multiple.parms", clazz.getName());
            }
        }
        final FunctionObject ctor = new FunctionObject(className, ctorMember, scope);
        if (ctor.isVarArgsMethod()) {
            throw Context.reportRuntimeError1("msg.varargs.ctor", ctorMember.getName());
        }
        ctor.initAsConstructor(scope, proto);
        Method finishInit = null;
        final HashSet<String> staticNames = new HashSet<String>();
        final HashSet<String> instanceNames = new HashSet<String>();
        Method[] array;
        for (int length = (array = methods).length, k = 0; k < length; ++k) {
            final Method method2 = array[k];
            if (method2 != ctorMember) {
                String name2 = method2.getName();
                if (name2.equals("finishInit")) {
                    final Class[] parmTypes2 = method2.getParameterTypes();
                    if (parmTypes2.length == 3 && parmTypes2[0] == ScriptRuntime.ScriptableClass && parmTypes2[1] == FunctionObject.class && parmTypes2[2] == ScriptRuntime.ScriptableClass && Modifier.isStatic(method2.getModifiers())) {
                        finishInit = method2;
                        continue;
                    }
                }
                if (name2.indexOf(36) == -1) {
                    if (!name2.equals("jsConstructor")) {
                        Annotation annotation = null;
                        String prefix = null;
                        if (method2.isAnnotationPresent(JSFunction.class)) {
                            annotation = method2.getAnnotation(JSFunction.class);
                        }
                        else if (method2.isAnnotationPresent(JSStaticFunction.class)) {
                            annotation = method2.getAnnotation(JSStaticFunction.class);
                        }
                        else if (method2.isAnnotationPresent(JSGetter.class)) {
                            annotation = method2.getAnnotation(JSGetter.class);
                        }
                        else if (method2.isAnnotationPresent(JSSetter.class)) {
                            continue;
                        }
                        if (annotation == null) {
                            if (name2.startsWith("jsFunction_")) {
                                prefix = "jsFunction_";
                            }
                            else if (name2.startsWith("jsStaticFunction_")) {
                                prefix = "jsStaticFunction_";
                            }
                            else if (name2.startsWith("jsGet_")) {
                                prefix = "jsGet_";
                            }
                            else if (annotation == null) {
                                continue;
                            }
                        }
                        final boolean isStatic = annotation instanceof JSStaticFunction || prefix == "jsStaticFunction_";
                        final HashSet<String> names = isStatic ? staticNames : instanceNames;
                        final String propName = getPropertyName(name2, prefix, annotation);
                        if (names.contains(propName)) {
                            throw Context.reportRuntimeError2("duplicate.defineClass.name", name2, propName);
                        }
                        names.add(propName);
                        name2 = propName;
                        if (annotation instanceof JSGetter || prefix == "jsGet_") {
                            if (!(proto instanceof ScriptableObject)) {
                                throw Context.reportRuntimeError2("msg.extend.scriptable", proto.getClass().toString(), name2);
                            }
                            final Method setter = findSetterMethod(methods, name2, "jsSet_");
                            final int attr = 0x6 | ((setter == null) ? 1 : 0);
                            ((ScriptableObject)proto).defineProperty(name2, null, method2, setter, attr);
                        }
                        else {
                            if (isStatic && !Modifier.isStatic(method2.getModifiers())) {
                                throw Context.reportRuntimeError("jsStaticFunction must be used with static method.");
                            }
                            final FunctionObject f = new FunctionObject(name2, method2, proto);
                            if (f.isVarArgsConstructor()) {
                                throw Context.reportRuntimeError1("msg.varargs.fun", ctorMember.getName());
                            }
                            defineProperty(isStatic ? ctor : proto, name2, f, 2);
                            if (sealed) {
                                f.sealObject();
                            }
                        }
                    }
                }
            }
        }
        if (finishInit != null) {
            final Object[] finishArgs = { scope, ctor, proto };
            finishInit.invoke(null, finishArgs);
        }
        if (sealed) {
            ctor.sealObject();
            if (proto instanceof ScriptableObject) {
                ((ScriptableObject)proto).sealObject();
            }
        }
        return ctor;
    }
    
    private static Member findAnnotatedMember(final AccessibleObject[] members, final Class<? extends Annotation> annotation) {
        for (final AccessibleObject member : members) {
            if (member.isAnnotationPresent(annotation)) {
                return (Member)member;
            }
        }
        return null;
    }
    
    private static Method findSetterMethod(final Method[] methods, final String name, final String prefix) {
        final String newStyleName = "set" + Character.toUpperCase(name.charAt(0)) + name.substring(1);
        for (final Method method : methods) {
            final JSSetter annotation = method.getAnnotation(JSSetter.class);
            if (annotation != null && (name.equals(annotation.value()) || ("".equals(annotation.value()) && newStyleName.equals(method.getName())))) {
                return method;
            }
        }
        final String oldStyleName = String.valueOf(prefix) + name;
        for (final Method method2 : methods) {
            if (oldStyleName.equals(method2.getName())) {
                return method2;
            }
        }
        return null;
    }
    
    private static String getPropertyName(final String methodName, final String prefix, final Annotation annotation) {
        if (prefix != null) {
            return methodName.substring(prefix.length());
        }
        String propName = null;
        if (annotation instanceof JSGetter) {
            propName = ((JSGetter)annotation).value();
            if ((propName == null || propName.length() == 0) && methodName.length() > 3 && methodName.startsWith("get")) {
                propName = methodName.substring(3);
                if (Character.isUpperCase(propName.charAt(0))) {
                    if (propName.length() == 1) {
                        propName = propName.toLowerCase();
                    }
                    else if (!Character.isUpperCase(propName.charAt(1))) {
                        propName = String.valueOf(Character.toLowerCase(propName.charAt(0))) + propName.substring(1);
                    }
                }
            }
        }
        else if (annotation instanceof JSFunction) {
            propName = ((JSFunction)annotation).value();
        }
        else if (annotation instanceof JSStaticFunction) {
            propName = ((JSStaticFunction)annotation).value();
        }
        if (propName == null || propName.length() == 0) {
            propName = methodName;
        }
        return propName;
    }
    
    private static <T extends Scriptable> Class<T> extendsScriptable(final Class<?> c) {
        if (ScriptRuntime.ScriptableClass.isAssignableFrom(c)) {
            return (Class<T>)c;
        }
        return null;
    }
    
    public void defineProperty(final String propertyName, final Object value, final int attributes) {
        this.checkNotSealed(propertyName, 0);
        this.put(propertyName, this, value);
        this.setAttributes(propertyName, attributes);
    }
    
    public static void defineProperty(final Scriptable destination, final String propertyName, final Object value, final int attributes) {
        if (!(destination instanceof ScriptableObject)) {
            destination.put(propertyName, destination, value);
            return;
        }
        final ScriptableObject so = (ScriptableObject)destination;
        so.defineProperty(propertyName, value, attributes);
    }
    
    public static void defineConstProperty(final Scriptable destination, final String propertyName) {
        if (destination instanceof ConstProperties) {
            final ConstProperties cp = (ConstProperties)destination;
            cp.defineConst(propertyName, destination);
        }
        else {
            defineProperty(destination, propertyName, Undefined.instance, 13);
        }
    }
    
    public void defineProperty(final String propertyName, final Class<?> clazz, int attributes) {
        final int length = propertyName.length();
        if (length == 0) {
            throw new IllegalArgumentException();
        }
        final char[] buf = new char[3 + length];
        propertyName.getChars(0, length, buf, 3);
        buf[3] = Character.toUpperCase(buf[3]);
        buf[0] = 'g';
        buf[1] = 'e';
        buf[2] = 't';
        final String getterName = new String(buf);
        buf[0] = 's';
        final String setterName = new String(buf);
        final Method[] methods = FunctionObject.getMethodList(clazz);
        final Method getter = FunctionObject.findSingleMethod(methods, getterName);
        final Method setter = FunctionObject.findSingleMethod(methods, setterName);
        if (setter == null) {
            attributes |= 0x1;
        }
        this.defineProperty(propertyName, null, getter, (setter == null) ? null : setter, attributes);
    }
    
    public void defineProperty(final String propertyName, final Object delegateTo, final Method getter, final Method setter, final int attributes) {
        MemberBox getterBox = null;
        if (getter != null) {
            getterBox = new MemberBox(getter);
            boolean delegatedForm;
            if (!Modifier.isStatic(getter.getModifiers())) {
                delegatedForm = (delegateTo != null);
                getterBox.delegateTo = delegateTo;
            }
            else {
                delegatedForm = true;
                getterBox.delegateTo = Void.TYPE;
            }
            String errorId = null;
            final Class[] parmTypes = getter.getParameterTypes();
            if (parmTypes.length == 0) {
                if (delegatedForm) {
                    errorId = "msg.obj.getter.parms";
                }
            }
            else if (parmTypes.length == 1) {
                final Object argType = parmTypes[0];
                if (argType != ScriptRuntime.ScriptableClass && argType != ScriptRuntime.ScriptableObjectClass) {
                    errorId = "msg.bad.getter.parms";
                }
                else if (!delegatedForm) {
                    errorId = "msg.bad.getter.parms";
                }
            }
            else {
                errorId = "msg.bad.getter.parms";
            }
            if (errorId != null) {
                throw Context.reportRuntimeError1(errorId, getter.toString());
            }
        }
        MemberBox setterBox = null;
        if (setter != null) {
            if (setter.getReturnType() != Void.TYPE) {
                throw Context.reportRuntimeError1("msg.setter.return", setter.toString());
            }
            setterBox = new MemberBox(setter);
            boolean delegatedForm2;
            if (!Modifier.isStatic(setter.getModifiers())) {
                delegatedForm2 = (delegateTo != null);
                setterBox.delegateTo = delegateTo;
            }
            else {
                delegatedForm2 = true;
                setterBox.delegateTo = Void.TYPE;
            }
            String errorId2 = null;
            final Class[] parmTypes2 = setter.getParameterTypes();
            if (parmTypes2.length == 1) {
                if (delegatedForm2) {
                    errorId2 = "msg.setter2.expected";
                }
            }
            else if (parmTypes2.length == 2) {
                final Object argType2 = parmTypes2[0];
                if (argType2 != ScriptRuntime.ScriptableClass && argType2 != ScriptRuntime.ScriptableObjectClass) {
                    errorId2 = "msg.setter2.parms";
                }
                else if (!delegatedForm2) {
                    errorId2 = "msg.setter1.parms";
                }
            }
            else {
                errorId2 = "msg.setter.parms";
            }
            if (errorId2 != null) {
                throw Context.reportRuntimeError1(errorId2, setter.toString());
            }
        }
        final GetterSlot gslot = (GetterSlot)this.getSlot(propertyName, 0, 4);
        gslot.setAttributes(attributes);
        gslot.getter = getterBox;
        gslot.setter = setterBox;
    }
    
    public void defineOwnProperties(final Context cx, final ScriptableObject props) {
        final Object[] ids = props.getIds();
        final ScriptableObject[] descs = new ScriptableObject[ids.length];
        for (int i = 0, len = ids.length; i < len; ++i) {
            final Object descObj = ScriptRuntime.getObjectElem(props, ids[i], cx);
            final ScriptableObject desc = ensureScriptableObject(descObj);
            this.checkPropertyDefinition(desc);
            descs[i] = desc;
        }
        for (int i = 0, len = ids.length; i < len; ++i) {
            this.defineOwnProperty(cx, ids[i], descs[i]);
        }
    }
    
    public void defineOwnProperty(final Context cx, final Object id, final ScriptableObject desc) {
        this.checkPropertyDefinition(desc);
        this.defineOwnProperty(cx, id, desc, true);
    }
    
    protected void defineOwnProperty(final Context cx, final Object id, final ScriptableObject desc, final boolean checkValid) {
        Slot slot = this.getSlot(cx, id, 1);
        final boolean isNew = slot == null;
        if (checkValid) {
            final ScriptableObject current = (slot == null) ? null : slot.getPropertyDescriptor(cx, this);
            final String name = ScriptRuntime.toString(id);
            this.checkPropertyChange(name, current, desc);
        }
        final boolean isAccessor = this.isAccessorDescriptor(desc);
        int attributes;
        if (slot == null) {
            slot = this.getSlot(cx, id, isAccessor ? 4 : 2);
            attributes = this.applyDescriptorToAttributeBitset(7, desc);
        }
        else {
            attributes = this.applyDescriptorToAttributeBitset(slot.getAttributes(), desc);
        }
        slot = unwrapSlot(slot);
        if (isAccessor) {
            if (!(slot instanceof GetterSlot)) {
                slot = this.getSlot(cx, id, 4);
            }
            final GetterSlot gslot = (GetterSlot)slot;
            final Object getter = getProperty(desc, "get");
            if (getter != ScriptableObject.NOT_FOUND) {
                gslot.getter = getter;
            }
            final Object setter = getProperty(desc, "set");
            if (setter != ScriptableObject.NOT_FOUND) {
                gslot.setter = setter;
            }
            gslot.value = Undefined.instance;
            gslot.setAttributes(attributes);
        }
        else {
            if (slot instanceof GetterSlot && this.isDataDescriptor(desc)) {
                slot = this.getSlot(cx, id, 5);
            }
            final Object value = getProperty(desc, "value");
            if (value != ScriptableObject.NOT_FOUND) {
                slot.value = value;
            }
            else if (isNew) {
                slot.value = Undefined.instance;
            }
            slot.setAttributes(attributes);
        }
    }
    
    protected void checkPropertyDefinition(final ScriptableObject desc) {
        final Object getter = getProperty(desc, "get");
        if (getter != ScriptableObject.NOT_FOUND && getter != Undefined.instance && !(getter instanceof Callable)) {
            throw ScriptRuntime.notFunctionError(getter);
        }
        final Object setter = getProperty(desc, "set");
        if (setter != ScriptableObject.NOT_FOUND && setter != Undefined.instance && !(setter instanceof Callable)) {
            throw ScriptRuntime.notFunctionError(setter);
        }
        if (this.isDataDescriptor(desc) && this.isAccessorDescriptor(desc)) {
            throw ScriptRuntime.typeError0("msg.both.data.and.accessor.desc");
        }
    }
    
    protected void checkPropertyChange(final String id, final ScriptableObject current, final ScriptableObject desc) {
        if (current == null) {
            if (!this.isExtensible()) {
                throw ScriptRuntime.typeError0("msg.not.extensible");
            }
        }
        else if (isFalse(current.get("configurable", current))) {
            if (isTrue(getProperty(desc, "configurable"))) {
                throw ScriptRuntime.typeError1("msg.change.configurable.false.to.true", id);
            }
            if (isTrue(current.get("enumerable", current)) != isTrue(getProperty(desc, "enumerable"))) {
                throw ScriptRuntime.typeError1("msg.change.enumerable.with.configurable.false", id);
            }
            final boolean isData = this.isDataDescriptor(desc);
            final boolean isAccessor = this.isAccessorDescriptor(desc);
            if (isData || isAccessor) {
                if (isData && this.isDataDescriptor(current)) {
                    if (isFalse(current.get("writable", current))) {
                        if (isTrue(getProperty(desc, "writable"))) {
                            throw ScriptRuntime.typeError1("msg.change.writable.false.to.true.with.configurable.false", id);
                        }
                        if (!this.sameValue(getProperty(desc, "value"), current.get("value", current))) {
                            throw ScriptRuntime.typeError1("msg.change.value.with.writable.false", id);
                        }
                    }
                }
                else if (isAccessor && this.isAccessorDescriptor(current)) {
                    if (!this.sameValue(getProperty(desc, "set"), current.get("set", current))) {
                        throw ScriptRuntime.typeError1("msg.change.setter.with.configurable.false", id);
                    }
                    if (!this.sameValue(getProperty(desc, "get"), current.get("get", current))) {
                        throw ScriptRuntime.typeError1("msg.change.getter.with.configurable.false", id);
                    }
                }
                else {
                    if (this.isDataDescriptor(current)) {
                        throw ScriptRuntime.typeError1("msg.change.property.data.to.accessor.with.configurable.false", id);
                    }
                    throw ScriptRuntime.typeError1("msg.change.property.accessor.to.data.with.configurable.false", id);
                }
            }
        }
    }
    
    protected static boolean isTrue(final Object value) {
        return value != ScriptableObject.NOT_FOUND && ScriptRuntime.toBoolean(value);
    }
    
    protected static boolean isFalse(final Object value) {
        return !isTrue(value);
    }
    
    protected boolean sameValue(final Object newValue, Object currentValue) {
        if (newValue == ScriptableObject.NOT_FOUND) {
            return true;
        }
        if (currentValue == ScriptableObject.NOT_FOUND) {
            currentValue = Undefined.instance;
        }
        if (currentValue instanceof Number && newValue instanceof Number) {
            final double d1 = ((Number)currentValue).doubleValue();
            final double d2 = ((Number)newValue).doubleValue();
            if (Double.isNaN(d1) && Double.isNaN(d2)) {
                return true;
            }
            if (d1 == 0.0 && Double.doubleToLongBits(d1) != Double.doubleToLongBits(d2)) {
                return false;
            }
        }
        return ScriptRuntime.shallowEq(currentValue, newValue);
    }
    
    protected int applyDescriptorToAttributeBitset(int attributes, final ScriptableObject desc) {
        final Object enumerable = getProperty(desc, "enumerable");
        if (enumerable != ScriptableObject.NOT_FOUND) {
            attributes = (ScriptRuntime.toBoolean(enumerable) ? (attributes & 0xFFFFFFFD) : (attributes | 0x2));
        }
        final Object writable = getProperty(desc, "writable");
        if (writable != ScriptableObject.NOT_FOUND) {
            attributes = (ScriptRuntime.toBoolean(writable) ? (attributes & 0xFFFFFFFE) : (attributes | 0x1));
        }
        final Object configurable = getProperty(desc, "configurable");
        if (configurable != ScriptableObject.NOT_FOUND) {
            attributes = (ScriptRuntime.toBoolean(configurable) ? (attributes & 0xFFFFFFFB) : (attributes | 0x4));
        }
        return attributes;
    }
    
    protected boolean isDataDescriptor(final ScriptableObject desc) {
        return hasProperty(desc, "value") || hasProperty(desc, "writable");
    }
    
    protected boolean isAccessorDescriptor(final ScriptableObject desc) {
        return hasProperty(desc, "get") || hasProperty(desc, "set");
    }
    
    protected boolean isGenericDescriptor(final ScriptableObject desc) {
        return !this.isDataDescriptor(desc) && !this.isAccessorDescriptor(desc);
    }
    
    protected static Scriptable ensureScriptable(final Object arg) {
        if (!(arg instanceof Scriptable)) {
            throw ScriptRuntime.typeError1("msg.arg.not.object", ScriptRuntime.typeof(arg));
        }
        return (Scriptable)arg;
    }
    
    protected static ScriptableObject ensureScriptableObject(final Object arg) {
        if (!(arg instanceof ScriptableObject)) {
            throw ScriptRuntime.typeError1("msg.arg.not.object", ScriptRuntime.typeof(arg));
        }
        return (ScriptableObject)arg;
    }
    
    public void defineFunctionProperties(final String[] names, final Class<?> clazz, final int attributes) {
        final Method[] methods = FunctionObject.getMethodList(clazz);
        for (int i = 0; i < names.length; ++i) {
            final String name = names[i];
            final Method m = FunctionObject.findSingleMethod(methods, name);
            if (m == null) {
                throw Context.reportRuntimeError2("msg.method.not.found", name, clazz.getName());
            }
            final FunctionObject f = new FunctionObject(name, m, this);
            this.defineProperty(name, f, attributes);
        }
    }
    
    public static Scriptable getObjectPrototype(final Scriptable scope) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scope), TopLevel.Builtins.Object);
    }
    
    public static Scriptable getFunctionPrototype(final Scriptable scope) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scope), TopLevel.Builtins.Function);
    }
    
    public static Scriptable getArrayPrototype(final Scriptable scope) {
        return TopLevel.getBuiltinPrototype(getTopLevelScope(scope), TopLevel.Builtins.Array);
    }
    
    public static Scriptable getClassPrototype(Scriptable scope, final String className) {
        scope = getTopLevelScope(scope);
        final Object ctor = getProperty(scope, className);
        Object proto;
        if (ctor instanceof BaseFunction) {
            proto = ((BaseFunction)ctor).getPrototypeProperty();
        }
        else {
            if (!(ctor instanceof Scriptable)) {
                return null;
            }
            final Scriptable ctorObj = (Scriptable)ctor;
            proto = ctorObj.get("prototype", ctorObj);
        }
        if (proto instanceof Scriptable) {
            return (Scriptable)proto;
        }
        return null;
    }
    
    public static Scriptable getTopLevelScope(Scriptable obj) {
        while (true) {
            final Scriptable parent = obj.getParentScope();
            if (parent == null) {
                break;
            }
            obj = parent;
        }
        return obj;
    }
    
    public boolean isExtensible() {
        return this.isExtensible;
    }
    
    public void preventExtensions() {
        this.isExtensible = false;
    }
    
    public synchronized void sealObject() {
        if (this.count >= 0) {
            for (Slot slot = this.firstAdded; slot != null; slot = slot.orderedNext) {
                final Object value = slot.value;
                if (value instanceof LazilyLoadedCtor) {
                    final LazilyLoadedCtor initializer = (LazilyLoadedCtor)value;
                    try {
                        initializer.init();
                    }
                    finally {
                        slot.value = initializer.getValue();
                    }
                    slot.value = initializer.getValue();
                }
            }
            this.count ^= -1;
        }
    }
    
    public final boolean isSealed() {
        return this.count < 0;
    }
    
    private void checkNotSealed(final String name, final int index) {
        if (!this.isSealed()) {
            return;
        }
        final String str = (name != null) ? name : Integer.toString(index);
        throw Context.reportRuntimeError1("msg.modify.sealed", str);
    }
    
    public static Object getProperty(Scriptable obj, final String name) {
        final Scriptable start = obj;
        Object result;
        do {
            result = obj.get(name, start);
            if (result != Scriptable.NOT_FOUND) {
                break;
            }
            obj = obj.getPrototype();
        } while (obj != null);
        return result;
    }
    
    public static <T> T getTypedProperty(final Scriptable s, final int index, final Class<T> type) {
        Object val = getProperty(s, index);
        if (val == Scriptable.NOT_FOUND) {
            val = null;
        }
        return type.cast(Context.jsToJava(val, type));
    }
    
    public static Object getProperty(Scriptable obj, final int index) {
        final Scriptable start = obj;
        Object result;
        do {
            result = obj.get(index, start);
            if (result != Scriptable.NOT_FOUND) {
                break;
            }
            obj = obj.getPrototype();
        } while (obj != null);
        return result;
    }
    
    public static <T> T getTypedProperty(final Scriptable s, final String name, final Class<T> type) {
        Object val = getProperty(s, name);
        if (val == Scriptable.NOT_FOUND) {
            val = null;
        }
        return type.cast(Context.jsToJava(val, type));
    }
    
    public static boolean hasProperty(final Scriptable obj, final String name) {
        return getBase(obj, name) != null;
    }
    
    public static void redefineProperty(final Scriptable obj, final String name, final boolean isConst) {
        final Scriptable base = getBase(obj, name);
        if (base == null) {
            return;
        }
        if (base instanceof ConstProperties) {
            final ConstProperties cp = (ConstProperties)base;
            if (cp.isConst(name)) {
                throw ScriptRuntime.typeError1("msg.const.redecl", name);
            }
        }
        if (isConst) {
            throw ScriptRuntime.typeError1("msg.var.redecl", name);
        }
    }
    
    public static boolean hasProperty(final Scriptable obj, final int index) {
        return getBase(obj, index) != null;
    }
    
    public static void putProperty(final Scriptable obj, final String name, final Object value) {
        Scriptable base = getBase(obj, name);
        if (base == null) {
            base = obj;
        }
        base.put(name, obj, value);
    }
    
    public static void putConstProperty(final Scriptable obj, final String name, final Object value) {
        Scriptable base = getBase(obj, name);
        if (base == null) {
            base = obj;
        }
        if (base instanceof ConstProperties) {
            ((ConstProperties)base).putConst(name, obj, value);
        }
    }
    
    public static void putProperty(final Scriptable obj, final int index, final Object value) {
        Scriptable base = getBase(obj, index);
        if (base == null) {
            base = obj;
        }
        base.put(index, obj, value);
    }
    
    public static boolean deleteProperty(final Scriptable obj, final String name) {
        final Scriptable base = getBase(obj, name);
        if (base == null) {
            return true;
        }
        base.delete(name);
        return !base.has(name, obj);
    }
    
    public static boolean deleteProperty(final Scriptable obj, final int index) {
        final Scriptable base = getBase(obj, index);
        if (base == null) {
            return true;
        }
        base.delete(index);
        return !base.has(index, obj);
    }
    
    public static Object[] getPropertyIds(Scriptable obj) {
        if (obj == null) {
            return ScriptRuntime.emptyArgs;
        }
        Object[] result = obj.getIds();
        ObjToIntMap map = null;
        while (true) {
            obj = obj.getPrototype();
            if (obj == null) {
                break;
            }
            final Object[] ids = obj.getIds();
            if (ids.length == 0) {
                continue;
            }
            if (map == null) {
                if (result.length == 0) {
                    result = ids;
                    continue;
                }
                map = new ObjToIntMap(result.length + ids.length);
                for (int i = 0; i != result.length; ++i) {
                    map.intern(result[i]);
                }
                result = null;
            }
            for (int i = 0; i != ids.length; ++i) {
                map.intern(ids[i]);
            }
        }
        if (map != null) {
            result = map.getKeys();
        }
        return result;
    }
    
    public static Object callMethod(final Scriptable obj, final String methodName, final Object[] args) {
        return callMethod(null, obj, methodName, args);
    }
    
    public static Object callMethod(final Context cx, final Scriptable obj, final String methodName, final Object[] args) {
        final Object funObj = getProperty(obj, methodName);
        if (!(funObj instanceof Function)) {
            throw ScriptRuntime.notFunctionError(obj, methodName);
        }
        final Function fun = (Function)funObj;
        final Scriptable scope = getTopLevelScope(obj);
        if (cx != null) {
            return fun.call(cx, scope, obj, args);
        }
        return Context.call(null, fun, scope, obj, args);
    }
    
    private static Scriptable getBase(Scriptable obj, final String name) {
        while (!obj.has(name, obj)) {
            obj = obj.getPrototype();
            if (obj == null) {
                return obj;
            }
        }
        return obj;
    }
    
    private static Scriptable getBase(Scriptable obj, final int index) {
        while (!obj.has(index, obj)) {
            obj = obj.getPrototype();
            if (obj == null) {
                return obj;
            }
        }
        return obj;
    }
    
    public final Object getAssociatedValue(final Object key) {
        final Map<Object, Object> h = this.associatedValues;
        if (h == null) {
            return null;
        }
        return h.get(key);
    }
    
    public static Object getTopScopeValue(Scriptable scope, final Object key) {
        scope = getTopLevelScope(scope);
        do {
            if (scope instanceof ScriptableObject) {
                final ScriptableObject so = (ScriptableObject)scope;
                final Object value = so.getAssociatedValue(key);
                if (value != null) {
                    return value;
                }
            }
            scope = scope.getPrototype();
        } while (scope != null);
        return null;
    }
    
    public final synchronized Object associateValue(final Object key, final Object value) {
        if (value == null) {
            throw new IllegalArgumentException();
        }
        Map<Object, Object> h = this.associatedValues;
        if (h == null) {
            h = new HashMap<Object, Object>();
            this.associatedValues = h;
        }
        return Kit.initHash(h, key, value);
    }
    
    private boolean putImpl(final String name, final int index, final Scriptable start, final Object value) {
        if (!this.isExtensible) {
            final Context cx = Context.getContext();
            if (cx.isStrictMode()) {
                throw ScriptRuntime.typeError0("msg.not.extensible");
            }
        }
        Slot slot;
        if (this != start) {
            slot = this.getSlot(name, index, 1);
            if (slot == null) {
                return false;
            }
        }
        else if (!this.isExtensible) {
            slot = this.getSlot(name, index, 1);
            if (slot == null) {
                return true;
            }
        }
        else {
            if (this.count < 0) {
                this.checkNotSealed(name, index);
            }
            slot = this.getSlot(name, index, 2);
        }
        return slot.setValue(value, this, start);
    }
    
    private boolean putConstImpl(final String name, final int index, final Scriptable start, final Object value, final int constFlag) {
        assert constFlag != 0;
        if (!this.isExtensible) {
            final Context cx = Context.getContext();
            if (cx.isStrictMode()) {
                throw ScriptRuntime.typeError0("msg.not.extensible");
            }
        }
        Slot slot;
        if (this != start) {
            slot = this.getSlot(name, index, 1);
            if (slot == null) {
                return false;
            }
        }
        else if (!this.isExtensible()) {
            slot = this.getSlot(name, index, 1);
            if (slot == null) {
                return true;
            }
        }
        else {
            this.checkNotSealed(name, index);
            slot = unwrapSlot(this.getSlot(name, index, 3));
            final int attr = slot.getAttributes();
            if ((attr & 0x1) == 0x0) {
                throw Context.reportRuntimeError1("msg.var.redecl", name);
            }
            if ((attr & 0x8) != 0x0) {
                slot.value = value;
                if (constFlag != 8) {
                    slot.setAttributes(attr & 0xFFFFFFF7);
                }
            }
            return true;
        }
        return slot.setValue(value, this, start);
    }
    
    private Slot findAttributeSlot(final String name, final int index, final int accessType) {
        final Slot slot = this.getSlot(name, index, accessType);
        if (slot == null) {
            final String str = (name != null) ? name : Integer.toString(index);
            throw Context.reportRuntimeError1("msg.prop.not.found", str);
        }
        return slot;
    }
    
    private static Slot unwrapSlot(final Slot slot) {
        return (slot instanceof RelinkedSlot) ? ((RelinkedSlot)slot).slot : slot;
    }
    
    private Slot getSlot(final String name, final int index, final int accessType) {
        final Slot[] slotsLocalRef = this.slots;
        if (slotsLocalRef == null && accessType == 1) {
            return null;
        }
        final int indexOrHash = (name != null) ? name.hashCode() : index;
        if (slotsLocalRef != null) {
            final int slotIndex = getSlotIndex(slotsLocalRef.length, indexOrHash);
            Slot slot;
            for (slot = slotsLocalRef[slotIndex]; slot != null; slot = slot.next) {
                final Object sname = slot.name;
                if (indexOrHash == slot.indexOrHash) {
                    if (sname == name) {
                        break;
                    }
                    if (name != null && name.equals(sname)) {
                        break;
                    }
                }
            }
            switch (accessType) {
                case 1: {
                    return slot;
                }
                case 2:
                case 3: {
                    if (slot != null) {
                        return slot;
                    }
                    break;
                }
                case 4: {
                    slot = unwrapSlot(slot);
                    if (slot instanceof GetterSlot) {
                        return slot;
                    }
                    break;
                }
                case 5: {
                    slot = unwrapSlot(slot);
                    if (!(slot instanceof GetterSlot)) {
                        return slot;
                    }
                    break;
                }
            }
        }
        return this.createSlot(name, indexOrHash, accessType);
    }
    
    private synchronized Slot createSlot(final String name, final int indexOrHash, final int accessType) {
        Slot[] slotsLocalRef = this.slots;
        int insertPos;
        if (this.count == 0) {
            slotsLocalRef = new Slot[4];
            this.slots = slotsLocalRef;
            insertPos = getSlotIndex(slotsLocalRef.length, indexOrHash);
        }
        else {
            final int tableSize = slotsLocalRef.length;
            insertPos = getSlotIndex(tableSize, indexOrHash);
            Slot slot;
            Slot prev;
            for (prev = (slot = slotsLocalRef[insertPos]); slot != null; slot = slot.next) {
                if (slot.indexOrHash == indexOrHash) {
                    if (slot.name == name) {
                        break;
                    }
                    if (name != null && name.equals(slot.name)) {
                        break;
                    }
                }
                prev = slot;
            }
            if (slot != null) {
                final Slot inner = unwrapSlot(slot);
                Slot newSlot;
                if (accessType == 4 && !(inner instanceof GetterSlot)) {
                    newSlot = new GetterSlot(name, indexOrHash, inner.getAttributes());
                }
                else if (accessType == 5 && inner instanceof GetterSlot) {
                    newSlot = new Slot(name, indexOrHash, inner.getAttributes());
                }
                else {
                    if (accessType == 3) {
                        return null;
                    }
                    return inner;
                }
                newSlot.value = inner.value;
                newSlot.next = slot.next;
                if (this.lastAdded != null) {
                    this.lastAdded.orderedNext = newSlot;
                }
                if (this.firstAdded == null) {
                    this.firstAdded = newSlot;
                }
                this.lastAdded = newSlot;
                if (prev == slot) {
                    slotsLocalRef[insertPos] = newSlot;
                }
                else {
                    prev.next = newSlot;
                }
                slot.markDeleted();
                return newSlot;
            }
            if (4 * (this.count + 1) > 3 * slotsLocalRef.length) {
                slotsLocalRef = new Slot[slotsLocalRef.length * 2];
                copyTable(this.slots, slotsLocalRef, this.count);
                this.slots = slotsLocalRef;
                insertPos = getSlotIndex(slotsLocalRef.length, indexOrHash);
            }
        }
        final Slot newSlot2 = (accessType == 4) ? new GetterSlot(name, indexOrHash, 0) : new Slot(name, indexOrHash, 0);
        if (accessType == 3) {
            newSlot2.setAttributes(13);
        }
        ++this.count;
        if (this.lastAdded != null) {
            this.lastAdded.orderedNext = newSlot2;
        }
        if (this.firstAdded == null) {
            this.firstAdded = newSlot2;
        }
        addKnownAbsentSlot(slotsLocalRef, this.lastAdded = newSlot2, insertPos);
        return newSlot2;
    }
    
    private synchronized void removeSlot(final String name, final int index) {
        final int indexOrHash = (name != null) ? name.hashCode() : index;
        final Slot[] slotsLocalRef = this.slots;
        if (this.count != 0) {
            final int tableSize = slotsLocalRef.length;
            final int slotIndex = getSlotIndex(tableSize, indexOrHash);
            Slot slot;
            Slot prev;
            for (prev = (slot = slotsLocalRef[slotIndex]); slot != null; slot = slot.next) {
                if (slot.indexOrHash == indexOrHash) {
                    if (slot.name == name) {
                        break;
                    }
                    if (name != null && name.equals(slot.name)) {
                        break;
                    }
                }
                prev = slot;
            }
            if (slot != null) {
                if ((slot.getAttributes() & 0x4) != 0x0) {
                    final Context cx = Context.getContext();
                    if (cx.isStrictMode()) {
                        throw ScriptRuntime.typeError1("msg.delete.property.with.configurable.false", name);
                    }
                }
                else {
                    --this.count;
                    if (prev == slot) {
                        slotsLocalRef[slotIndex] = slot.next;
                    }
                    else {
                        prev.next = slot.next;
                    }
                    final Slot deleted = unwrapSlot(slot);
                    if (deleted == this.firstAdded) {
                        prev = null;
                        this.firstAdded = deleted.orderedNext;
                    }
                    else {
                        for (prev = this.firstAdded; prev.orderedNext != deleted; prev = prev.orderedNext) {}
                        prev.orderedNext = deleted.orderedNext;
                    }
                    if (deleted == this.lastAdded) {
                        this.lastAdded = prev;
                    }
                    slot.markDeleted();
                }
            }
        }
    }
    
    private static int getSlotIndex(final int tableSize, final int indexOrHash) {
        return indexOrHash & tableSize - 1;
    }
    
    private static void copyTable(final Slot[] oldSlots, final Slot[] newSlots, int count) {
        if (count == 0) {
            throw Kit.codeBug();
        }
        final int tableSize = newSlots.length;
        int i = oldSlots.length;
    Block_3:
        while (true) {
            --i;
            Slot slot = oldSlots[i];
            while (slot != null) {
                final int insertPos = getSlotIndex(tableSize, slot.indexOrHash);
                final Slot insSlot = (slot.next == null) ? slot : new RelinkedSlot(slot);
                addKnownAbsentSlot(newSlots, insSlot, insertPos);
                slot = slot.next;
                if (--count == 0) {
                    break Block_3;
                }
            }
        }
    }
    
    private static void addKnownAbsentSlot(final Slot[] slots, final Slot slot, final int insertPos) {
        if (slots[insertPos] == null) {
            slots[insertPos] = slot;
        }
        else {
            Slot prev = slots[insertPos];
            for (Slot next = prev.next; next != null; next = prev.next) {
                prev = next;
            }
            prev.next = slot;
        }
    }
    
    Object[] getIds(final boolean getAll) {
        final Slot[] s = this.slots;
        final int externalLen = (this.externalData == null) ? 0 : this.externalData.getArrayLength();
        Object[] a;
        if (externalLen == 0) {
            a = ScriptRuntime.emptyArgs;
        }
        else {
            a = new Object[externalLen];
            for (int i = 0; i < externalLen; ++i) {
                a[i] = i;
            }
        }
        if (s == null) {
            return a;
        }
        int c = externalLen;
        Slot slot;
        for (slot = this.firstAdded; slot != null; slot = slot.orderedNext) {
            if (!slot.wasDeleted) {
                break;
            }
        }
        while (slot != null) {
            if (getAll || (slot.getAttributes() & 0x2) == 0x0) {
                if (c == externalLen) {
                    final Object[] oldA = a;
                    a = new Object[s.length + externalLen];
                    if (oldA != null) {
                        System.arraycopy(oldA, 0, a, 0, externalLen);
                    }
                }
                a[c++] = ((slot.name != null) ? slot.name : Integer.valueOf(slot.indexOrHash));
            }
            for (slot = slot.orderedNext; slot != null && slot.wasDeleted; slot = slot.orderedNext) {}
        }
        if (c == a.length + externalLen) {
            return a;
        }
        final Object[] result = new Object[c];
        System.arraycopy(a, 0, result, 0, c);
        final Context cx = Context.getCurrentContext();
        if (cx != null && cx.hasFeature(16)) {
            Arrays.sort(result, ScriptableObject.KEY_COMPARATOR);
        }
        return result;
    }
    
    private synchronized void writeObject(final ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        int objectsCount = this.count;
        if (objectsCount < 0) {
            objectsCount ^= -1;
        }
        if (objectsCount == 0) {
            out.writeInt(0);
        }
        else {
            out.writeInt(this.slots.length);
            Slot slot;
            for (slot = this.firstAdded; slot != null && slot.wasDeleted; slot = slot.orderedNext) {}
            this.firstAdded = slot;
            while (slot != null) {
                out.writeObject(slot);
                Slot next;
                for (next = slot.orderedNext; next != null && next.wasDeleted; next = next.orderedNext) {}
                slot.orderedNext = next;
                slot = next;
            }
        }
    }
    
    private void readObject(final ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        int tableSize = in.readInt();
        if (tableSize != 0) {
            if ((tableSize & tableSize - 1) != 0x0) {
                if (tableSize > 1073741824) {
                    throw new RuntimeException("Property table overflow");
                }
                int newSize;
                for (newSize = 4; newSize < tableSize; newSize <<= 1) {}
                tableSize = newSize;
            }
            this.slots = new Slot[tableSize];
            int objectsCount = this.count;
            if (objectsCount < 0) {
                objectsCount ^= -1;
            }
            Slot prev = null;
            for (int i = 0; i != objectsCount; ++i) {
                this.lastAdded = (Slot)in.readObject();
                if (i == 0) {
                    this.firstAdded = this.lastAdded;
                }
                else {
                    prev.orderedNext = this.lastAdded;
                }
                final int slotIndex = getSlotIndex(tableSize, this.lastAdded.indexOrHash);
                addKnownAbsentSlot(this.slots, this.lastAdded, slotIndex);
                prev = this.lastAdded;
            }
        }
    }
    
    protected ScriptableObject getOwnPropertyDescriptor(final Context cx, final Object id) {
        final Slot slot = this.getSlot(cx, id, 1);
        if (slot == null) {
            return null;
        }
        final Scriptable scope = this.getParentScope();
        return slot.getPropertyDescriptor(cx, (scope == null) ? this : scope);
    }
    
    protected Slot getSlot(final Context cx, final Object id, final int accessType) {
        final String name = ScriptRuntime.toStringIdOrIndex(cx, id);
        if (name == null) {
            return this.getSlot(null, ScriptRuntime.lastIndexResult(cx), accessType);
        }
        return this.getSlot(name, 0, accessType);
    }
    
    public int size() {
        return (this.count < 0) ? (~this.count) : this.count;
    }
    
    public boolean isEmpty() {
        return this.count == 0 || this.count == -1;
    }
    
    public Object get(final Object key) {
        Object value = null;
        if (key instanceof String) {
            value = this.get((String)key, this);
        }
        else if (key instanceof Number) {
            value = this.get(((Number)key).intValue(), this);
        }
        if (value == Scriptable.NOT_FOUND || value == Undefined.instance) {
            return null;
        }
        if (value instanceof Wrapper) {
            return ((Wrapper)value).unwrap();
        }
        return value;
    }
    
    private static class Slot implements Serializable
    {
        private static final long serialVersionUID = -6090581677123995491L;
        String name;
        int indexOrHash;
        private volatile short attributes;
        transient volatile boolean wasDeleted;
        volatile Object value;
        transient Slot next;
        transient volatile Slot orderedNext;
        
        Slot(final String name, final int indexOrHash, final int attributes) {
            this.name = name;
            this.indexOrHash = indexOrHash;
            this.attributes = (short)attributes;
        }
        
        private void readObject(final ObjectInputStream in) throws IOException, ClassNotFoundException {
            in.defaultReadObject();
            if (this.name != null) {
                this.indexOrHash = this.name.hashCode();
            }
        }
        
        boolean setValue(final Object value, final Scriptable owner, final Scriptable start) {
            if ((this.attributes & 0x1) != 0x0) {
                final Context cx = Context.getContext();
                if (cx.isStrictMode()) {
                    throw ScriptRuntime.typeError1("msg.modify.readonly", this.name);
                }
                return true;
            }
            else {
                if (owner == start) {
                    this.value = value;
                    return true;
                }
                return false;
            }
        }
        
        Object getValue(final Scriptable start) {
            return this.value;
        }
        
        int getAttributes() {
            return this.attributes;
        }
        
        synchronized void setAttributes(final int value) {
            ScriptableObject.checkValidAttributes(value);
            this.attributes = (short)value;
        }
        
        void markDeleted() {
            this.wasDeleted = true;
            this.value = null;
            this.name = null;
        }
        
        ScriptableObject getPropertyDescriptor(final Context cx, final Scriptable scope) {
            return ScriptableObject.buildDataDescriptor(scope, this.value, this.attributes);
        }
    }
    
    private static final class GetterSlot extends Slot
    {
        static final long serialVersionUID = -4900574849788797588L;
        Object getter;
        Object setter;
        
        GetterSlot(final String name, final int indexOrHash, final int attributes) {
            super(name, indexOrHash, attributes);
        }
        
        @Override
        ScriptableObject getPropertyDescriptor(final Context cx, final Scriptable scope) {
            final int attr = this.getAttributes();
            final ScriptableObject desc = new NativeObject();
            ScriptRuntime.setBuiltinProtoAndParent(desc, scope, TopLevel.Builtins.Object);
            desc.defineProperty("enumerable", (attr & 0x2) == 0x0, 0);
            desc.defineProperty("configurable", (attr & 0x4) == 0x0, 0);
            if (this.getter == null && this.setter == null) {
                desc.defineProperty("writable", (attr & 0x1) == 0x0, 0);
            }
            if (this.getter != null) {
                desc.defineProperty("get", this.getter, 0);
            }
            if (this.setter != null) {
                desc.defineProperty("set", this.setter, 0);
            }
            return desc;
        }
        
        @Override
        boolean setValue(final Object value, final Scriptable owner, final Scriptable start) {
            if (this.setter != null) {
                final Context cx = Context.getContext();
                if (this.setter instanceof MemberBox) {
                    final MemberBox nativeSetter = (MemberBox)this.setter;
                    final Class[] pTypes = nativeSetter.argTypes;
                    final Class<?> valueType = pTypes[pTypes.length - 1];
                    final int tag = FunctionObject.getTypeTag(valueType);
                    final Object actualArg = FunctionObject.convertArg(cx, start, value, tag);
                    Object setterThis;
                    Object[] args;
                    if (nativeSetter.delegateTo == null) {
                        setterThis = start;
                        args = new Object[] { actualArg };
                    }
                    else {
                        setterThis = nativeSetter.delegateTo;
                        args = new Object[] { start, actualArg };
                    }
                    nativeSetter.invoke(setterThis, args);
                }
                else if (this.setter instanceof Function) {
                    final Function f = (Function)this.setter;
                    f.call(cx, f.getParentScope(), start, new Object[] { value });
                }
                return true;
            }
            if (this.getter == null) {
                return super.setValue(value, owner, start);
            }
            final Context cx = Context.getContext();
            if (cx.isStrictMode() || cx.hasFeature(11)) {
                throw ScriptRuntime.typeError1("msg.set.prop.no.setter", this.name);
            }
            return true;
        }
        
        @Override
        Object getValue(final Scriptable start) {
            if (this.getter != null) {
                if (this.getter instanceof MemberBox) {
                    final MemberBox nativeGetter = (MemberBox)this.getter;
                    Object getterThis;
                    Object[] args;
                    if (nativeGetter.delegateTo == null) {
                        getterThis = start;
                        args = ScriptRuntime.emptyArgs;
                    }
                    else {
                        getterThis = nativeGetter.delegateTo;
                        args = new Object[] { start };
                    }
                    return nativeGetter.invoke(getterThis, args);
                }
                if (this.getter instanceof Function) {
                    final Function f = (Function)this.getter;
                    final Context cx = Context.getContext();
                    return f.call(cx, f.getParentScope(), start, ScriptRuntime.emptyArgs);
                }
            }
            Object val = this.value;
            if (val instanceof LazilyLoadedCtor) {
                final LazilyLoadedCtor initializer = (LazilyLoadedCtor)val;
                try {
                    initializer.init();
                }
                finally {
                    val = (this.value = initializer.getValue());
                }
                val = (this.value = initializer.getValue());
            }
            return val;
        }
        
        @Override
        void markDeleted() {
            super.markDeleted();
            this.getter = null;
            this.setter = null;
        }
    }
    
    private static class RelinkedSlot extends Slot
    {
        final Slot slot;
        
        RelinkedSlot(final Slot slot) {
            super(slot.name, slot.indexOrHash, slot.attributes);
            this.slot = unwrapSlot(slot);
        }
        
        @Override
        boolean setValue(final Object value, final Scriptable owner, final Scriptable start) {
            return this.slot.setValue(value, owner, start);
        }
        
        @Override
        Object getValue(final Scriptable start) {
            return this.slot.getValue(start);
        }
        
        @Override
        ScriptableObject getPropertyDescriptor(final Context cx, final Scriptable scope) {
            return this.slot.getPropertyDescriptor(cx, scope);
        }
        
        @Override
        int getAttributes() {
            return this.slot.getAttributes();
        }
        
        @Override
        void setAttributes(final int value) {
            this.slot.setAttributes(value);
        }
        
        @Override
        void markDeleted() {
            super.markDeleted();
            this.slot.markDeleted();
        }
        
        private void writeObject(final ObjectOutputStream out) throws IOException {
            out.writeObject(this.slot);
        }
    }
    
    private static final class KeyComparator implements Comparator<Object>
    {
        @Override
        public int compare(final Object o1, final Object o2) {
            if (o1 instanceof Integer) {
                if (!(o2 instanceof Integer)) {
                    return -1;
                }
                final int i1 = (int)o1;
                final int i2 = (int)o2;
                if (i1 < i2) {
                    return -1;
                }
                if (i1 > i2) {
                    return 1;
                }
                return 0;
            }
            else {
                if (o2 instanceof Integer) {
                    return 1;
                }
                return 0;
            }
        }
    }
}
