// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.util.Stack;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import java.util.LinkedList;
import java.util.Arrays;
import org.mozilla.javascript.json.JsonParser;

public final class NativeJSON extends IdScriptableObject
{
    static final long serialVersionUID = -4567599697595654984L;
    private static final Object JSON_TAG;
    private static final int MAX_STRINGIFY_GAP_LENGTH = 10;
    private static final int Id_toSource = 1;
    private static final int Id_parse = 2;
    private static final int Id_stringify = 3;
    private static final int LAST_METHOD_ID = 3;
    private static final int MAX_ID = 3;
    
    static {
        JSON_TAG = "JSON";
    }
    
    static void init(final Scriptable scope, final boolean sealed) {
        final NativeJSON obj = new NativeJSON();
        obj.activatePrototypeMap(3);
        obj.setPrototype(ScriptableObject.getObjectPrototype(scope));
        obj.setParentScope(scope);
        if (sealed) {
            obj.sealObject();
        }
        ScriptableObject.defineProperty(scope, "JSON", obj, 2);
    }
    
    private NativeJSON() {
    }
    
    @Override
    public String getClassName() {
        return "JSON";
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        if (id <= 3) {
            int arity = 0;
            String name = null;
            switch (id) {
                case 1: {
                    arity = 0;
                    name = "toSource";
                    break;
                }
                case 2: {
                    arity = 2;
                    name = "parse";
                    break;
                }
                case 3: {
                    arity = 3;
                    name = "stringify";
                    break;
                }
                default: {
                    throw new IllegalStateException(String.valueOf(id));
                }
            }
            this.initPrototypeMethod(NativeJSON.JSON_TAG, id, name, arity);
            return;
        }
        throw new IllegalStateException(String.valueOf(id));
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag(NativeJSON.JSON_TAG)) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int methodId = f.methodId();
        switch (methodId) {
            case 1: {
                return "JSON";
            }
            case 2: {
                final String jtext = ScriptRuntime.toString(args, 0);
                Object reviver = null;
                if (args.length > 1) {
                    reviver = args[1];
                }
                if (reviver instanceof Callable) {
                    return parse(cx, scope, jtext, (Callable)reviver);
                }
                return parse(cx, scope, jtext);
            }
            case 3: {
                Object value = null;
                Object replacer = null;
                Object space = null;
                switch (args.length) {
                    default: {
                        space = args[2];
                    }
                    case 2: {
                        replacer = args[1];
                    }
                    case 1: {
                        value = args[0];
                    }
                    case 0: {
                        return stringify(cx, scope, value, replacer, space);
                    }
                }
                break;
            }
            default: {
                throw new IllegalStateException(String.valueOf(methodId));
            }
        }
    }
    
    private static Object parse(final Context cx, final Scriptable scope, final String jtext) {
        try {
            return new JsonParser(cx, scope).parseValue(jtext);
        }
        catch (final JsonParser.ParseException ex) {
            throw ScriptRuntime.constructError("SyntaxError", ex.getMessage());
        }
    }
    
    public static Object parse(final Context cx, final Scriptable scope, final String jtext, final Callable reviver) {
        final Object unfiltered = parse(cx, scope, jtext);
        final Scriptable root = cx.newObject(scope);
        root.put("", root, unfiltered);
        return walk(cx, scope, reviver, root, "");
    }
    
    private static Object walk(final Context cx, final Scriptable scope, final Callable reviver, final Scriptable holder, final Object name) {
        Object property;
        if (name instanceof Number) {
            property = holder.get(((Number)name).intValue(), holder);
        }
        else {
            property = holder.get((String)name, holder);
        }
        if (property instanceof Scriptable) {
            final Scriptable val = (Scriptable)property;
            if (val instanceof NativeArray) {
                for (long len = ((NativeArray)val).getLength(), i = 0L; i < len; ++i) {
                    if (i > 2147483647L) {
                        final String id = Long.toString(i);
                        final Object newElement = walk(cx, scope, reviver, val, id);
                        if (newElement == Undefined.instance) {
                            val.delete(id);
                        }
                        else {
                            val.put(id, val, newElement);
                        }
                    }
                    else {
                        final int idx = (int)i;
                        final Object newElement = walk(cx, scope, reviver, val, idx);
                        if (newElement == Undefined.instance) {
                            val.delete(idx);
                        }
                        else {
                            val.put(idx, val, newElement);
                        }
                    }
                }
            }
            else {
                final Object[] keys = val.getIds();
                Object[] array;
                for (int length = (array = keys).length, j = 0; j < length; ++j) {
                    final Object p = array[j];
                    final Object newElement = walk(cx, scope, reviver, val, p);
                    if (newElement == Undefined.instance) {
                        if (p instanceof Number) {
                            val.delete(((Number)p).intValue());
                        }
                        else {
                            val.delete((String)p);
                        }
                    }
                    else if (p instanceof Number) {
                        val.put(((Number)p).intValue(), val, newElement);
                    }
                    else {
                        val.put((String)p, val, newElement);
                    }
                }
            }
        }
        return reviver.call(cx, scope, holder, new Object[] { name, property });
    }
    
    private static String repeat(final char c, final int count) {
        final char[] chars = new char[count];
        Arrays.fill(chars, c);
        return new String(chars);
    }
    
    public static Object stringify(final Context cx, final Scriptable scope, final Object value, final Object replacer, Object space) {
        final String indent = "";
        String gap = "";
        List<Object> propertyList = null;
        Callable replacerFunction = null;
        if (replacer instanceof Callable) {
            replacerFunction = (Callable)replacer;
        }
        else if (replacer instanceof NativeArray) {
            propertyList = new LinkedList<Object>();
            final NativeArray replacerArray = (NativeArray)replacer;
            Integer[] indexIds;
            for (int length = (indexIds = replacerArray.getIndexIds()).length, j = 0; j < length; ++j) {
                final int i = indexIds[j];
                final Object v = replacerArray.get(i, replacerArray);
                if (v instanceof String || v instanceof Number) {
                    propertyList.add(v);
                }
                else if (v instanceof NativeString || v instanceof NativeNumber) {
                    propertyList.add(ScriptRuntime.toString(v));
                }
            }
        }
        if (space instanceof NativeNumber) {
            space = ScriptRuntime.toNumber(space);
        }
        else if (space instanceof NativeString) {
            space = ScriptRuntime.toString(space);
        }
        if (space instanceof Number) {
            int gapLength = (int)ScriptRuntime.toInteger(space);
            gapLength = Math.min(10, gapLength);
            gap = ((gapLength > 0) ? repeat(' ', gapLength) : "");
            space = gapLength;
        }
        else if (space instanceof String) {
            gap = (String)space;
            if (gap.length() > 10) {
                gap = gap.substring(0, 10);
            }
        }
        final StringifyState state = new StringifyState(cx, scope, indent, gap, replacerFunction, propertyList, space);
        final ScriptableObject wrapper = new NativeObject();
        wrapper.setParentScope(scope);
        wrapper.setPrototype(ScriptableObject.getObjectPrototype(scope));
        wrapper.defineProperty("", value, 0);
        return str("", wrapper, state);
    }
    
    private static Object str(final Object key, final Scriptable holder, final StringifyState state) {
        Object value = null;
        if (key instanceof String) {
            value = ScriptableObject.getProperty(holder, (String)key);
        }
        else {
            value = ScriptableObject.getProperty(holder, ((Number)key).intValue());
        }
        if (value instanceof Scriptable) {
            final Object toJSON = ScriptableObject.getProperty((Scriptable)value, "toJSON");
            if (toJSON instanceof Callable) {
                value = ScriptableObject.callMethod(state.cx, (Scriptable)value, "toJSON", new Object[] { key });
            }
        }
        if (state.replacer != null) {
            value = state.replacer.call(state.cx, state.scope, holder, new Object[] { key, value });
        }
        if (value instanceof NativeNumber) {
            value = ScriptRuntime.toNumber(value);
        }
        else if (value instanceof NativeString) {
            value = ScriptRuntime.toString(value);
        }
        else if (value instanceof NativeBoolean) {
            value = ((NativeBoolean)value).getDefaultValue(ScriptRuntime.BooleanClass);
        }
        if (value == null) {
            return "null";
        }
        if (value.equals(Boolean.TRUE)) {
            return "true";
        }
        if (value.equals(Boolean.FALSE)) {
            return "false";
        }
        if (value instanceof CharSequence) {
            return quote(value.toString());
        }
        if (value instanceof Number) {
            final double d = ((Number)value).doubleValue();
            if (d == d && d != Double.POSITIVE_INFINITY && d != Double.NEGATIVE_INFINITY) {
                return ScriptRuntime.toString(value);
            }
            return "null";
        }
        else {
            if (!(value instanceof Scriptable) || value instanceof Callable) {
                return Undefined.instance;
            }
            if (value instanceof NativeArray) {
                return ja((NativeArray)value, state);
            }
            return jo((Scriptable)value, state);
        }
    }
    
    private static String join(final Collection<Object> objs, final String delimiter) {
        if (objs == null || objs.isEmpty()) {
            return "";
        }
        final Iterator<Object> iter = objs.iterator();
        if (!iter.hasNext()) {
            return "";
        }
        final StringBuilder builder = new StringBuilder(iter.next().toString());
        while (iter.hasNext()) {
            builder.append(delimiter).append(iter.next().toString());
        }
        return builder.toString();
    }
    
    private static String jo(final Scriptable value, final StringifyState state) {
        if (state.stack.search(value) != -1) {
            throw ScriptRuntime.typeError0("msg.cyclic.value");
        }
        state.stack.push(value);
        final String stepback = state.indent;
        state.indent = String.valueOf(state.indent) + state.gap;
        Object[] k = null;
        if (state.propertyList != null) {
            k = state.propertyList.toArray();
        }
        else {
            k = value.getIds();
        }
        final List<Object> partial = new LinkedList<Object>();
        Object[] array;
        for (int length = (array = k).length, i = 0; i < length; ++i) {
            final Object p = array[i];
            final Object strP = str(p, value, state);
            if (strP != Undefined.instance) {
                String member = String.valueOf(quote(p.toString())) + ":";
                if (state.gap.length() > 0) {
                    member = String.valueOf(member) + " ";
                }
                member = String.valueOf(member) + strP;
                partial.add(member);
            }
        }
        String finalValue;
        if (partial.isEmpty()) {
            finalValue = "{}";
        }
        else if (state.gap.length() == 0) {
            finalValue = String.valueOf('{') + join(partial, ",") + '}';
        }
        else {
            final String separator = ",\n" + state.indent;
            final String properties = join(partial, separator);
            finalValue = "{\n" + state.indent + properties + '\n' + stepback + '}';
        }
        state.stack.pop();
        state.indent = stepback;
        return finalValue;
    }
    
    private static String ja(final NativeArray value, final StringifyState state) {
        if (state.stack.search(value) != -1) {
            throw ScriptRuntime.typeError0("msg.cyclic.value");
        }
        state.stack.push(value);
        final String stepback = state.indent;
        state.indent = String.valueOf(state.indent) + state.gap;
        final List<Object> partial = new LinkedList<Object>();
        for (long len = value.getLength(), index = 0L; index < len; ++index) {
            Object strP;
            if (index > 2147483647L) {
                strP = str(Long.toString(index), value, state);
            }
            else {
                strP = str((int)index, value, state);
            }
            if (strP == Undefined.instance) {
                partial.add("null");
            }
            else {
                partial.add(strP);
            }
        }
        String finalValue;
        if (partial.isEmpty()) {
            finalValue = "[]";
        }
        else if (state.gap.length() == 0) {
            finalValue = String.valueOf('[') + join(partial, ",") + ']';
        }
        else {
            final String separator = ",\n" + state.indent;
            final String properties = join(partial, separator);
            finalValue = "[\n" + state.indent + properties + '\n' + stepback + ']';
        }
        state.stack.pop();
        state.indent = stepback;
        return finalValue;
    }
    
    private static String quote(final String string) {
        final StringBuilder product = new StringBuilder(string.length() + 2);
        product.append('\"');
        for (int length = string.length(), i = 0; i < length; ++i) {
            final char c = string.charAt(i);
            switch (c) {
                case '\"': {
                    product.append("\\\"");
                    break;
                }
                case '\\': {
                    product.append("\\\\");
                    break;
                }
                case '\b': {
                    product.append("\\b");
                    break;
                }
                case '\f': {
                    product.append("\\f");
                    break;
                }
                case '\n': {
                    product.append("\\n");
                    break;
                }
                case '\r': {
                    product.append("\\r");
                    break;
                }
                case '\t': {
                    product.append("\\t");
                    break;
                }
                default: {
                    if (c < ' ') {
                        product.append("\\u");
                        final String hex = String.format("%04x", (int)c);
                        product.append(hex);
                        break;
                    }
                    product.append(c);
                    break;
                }
            }
        }
        product.append('\"');
        return product.toString();
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        int id = 0;
        String X = null;
        switch (s.length()) {
            case 5: {
                X = "parse";
                id = 2;
                break;
            }
            case 8: {
                X = "toSource";
                id = 1;
                break;
            }
            case 9: {
                X = "stringify";
                id = 3;
                break;
            }
        }
        if (X != null && X != s && !X.equals(s)) {
            id = 0;
        }
        return id;
    }
    
    private static class StringifyState
    {
        Stack<Scriptable> stack;
        String indent;
        String gap;
        Callable replacer;
        List<Object> propertyList;
        Object space;
        Context cx;
        Scriptable scope;
        
        StringifyState(final Context cx, final Scriptable scope, final String indent, final String gap, final Callable replacer, final List<Object> propertyList, final Object space) {
            this.stack = new Stack<Scriptable>();
            this.cx = cx;
            this.scope = scope;
            this.indent = indent;
            this.gap = gap;
            this.replacer = replacer;
            this.propertyList = propertyList;
            this.space = space;
        }
    }
}
