// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.util.AbstractCollection;
import java.util.NoSuchElementException;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;

public class NativeObject extends IdScriptableObject implements Map
{
    static final long serialVersionUID = -6345305608474346996L;
    private static final Object OBJECT_TAG;
    private static final int ConstructorId_getPrototypeOf = -1;
    private static final int ConstructorId_keys = -2;
    private static final int ConstructorId_getOwnPropertyNames = -3;
    private static final int ConstructorId_getOwnPropertyDescriptor = -4;
    private static final int ConstructorId_defineProperty = -5;
    private static final int ConstructorId_isExtensible = -6;
    private static final int ConstructorId_preventExtensions = -7;
    private static final int ConstructorId_defineProperties = -8;
    private static final int ConstructorId_create = -9;
    private static final int ConstructorId_isSealed = -10;
    private static final int ConstructorId_isFrozen = -11;
    private static final int ConstructorId_seal = -12;
    private static final int ConstructorId_freeze = -13;
    private static final int Id_constructor = 1;
    private static final int Id_toString = 2;
    private static final int Id_toLocaleString = 3;
    private static final int Id_valueOf = 4;
    private static final int Id_hasOwnProperty = 5;
    private static final int Id_propertyIsEnumerable = 6;
    private static final int Id_isPrototypeOf = 7;
    private static final int Id_toSource = 8;
    private static final int Id___defineGetter__ = 9;
    private static final int Id___defineSetter__ = 10;
    private static final int Id___lookupGetter__ = 11;
    private static final int Id___lookupSetter__ = 12;
    private static final int MAX_PROTOTYPE_ID = 12;
    
    static {
        OBJECT_TAG = "Object";
    }
    
    static void init(final Scriptable scope, final boolean sealed) {
        final NativeObject obj = new NativeObject();
        obj.exportAsJSClass(12, scope, sealed);
    }
    
    @Override
    public String getClassName() {
        return "Object";
    }
    
    @Override
    public String toString() {
        return ScriptRuntime.defaultObjectToString(this);
    }
    
    @Override
    protected void fillConstructorProperties(final IdFunctionObject ctor) {
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -1, "getPrototypeOf", 1);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -2, "keys", 1);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -3, "getOwnPropertyNames", 1);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -4, "getOwnPropertyDescriptor", 2);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -5, "defineProperty", 3);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -6, "isExtensible", 1);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -7, "preventExtensions", 1);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -8, "defineProperties", 2);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -9, "create", 2);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -10, "isSealed", 1);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -11, "isFrozen", 1);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -12, "seal", 1);
        this.addIdFunctionProperty(ctor, NativeObject.OBJECT_TAG, -13, "freeze", 1);
        super.fillConstructorProperties(ctor);
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        int arity = 0;
        String s = null;
        switch (id) {
            case 1: {
                arity = 1;
                s = "constructor";
                break;
            }
            case 2: {
                arity = 0;
                s = "toString";
                break;
            }
            case 3: {
                arity = 0;
                s = "toLocaleString";
                break;
            }
            case 4: {
                arity = 0;
                s = "valueOf";
                break;
            }
            case 5: {
                arity = 1;
                s = "hasOwnProperty";
                break;
            }
            case 6: {
                arity = 1;
                s = "propertyIsEnumerable";
                break;
            }
            case 7: {
                arity = 1;
                s = "isPrototypeOf";
                break;
            }
            case 8: {
                arity = 0;
                s = "toSource";
                break;
            }
            case 9: {
                arity = 2;
                s = "__defineGetter__";
                break;
            }
            case 10: {
                arity = 2;
                s = "__defineSetter__";
                break;
            }
            case 11: {
                arity = 1;
                s = "__lookupGetter__";
                break;
            }
            case 12: {
                arity = 1;
                s = "__lookupSetter__";
                break;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
        this.initPrototypeMethod(NativeObject.OBJECT_TAG, id, s, arity);
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag(NativeObject.OBJECT_TAG)) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int id = f.methodId();
        switch (id) {
            case 1: {
                if (thisObj != null) {
                    return f.construct(cx, scope, args);
                }
                if (args.length == 0 || args[0] == null || args[0] == Undefined.instance) {
                    return new NativeObject();
                }
                return ScriptRuntime.toObject(cx, scope, args[0]);
            }
            case 3: {
                final Object toString = ScriptableObject.getProperty(thisObj, "toString");
                if (!(toString instanceof Callable)) {
                    throw ScriptRuntime.notFunctionError(toString);
                }
                final Callable fun = (Callable)toString;
                return fun.call(cx, scope, thisObj, ScriptRuntime.emptyArgs);
            }
            case 2: {
                if (cx.hasFeature(4)) {
                    String s = ScriptRuntime.defaultObjectToSource(cx, scope, thisObj, args);
                    final int L = s.length();
                    if (L != 0 && s.charAt(0) == '(' && s.charAt(L - 1) == ')') {
                        s = s.substring(1, L - 1);
                    }
                    return s;
                }
                return ScriptRuntime.defaultObjectToString(thisObj);
            }
            case 4: {
                return thisObj;
            }
            case 5: {
                final Object arg = (args.length < 1) ? Undefined.instance : args[0];
                final String s2 = ScriptRuntime.toStringIdOrIndex(cx, arg);
                boolean result;
                if (s2 == null) {
                    final int index = ScriptRuntime.lastIndexResult(cx);
                    result = thisObj.has(index, thisObj);
                }
                else {
                    result = thisObj.has(s2, thisObj);
                }
                return ScriptRuntime.wrapBoolean(result);
            }
            case 6: {
                final Object arg = (args.length < 1) ? Undefined.instance : args[0];
                final String s2 = ScriptRuntime.toStringIdOrIndex(cx, arg);
                boolean result;
                if (s2 == null) {
                    final int index = ScriptRuntime.lastIndexResult(cx);
                    result = thisObj.has(index, thisObj);
                    if (result && thisObj instanceof ScriptableObject) {
                        final ScriptableObject so = (ScriptableObject)thisObj;
                        final int attrs = so.getAttributes(index);
                        result = ((attrs & 0x2) == 0x0);
                    }
                }
                else {
                    result = thisObj.has(s2, thisObj);
                    if (result && thisObj instanceof ScriptableObject) {
                        final ScriptableObject so2 = (ScriptableObject)thisObj;
                        final int attrs2 = so2.getAttributes(s2);
                        result = ((attrs2 & 0x2) == 0x0);
                    }
                }
                return ScriptRuntime.wrapBoolean(result);
            }
            case 7: {
                boolean result = false;
                if (args.length != 0 && args[0] instanceof Scriptable) {
                    Scriptable v = (Scriptable)args[0];
                    do {
                        v = v.getPrototype();
                        if (v == thisObj) {
                            result = true;
                            break;
                        }
                    } while (v != null);
                }
                return ScriptRuntime.wrapBoolean(result);
            }
            case 8: {
                return ScriptRuntime.defaultObjectToSource(cx, scope, thisObj, args);
            }
            case 9:
            case 10: {
                if (args.length < 2 || !(args[1] instanceof Callable)) {
                    final Object badArg = (args.length >= 2) ? args[1] : Undefined.instance;
                    throw ScriptRuntime.notFunctionError(badArg);
                }
                if (!(thisObj instanceof ScriptableObject)) {
                    throw Context.reportRuntimeError2("msg.extend.scriptable", thisObj.getClass().getName(), String.valueOf(args[0]));
                }
                final ScriptableObject so3 = (ScriptableObject)thisObj;
                final String name = ScriptRuntime.toStringIdOrIndex(cx, args[0]);
                final int index2 = (name != null) ? 0 : ScriptRuntime.lastIndexResult(cx);
                final Callable getterOrSetter = (Callable)args[1];
                final boolean isSetter = id == 10;
                so3.setGetterOrSetter(name, index2, getterOrSetter, isSetter);
                if (so3 instanceof NativeArray) {
                    ((NativeArray)so3).setDenseOnly(false);
                }
                return Undefined.instance;
            }
            case 11:
            case 12: {
                if (args.length < 1 || !(thisObj instanceof ScriptableObject)) {
                    return Undefined.instance;
                }
                ScriptableObject so3 = (ScriptableObject)thisObj;
                final String name = ScriptRuntime.toStringIdOrIndex(cx, args[0]);
                final int index2 = (name != null) ? 0 : ScriptRuntime.lastIndexResult(cx);
                final boolean isSetter2 = id == 12;
                Object gs;
                while (true) {
                    gs = so3.getGetterOrSetter(name, index2, isSetter2);
                    if (gs != null) {
                        break;
                    }
                    final Scriptable v2 = so3.getPrototype();
                    if (v2 == null) {
                        break;
                    }
                    if (!(v2 instanceof ScriptableObject)) {
                        break;
                    }
                    so3 = (ScriptableObject)v2;
                }
                if (gs != null) {
                    return gs;
                }
                return Undefined.instance;
            }
            case -1: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final Scriptable obj = this.getCompatibleObject(cx, scope, arg2);
                return obj.getPrototype();
            }
            case -2: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final Scriptable obj = this.getCompatibleObject(cx, scope, arg2);
                final Object[] ids = obj.getIds();
                for (int i = 0; i < ids.length; ++i) {
                    ids[i] = ScriptRuntime.toString(ids[i]);
                }
                return cx.newArray(scope, ids);
            }
            case -3: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final Scriptable s3 = this.getCompatibleObject(cx, scope, arg2);
                final ScriptableObject obj2 = ScriptableObject.ensureScriptableObject(s3);
                final Object[] ids2 = obj2.getAllIds();
                for (int j = 0; j < ids2.length; ++j) {
                    ids2[j] = ScriptRuntime.toString(ids2[j]);
                }
                return cx.newArray(scope, ids2);
            }
            case -4: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final Scriptable s3 = this.getCompatibleObject(cx, scope, arg2);
                final ScriptableObject obj2 = ScriptableObject.ensureScriptableObject(s3);
                final Object nameArg = (args.length < 2) ? Undefined.instance : args[1];
                final String name2 = ScriptRuntime.toString(nameArg);
                final Scriptable desc = obj2.getOwnPropertyDescriptor(cx, name2);
                return (desc == null) ? Undefined.instance : desc;
            }
            case -5: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final ScriptableObject obj3 = ScriptableObject.ensureScriptableObject(arg2);
                final Object name3 = (args.length < 2) ? Undefined.instance : args[1];
                final Object descArg = (args.length < 3) ? Undefined.instance : args[2];
                final ScriptableObject desc2 = ScriptableObject.ensureScriptableObject(descArg);
                obj3.defineOwnProperty(cx, name3, desc2);
                return obj3;
            }
            case -6: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final ScriptableObject obj3 = ScriptableObject.ensureScriptableObject(arg2);
                return obj3.isExtensible();
            }
            case -7: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final ScriptableObject obj3 = ScriptableObject.ensureScriptableObject(arg2);
                obj3.preventExtensions();
                return obj3;
            }
            case -8: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final ScriptableObject obj3 = ScriptableObject.ensureScriptableObject(arg2);
                final Object propsObj = (args.length < 2) ? Undefined.instance : args[1];
                final Scriptable props = Context.toObject(propsObj, this.getParentScope());
                obj3.defineOwnProperties(cx, ScriptableObject.ensureScriptableObject(props));
                return obj3;
            }
            case -9: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final Scriptable obj = (arg2 == null) ? null : ScriptableObject.ensureScriptable(arg2);
                final ScriptableObject newObject = new NativeObject();
                newObject.setParentScope(this.getParentScope());
                newObject.setPrototype(obj);
                if (args.length > 1 && args[1] != Undefined.instance) {
                    final Scriptable props = Context.toObject(args[1], this.getParentScope());
                    newObject.defineOwnProperties(cx, ScriptableObject.ensureScriptableObject(props));
                }
                return newObject;
            }
            case -10: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final ScriptableObject obj3 = ScriptableObject.ensureScriptableObject(arg2);
                if (obj3.isExtensible()) {
                    return Boolean.FALSE;
                }
                Object[] allIds;
                for (int length = (allIds = obj3.getAllIds()).length, k = 0; k < length; ++k) {
                    final Object name3 = allIds[k];
                    final Object configurable = obj3.getOwnPropertyDescriptor(cx, name3).get("configurable");
                    if (Boolean.TRUE.equals(configurable)) {
                        return Boolean.FALSE;
                    }
                }
                return Boolean.TRUE;
            }
            case -11: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final ScriptableObject obj3 = ScriptableObject.ensureScriptableObject(arg2);
                if (obj3.isExtensible()) {
                    return Boolean.FALSE;
                }
                Object[] allIds2;
                for (int length2 = (allIds2 = obj3.getAllIds()).length, l = 0; l < length2; ++l) {
                    final Object name3 = allIds2[l];
                    final ScriptableObject desc3 = obj3.getOwnPropertyDescriptor(cx, name3);
                    if (Boolean.TRUE.equals(desc3.get("configurable"))) {
                        return Boolean.FALSE;
                    }
                    if (this.isDataDescriptor(desc3) && Boolean.TRUE.equals(desc3.get("writable"))) {
                        return Boolean.FALSE;
                    }
                }
                return Boolean.TRUE;
            }
            case -12: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final ScriptableObject obj3 = ScriptableObject.ensureScriptableObject(arg2);
                Object[] allIds3;
                for (int length3 = (allIds3 = obj3.getAllIds()).length, n = 0; n < length3; ++n) {
                    final Object name3 = allIds3[n];
                    final ScriptableObject desc3 = obj3.getOwnPropertyDescriptor(cx, name3);
                    if (Boolean.TRUE.equals(desc3.get("configurable"))) {
                        desc3.put("configurable", desc3, Boolean.FALSE);
                        obj3.defineOwnProperty(cx, name3, desc3, false);
                    }
                }
                obj3.preventExtensions();
                return obj3;
            }
            case -13: {
                final Object arg2 = (args.length < 1) ? Undefined.instance : args[0];
                final ScriptableObject obj3 = ScriptableObject.ensureScriptableObject(arg2);
                Object[] allIds4;
                for (int length4 = (allIds4 = obj3.getAllIds()).length, n2 = 0; n2 < length4; ++n2) {
                    final Object name3 = allIds4[n2];
                    final ScriptableObject desc3 = obj3.getOwnPropertyDescriptor(cx, name3);
                    if (this.isDataDescriptor(desc3) && Boolean.TRUE.equals(desc3.get("writable"))) {
                        desc3.put("writable", desc3, Boolean.FALSE);
                    }
                    if (Boolean.TRUE.equals(desc3.get("configurable"))) {
                        desc3.put("configurable", desc3, Boolean.FALSE);
                    }
                    obj3.defineOwnProperty(cx, name3, desc3, false);
                }
                obj3.preventExtensions();
                return obj3;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
    }
    
    private Scriptable getCompatibleObject(final Context cx, final Scriptable scope, final Object arg) {
        if (cx.getLanguageVersion() >= 200) {
            final Scriptable s = ScriptRuntime.toObject(cx, scope, arg);
            return ScriptableObject.ensureScriptable(s);
        }
        return ScriptableObject.ensureScriptable(arg);
    }
    
    @Override
    public boolean containsKey(final Object key) {
        if (key instanceof String) {
            return this.has((String)key, this);
        }
        return key instanceof Number && this.has(((Number)key).intValue(), this);
    }
    
    @Override
    public boolean containsValue(final Object value) {
        for (final Object obj : this.values()) {
            if (value == obj || (value != null && value.equals(obj))) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public Object remove(final Object key) {
        final Object value = this.get(key);
        if (key instanceof String) {
            this.delete((String)key);
        }
        else if (key instanceof Number) {
            this.delete(((Number)key).intValue());
        }
        return value;
    }
    
    @Override
    public Set<Object> keySet() {
        return new KeySet();
    }
    
    @Override
    public Collection<Object> values() {
        return new ValueCollection();
    }
    
    @Override
    public Set<Entry<Object, Object>> entrySet() {
        return new EntrySet();
    }
    
    @Override
    public Object put(final Object key, final Object value) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void putAll(final Map m) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void clear() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        int id = 0;
        String X = null;
        switch (s.length()) {
            case 7: {
                X = "valueOf";
                id = 4;
                break;
            }
            case 8: {
                final int c = s.charAt(3);
                if (c == 111) {
                    X = "toSource";
                    id = 8;
                    break;
                }
                if (c == 116) {
                    X = "toString";
                    id = 2;
                    break;
                }
                break;
            }
            case 11: {
                X = "constructor";
                id = 1;
                break;
            }
            case 13: {
                X = "isPrototypeOf";
                id = 7;
                break;
            }
            case 14: {
                final int c = s.charAt(0);
                if (c == 104) {
                    X = "hasOwnProperty";
                    id = 5;
                    break;
                }
                if (c == 116) {
                    X = "toLocaleString";
                    id = 3;
                    break;
                }
                break;
            }
            case 16: {
                int c = s.charAt(2);
                if (c == 100) {
                    c = s.charAt(8);
                    if (c == 71) {
                        X = "__defineGetter__";
                        id = 9;
                        break;
                    }
                    if (c == 83) {
                        X = "__defineSetter__";
                        id = 10;
                        break;
                    }
                    break;
                }
                else {
                    if (c != 108) {
                        break;
                    }
                    c = s.charAt(8);
                    if (c == 71) {
                        X = "__lookupGetter__";
                        id = 11;
                        break;
                    }
                    if (c == 83) {
                        X = "__lookupSetter__";
                        id = 12;
                        break;
                    }
                    break;
                }
                break;
            }
            case 20: {
                X = "propertyIsEnumerable";
                id = 6;
                break;
            }
        }
        if (X != null && X != s && !X.equals(s)) {
            id = 0;
        }
        return id;
    }
    
    class EntrySet extends AbstractSet<Entry<Object, Object>>
    {
        final /* synthetic */ NativeObject this$0;
        
        @Override
        public Iterator<Entry<Object, Object>> iterator() {
            return new Iterator<Entry<Object, Object>>() {
                Object[] ids = EntrySet.this.this$0.getIds();
                Object key = null;
                int index = 0;
                
                @Override
                public boolean hasNext() {
                    return this.index < this.ids.length;
                }
                
                @Override
                public Entry<Object, Object> next() {
                    final Object key = this.ids[this.index++];
                    this.key = key;
                    final Object ekey = key;
                    final Object value = NativeObject.this.get(this.key);
                    return new Entry<Object, Object>() {
                        @Override
                        public Object getKey() {
                            return ekey;
                        }
                        
                        @Override
                        public Object getValue() {
                            return value;
                        }
                        
                        @Override
                        public Object setValue(final Object value) {
                            throw new UnsupportedOperationException();
                        }
                        
                        @Override
                        public boolean equals(final Object other) {
                            if (!(other instanceof Entry)) {
                                return false;
                            }
                            final Entry<?, ?> e = (Entry<?, ?>)other;
                            if (ekey == null) {
                                if (e.getKey() != null) {
                                    return false;
                                }
                            }
                            else if (!ekey.equals(e.getKey())) {
                                return false;
                            }
                            if (value == null) {
                                if (e.getValue() != null) {
                                    return false;
                                }
                            }
                            else if (!value.equals(e.getValue())) {
                                return false;
                            }
                            return true;
                        }
                        
                        @Override
                        public int hashCode() {
                            return ((ekey == null) ? 0 : ekey.hashCode()) ^ ((value == null) ? 0 : value.hashCode());
                        }
                        
                        @Override
                        public String toString() {
                            return ekey + "=" + value;
                        }
                    };
                }
                
                @Override
                public void remove() {
                    if (this.key == null) {
                        throw new IllegalStateException();
                    }
                    NativeObject.this.remove(this.key);
                    this.key = null;
                }
            };
        }
        
        @Override
        public int size() {
            return NativeObject.this.size();
        }
    }
    
    class KeySet extends AbstractSet<Object>
    {
        final /* synthetic */ NativeObject this$0;
        
        @Override
        public boolean contains(final Object key) {
            return NativeObject.this.containsKey(key);
        }
        
        @Override
        public Iterator<Object> iterator() {
            return new Iterator<Object>() {
                Object[] ids = KeySet.this.this$0.getIds();
                Object key;
                int index = 0;
                
                @Override
                public boolean hasNext() {
                    return this.index < this.ids.length;
                }
                
                @Override
                public Object next() {
                    try {
                        return this.key = this.ids[this.index++];
                    }
                    catch (final ArrayIndexOutOfBoundsException e) {
                        this.key = null;
                        throw new NoSuchElementException();
                    }
                }
                
                @Override
                public void remove() {
                    if (this.key == null) {
                        throw new IllegalStateException();
                    }
                    NativeObject.this.remove(this.key);
                    this.key = null;
                }
            };
        }
        
        @Override
        public int size() {
            return NativeObject.this.size();
        }
    }
    
    class ValueCollection extends AbstractCollection<Object>
    {
        final /* synthetic */ NativeObject this$0;
        
        @Override
        public Iterator<Object> iterator() {
            return new Iterator<Object>() {
                Object[] ids = ValueCollection.this.this$0.getIds();
                Object key;
                int index = 0;
                
                @Override
                public boolean hasNext() {
                    return this.index < this.ids.length;
                }
                
                @Override
                public Object next() {
                    final NativeObject access$0 = NativeObject.this;
                    final Object o = this.ids[this.index++];
                    this.key = o;
                    return access$0.get(o);
                }
                
                @Override
                public void remove() {
                    if (this.key == null) {
                        throw new IllegalStateException();
                    }
                    NativeObject.this.remove(this.key);
                    this.key = null;
                }
            };
        }
        
        @Override
        public int size() {
            return NativeObject.this.size();
        }
    }
}
