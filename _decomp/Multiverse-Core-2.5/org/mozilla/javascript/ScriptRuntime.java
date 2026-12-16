// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.text.MessageFormat;
import java.util.MissingResourceException;
import java.util.ResourceBundle;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import org.mozilla.javascript.xml.XMLObject;
import org.mozilla.javascript.xml.XMLLib;
import org.mozilla.javascript.v8dtoa.DoubleConversion;
import org.mozilla.javascript.v8dtoa.FastDtoa;
import java.util.Locale;

public class ScriptRuntime
{
    public static final Class<?> BooleanClass;
    public static final Class<?> ByteClass;
    public static final Class<?> CharacterClass;
    public static final Class<?> ClassClass;
    public static final Class<?> DoubleClass;
    public static final Class<?> FloatClass;
    public static final Class<?> IntegerClass;
    public static final Class<?> LongClass;
    public static final Class<?> NumberClass;
    public static final Class<?> ObjectClass;
    public static final Class<?> ShortClass;
    public static final Class<?> StringClass;
    public static final Class<?> DateClass;
    public static final Class<?> ContextClass;
    public static final Class<?> ContextFactoryClass;
    public static final Class<?> FunctionClass;
    public static final Class<?> ScriptableObjectClass;
    public static final Class<Scriptable> ScriptableClass;
    public static Locale ROOT_LOCALE;
    private static final Object LIBRARY_SCOPE_KEY;
    public static final double NaN;
    public static final double negativeZero;
    public static final Double NaNobj;
    private static final String DEFAULT_NS_TAG = "__default_namespace__";
    public static final int ENUMERATE_KEYS = 0;
    public static final int ENUMERATE_VALUES = 1;
    public static final int ENUMERATE_ARRAY = 2;
    public static final int ENUMERATE_KEYS_NO_ITERATOR = 3;
    public static final int ENUMERATE_VALUES_NO_ITERATOR = 4;
    public static final int ENUMERATE_ARRAY_NO_ITERATOR = 5;
    public static final int ENUMERATE_VALUES_IN_ORDER = 6;
    public static MessageProvider messageProvider;
    public static final Object[] emptyArgs;
    public static final String[] emptyStrings;
    
    static {
        BooleanClass = Kit.classOrNull("java.lang.Boolean");
        ByteClass = Kit.classOrNull("java.lang.Byte");
        CharacterClass = Kit.classOrNull("java.lang.Character");
        ClassClass = Kit.classOrNull("java.lang.Class");
        DoubleClass = Kit.classOrNull("java.lang.Double");
        FloatClass = Kit.classOrNull("java.lang.Float");
        IntegerClass = Kit.classOrNull("java.lang.Integer");
        LongClass = Kit.classOrNull("java.lang.Long");
        NumberClass = Kit.classOrNull("java.lang.Number");
        ObjectClass = Kit.classOrNull("java.lang.Object");
        ShortClass = Kit.classOrNull("java.lang.Short");
        StringClass = Kit.classOrNull("java.lang.String");
        DateClass = Kit.classOrNull("java.util.Date");
        ContextClass = Kit.classOrNull("org.mozilla.javascript.Context");
        ContextFactoryClass = Kit.classOrNull("org.mozilla.javascript.ContextFactory");
        FunctionClass = Kit.classOrNull("org.mozilla.javascript.Function");
        ScriptableObjectClass = Kit.classOrNull("org.mozilla.javascript.ScriptableObject");
        ScriptableClass = Scriptable.class;
        ScriptRuntime.ROOT_LOCALE = new Locale("");
        LIBRARY_SCOPE_KEY = "LIBRARY_SCOPE";
        NaN = Double.longBitsToDouble(9221120237041090560L);
        negativeZero = Double.longBitsToDouble(Long.MIN_VALUE);
        NaNobj = new Double(ScriptRuntime.NaN);
        ScriptRuntime.messageProvider = new DefaultMessageProvider(null);
        emptyArgs = new Object[0];
        emptyStrings = new String[0];
    }
    
    protected ScriptRuntime() {
    }
    
    @Deprecated
    public static BaseFunction typeErrorThrower() {
        return typeErrorThrower(Context.getCurrentContext());
    }
    
    public static BaseFunction typeErrorThrower(final Context cx) {
        if (cx.typeErrorThrower == null) {
            final BaseFunction thrower = new BaseFunction() {
                static final long serialVersionUID = -5891740962154902286L;
                
                @Override
                public Object call(final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
                    throw ScriptRuntime.typeError0("msg.op.not.allowed");
                }
                
                @Override
                public int getLength() {
                    return 0;
                }
            };
            setFunctionProtoAndParent(thrower, cx.topCallScope);
            thrower.preventExtensions();
            cx.typeErrorThrower = thrower;
        }
        return cx.typeErrorThrower;
    }
    
    public static boolean isRhinoRuntimeType(final Class<?> cl) {
        if (cl.isPrimitive()) {
            return cl != Character.TYPE;
        }
        return cl == ScriptRuntime.StringClass || cl == ScriptRuntime.BooleanClass || ScriptRuntime.NumberClass.isAssignableFrom(cl) || ScriptRuntime.ScriptableClass.isAssignableFrom(cl);
    }
    
    public static ScriptableObject initSafeStandardObjects(final Context cx, ScriptableObject scope, final boolean sealed) {
        if (scope == null) {
            scope = new NativeObject();
        }
        scope.associateValue(ScriptRuntime.LIBRARY_SCOPE_KEY, scope);
        new ClassCache().associate(scope);
        BaseFunction.init(scope, sealed);
        NativeObject.init(scope, sealed);
        final Scriptable objectProto = ScriptableObject.getObjectPrototype(scope);
        final Scriptable functionProto = ScriptableObject.getClassPrototype(scope, "Function");
        functionProto.setPrototype(objectProto);
        if (scope.getPrototype() == null) {
            scope.setPrototype(objectProto);
        }
        NativeError.init(scope, sealed);
        NativeGlobal.init(cx, scope, sealed);
        NativeArray.init(scope, sealed);
        if (cx.getOptimizationLevel() > 0) {
            NativeArray.setMaximumInitialCapacity(200000);
        }
        NativeString.init(scope, sealed);
        NativeBoolean.init(scope, sealed);
        NativeNumber.init(scope, sealed);
        NativeDate.init(scope, sealed);
        NativeMath.init(scope, sealed);
        NativeJSON.init(scope, sealed);
        NativeWith.init(scope, sealed);
        NativeCall.init(scope, sealed);
        NativeScript.init(scope, sealed);
        NativeIterator.init(scope, sealed);
        NativeArrayIterator.init(scope, sealed);
        NativeStringIterator.init(scope, sealed);
        final boolean withXml = cx.hasFeature(6) && cx.getE4xImplementationFactory() != null;
        new LazilyLoadedCtor(scope, "RegExp", "org.mozilla.javascript.regexp.NativeRegExp", sealed, true);
        new LazilyLoadedCtor(scope, "Continuation", "org.mozilla.javascript.NativeContinuation", sealed, true);
        if (withXml) {
            final String xmlImpl = cx.getE4xImplementationFactory().getImplementationClassName();
            new LazilyLoadedCtor(scope, "XML", xmlImpl, sealed, true);
            new LazilyLoadedCtor(scope, "XMLList", xmlImpl, sealed, true);
            new LazilyLoadedCtor(scope, "Namespace", xmlImpl, sealed, true);
            new LazilyLoadedCtor(scope, "QName", xmlImpl, sealed, true);
        }
        if ((cx.getLanguageVersion() >= 180 && cx.hasFeature(14)) || cx.getLanguageVersion() >= 200) {
            new LazilyLoadedCtor(scope, "ArrayBuffer", "org.mozilla.javascript.typedarrays.NativeArrayBuffer", sealed, true);
            new LazilyLoadedCtor(scope, "Int8Array", "org.mozilla.javascript.typedarrays.NativeInt8Array", sealed, true);
            new LazilyLoadedCtor(scope, "Uint8Array", "org.mozilla.javascript.typedarrays.NativeUint8Array", sealed, true);
            new LazilyLoadedCtor(scope, "Uint8ClampedArray", "org.mozilla.javascript.typedarrays.NativeUint8ClampedArray", sealed, true);
            new LazilyLoadedCtor(scope, "Int16Array", "org.mozilla.javascript.typedarrays.NativeInt16Array", sealed, true);
            new LazilyLoadedCtor(scope, "Uint16Array", "org.mozilla.javascript.typedarrays.NativeUint16Array", sealed, true);
            new LazilyLoadedCtor(scope, "Int32Array", "org.mozilla.javascript.typedarrays.NativeInt32Array", sealed, true);
            new LazilyLoadedCtor(scope, "Uint32Array", "org.mozilla.javascript.typedarrays.NativeUint32Array", sealed, true);
            new LazilyLoadedCtor(scope, "Float32Array", "org.mozilla.javascript.typedarrays.NativeFloat32Array", sealed, true);
            new LazilyLoadedCtor(scope, "Float64Array", "org.mozilla.javascript.typedarrays.NativeFloat64Array", sealed, true);
            new LazilyLoadedCtor(scope, "DataView", "org.mozilla.javascript.typedarrays.NativeDataView", sealed, true);
        }
        if (cx.getLanguageVersion() >= 200) {
            new LazilyLoadedCtor(scope, "Symbol", NativeSymbol.class.getName(), sealed, true);
        }
        if (scope instanceof TopLevel) {
            ((TopLevel)scope).cacheBuiltins();
        }
        return scope;
    }
    
    public static ScriptableObject initStandardObjects(final Context cx, final ScriptableObject scope, final boolean sealed) {
        final ScriptableObject s = initSafeStandardObjects(cx, scope, sealed);
        new LazilyLoadedCtor(s, "Packages", "org.mozilla.javascript.NativeJavaTopPackage", sealed, true);
        new LazilyLoadedCtor(s, "getClass", "org.mozilla.javascript.NativeJavaTopPackage", sealed, true);
        new LazilyLoadedCtor(s, "JavaAdapter", "org.mozilla.javascript.JavaAdapter", sealed, true);
        new LazilyLoadedCtor(s, "JavaImporter", "org.mozilla.javascript.ImporterTopLevel", sealed, true);
        String[] topPackageNames;
        for (int length = (topPackageNames = getTopPackageNames()).length, i = 0; i < length; ++i) {
            final String packageName = topPackageNames[i];
            new LazilyLoadedCtor(s, packageName, "org.mozilla.javascript.NativeJavaTopPackage", sealed, true);
        }
        return s;
    }
    
    static String[] getTopPackageNames() {
        return "Dalvik".equals(System.getProperty("java.vm.name")) ? new String[] { "java", "javax", "org", "com", "edu", "net", "android" } : new String[] { "java", "javax", "org", "com", "edu", "net" };
    }
    
    public static ScriptableObject getLibraryScopeOrNull(final Scriptable scope) {
        final ScriptableObject libScope = (ScriptableObject)ScriptableObject.getTopScopeValue(scope, ScriptRuntime.LIBRARY_SCOPE_KEY);
        return libScope;
    }
    
    public static boolean isJSLineTerminator(final int c) {
        return (c & 0xDFD0) == 0x0 && (c == 10 || c == 13 || c == 8232 || c == 8233);
    }
    
    public static boolean isJSWhitespaceOrLineTerminator(final int c) {
        return isStrWhiteSpaceChar(c) || isJSLineTerminator(c);
    }
    
    static boolean isStrWhiteSpaceChar(final int c) {
        switch (c) {
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 32:
            case 160:
            case 8232:
            case 8233:
            case 65279: {
                return true;
            }
            default: {
                return Character.getType(c) == 12;
            }
        }
    }
    
    public static Boolean wrapBoolean(final boolean b) {
        return b ? Boolean.TRUE : Boolean.FALSE;
    }
    
    public static Integer wrapInt(final int i) {
        return i;
    }
    
    public static Number wrapNumber(final double x) {
        if (x != x) {
            return ScriptRuntime.NaNobj;
        }
        return new Double(x);
    }
    
    public static boolean toBoolean(Object val) {
        while (!(val instanceof Boolean)) {
            if (val == null || val == Undefined.instance) {
                return false;
            }
            if (val instanceof CharSequence) {
                return ((CharSequence)val).length() != 0;
            }
            if (val instanceof Number) {
                final double d = ((Number)val).doubleValue();
                return d == d && d != 0.0;
            }
            if (!(val instanceof Scriptable)) {
                warnAboutNonJSObject(val);
                return true;
            }
            if (val instanceof ScriptableObject && ((ScriptableObject)val).avoidObjectDetection()) {
                return false;
            }
            if (Context.getContext().isVersionECMA1()) {
                return true;
            }
            val = ((Scriptable)val).getDefaultValue(ScriptRuntime.BooleanClass);
            if (val instanceof Scriptable) {
                throw errorWithClassName("msg.primitive.expected", val);
            }
        }
        return (boolean)val;
    }
    
    public static double toNumber(Object val) {
        while (!(val instanceof Number)) {
            if (val == null) {
                return 0.0;
            }
            if (val == Undefined.instance) {
                return ScriptRuntime.NaN;
            }
            if (val instanceof String) {
                return toNumber((String)val);
            }
            if (val instanceof CharSequence) {
                return toNumber(val.toString());
            }
            if (val instanceof Boolean) {
                return val ? 1.0 : 0.0;
            }
            if (!(val instanceof Scriptable)) {
                warnAboutNonJSObject(val);
                return ScriptRuntime.NaN;
            }
            val = ((Scriptable)val).getDefaultValue(ScriptRuntime.NumberClass);
            if (val instanceof Scriptable) {
                throw errorWithClassName("msg.primitive.expected", val);
            }
        }
        return ((Number)val).doubleValue();
    }
    
    public static double toNumber(final Object[] args, final int index) {
        return (index < args.length) ? toNumber(args[index]) : ScriptRuntime.NaN;
    }
    
    static double stringToNumber(final String s, int start, final int radix) {
        char digitMax = '9';
        char lowerCaseBound = 'a';
        char upperCaseBound = 'A';
        final int len = s.length();
        if (radix < 10) {
            digitMax = (char)(48 + radix - 1);
        }
        if (radix > 10) {
            lowerCaseBound = (char)(97 + radix - 10);
            upperCaseBound = (char)(65 + radix - 10);
        }
        double sum = 0.0;
        int end;
        for (end = start; end < len; ++end) {
            final char c = s.charAt(end);
            int newDigit;
            if ('0' <= c && c <= digitMax) {
                newDigit = c - '0';
            }
            else if ('a' <= c && c < lowerCaseBound) {
                newDigit = c - 'a' + 10;
            }
            else {
                if ('A' > c || c >= upperCaseBound) {
                    break;
                }
                newDigit = c - 'A' + 10;
            }
            sum = sum * radix + newDigit;
        }
        if (start == end) {
            return ScriptRuntime.NaN;
        }
        if (sum >= 9.007199254740992E15) {
            if (radix == 10) {
                try {
                    return Double.parseDouble(s.substring(start, end));
                }
                catch (final NumberFormatException nfe) {
                    return ScriptRuntime.NaN;
                }
            }
            if (radix == 2 || radix == 4 || radix == 8 || radix == 16 || radix == 32) {
                int bitShiftInChar = 1;
                int digit = 0;
                final int SKIP_LEADING_ZEROS = 0;
                final int FIRST_EXACT_53_BITS = 1;
                final int AFTER_BIT_53 = 2;
                final int ZEROS_AFTER_54 = 3;
                final int MIXED_AFTER_54 = 4;
                int state = 0;
                int exactBitsLimit = 53;
                double factor = 0.0;
                boolean bit53 = false;
                boolean bit54 = false;
                while (true) {
                    if (bitShiftInChar == 1) {
                        if (start == end) {
                            break;
                        }
                        digit = s.charAt(start++);
                        if (48 <= digit && digit <= 57) {
                            digit -= 48;
                        }
                        else if (97 <= digit && digit <= 122) {
                            digit -= 87;
                        }
                        else {
                            digit -= 55;
                        }
                        bitShiftInChar = radix;
                    }
                    bitShiftInChar >>= 1;
                    final boolean bit55 = (digit & bitShiftInChar) != 0x0;
                    switch (state) {
                        case 0: {
                            if (bit55) {
                                --exactBitsLimit;
                                sum = 1.0;
                                state = 1;
                                continue;
                            }
                            continue;
                        }
                        case 1: {
                            sum *= 2.0;
                            if (bit55) {
                                ++sum;
                            }
                            if (--exactBitsLimit == 0) {
                                bit53 = bit55;
                                state = 2;
                                continue;
                            }
                            continue;
                        }
                        case 2: {
                            bit54 = bit55;
                            factor = 2.0;
                            state = 3;
                            continue;
                        }
                        case 3: {
                            if (bit55) {
                                state = 4;
                            }
                        }
                        case 4: {
                            factor *= 2.0;
                            continue;
                        }
                    }
                }
                switch (state) {
                    case 0: {
                        sum = 0.0;
                    }
                    case 3: {
                        if (bit54 & bit53) {
                            ++sum;
                        }
                        sum *= factor;
                        break;
                    }
                    case 4: {
                        if (bit54) {
                            ++sum;
                        }
                        sum *= factor;
                        break;
                    }
                }
            }
        }
        return sum;
    }
    
    public static double toNumber(final String s) {
        final int len = s.length();
        int start = 0;
        while (start != len) {
            final char startChar = s.charAt(start);
            if (!isStrWhiteSpaceChar(startChar)) {
                if (startChar == '0') {
                    if (start + 2 < len) {
                        final int c1 = s.charAt(start + 1);
                        if (c1 == 120 || c1 == 88) {
                            return stringToNumber(s, start + 2, 16);
                        }
                    }
                }
                else if ((startChar == '+' || startChar == '-') && start + 3 < len && s.charAt(start + 1) == '0') {
                    final int c2 = s.charAt(start + 2);
                    if (c2 == 120 || c2 == 88) {
                        final double val = stringToNumber(s, start + 3, 16);
                        return (startChar == '-') ? (-val) : val;
                    }
                }
                int end;
                char endChar;
                for (end = len - 1; isStrWhiteSpaceChar(endChar = s.charAt(end)); --end) {}
                if (endChar == 'y') {
                    if (startChar == '+' || startChar == '-') {
                        ++start;
                    }
                    if (start + 7 == end && s.regionMatches(start, "Infinity", 0, 8)) {
                        return (startChar == '-') ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY;
                    }
                    return ScriptRuntime.NaN;
                }
                else {
                    final String sub = s.substring(start, end + 1);
                    for (int i = sub.length() - 1; i >= 0; --i) {
                        final char c3 = sub.charAt(i);
                        if (('0' > c3 || c3 > '9') && c3 != '.' && c3 != 'e' && c3 != 'E' && c3 != '+' && c3 != '-') {
                            return ScriptRuntime.NaN;
                        }
                    }
                    try {
                        return Double.parseDouble(sub);
                    }
                    catch (final NumberFormatException ex) {
                        return ScriptRuntime.NaN;
                    }
                }
            }
            else {
                ++start;
            }
        }
        return 0.0;
    }
    
    public static Object[] padArguments(final Object[] args, final int count) {
        if (count < args.length) {
            return args;
        }
        final Object[] result = new Object[count];
        int i;
        for (i = 0; i < args.length; ++i) {
            result[i] = args[i];
        }
        while (i < count) {
            result[i] = Undefined.instance;
            ++i;
        }
        return result;
    }
    
    public static String escapeString(final String s) {
        return escapeString(s, '\"');
    }
    
    public static String escapeString(final String s, final char escapeQuote) {
        if (escapeQuote != '\"' && escapeQuote != '\'') {
            Kit.codeBug();
        }
        StringBuilder sb = null;
        for (int i = 0, L = s.length(); i != L; ++i) {
            final int c = s.charAt(i);
            if (32 <= c && c <= 126 && c != escapeQuote && c != 92) {
                if (sb != null) {
                    sb.append((char)c);
                }
            }
            else {
                if (sb == null) {
                    sb = new StringBuilder(L + 3);
                    sb.append(s);
                    sb.setLength();
                }
                int escape = -1;
                switch (c) {
                    case 8: {
                        escape = 98;
                        break;
                    }
                    case 12: {
                        escape = 102;
                        break;
                    }
                    case 10: {
                        escape = 110;
                        break;
                    }
                    case 13: {
                        escape = 114;
                        break;
                    }
                    case 9: {
                        escape = 116;
                        break;
                    }
                    case 11: {
                        escape = 118;
                        break;
                    }
                    case 32: {
                        escape = 32;
                        break;
                    }
                    case 92: {
                        escape = 92;
                        break;
                    }
                }
                if (escape >= 0) {
                    sb.append('\\');
                    sb.append((char)escape);
                }
                else if (c == escapeQuote) {
                    sb.append('\\');
                    sb.append(escapeQuote);
                }
                else {
                    int hexSize;
                    if (c < 256) {
                        sb.append("\\x");
                        hexSize = 2;
                    }
                    else {
                        sb.append("\\u");
                        hexSize = 4;
                    }
                    for (int shift = (hexSize - 1) * 4; shift >= 0; shift -= 4) {
                        final int digit = 0xF & c >> shift;
                        final int hc = (digit < 10) ? (48 + digit) : (87 + digit);
                        sb.append((char)hc);
                    }
                }
            }
        }
        return (sb == null) ? s : sb.toString();
    }
    
    static boolean isValidIdentifierName(final String s, final Context cx, final boolean isStrict) {
        final int L = s.length();
        if (L == 0) {
            return false;
        }
        if (!Character.isJavaIdentifierStart(s.charAt(0))) {
            return false;
        }
        for (int i = 1; i != L; ++i) {
            if (!Character.isJavaIdentifierPart(s.charAt(i))) {
                return false;
            }
        }
        return !TokenStream.isKeyword(s, cx.getLanguageVersion(), isStrict);
    }
    
    public static CharSequence toCharSequence(final Object val) {
        if (val instanceof NativeString) {
            return ((NativeString)val).toCharSequence();
        }
        return (val instanceof CharSequence) ? ((CharSequence)val) : toString(val);
    }
    
    public static String toString(Object val) {
        while (val != null) {
            if (val == Undefined.instance || val == Undefined.SCRIPTABLE_UNDEFINED) {
                return "undefined";
            }
            if (val instanceof String) {
                return (String)val;
            }
            if (val instanceof CharSequence) {
                return val.toString();
            }
            if (val instanceof Number) {
                return numberToString(((Number)val).doubleValue(), 10);
            }
            if (!(val instanceof Scriptable)) {
                return val.toString();
            }
            val = ((Scriptable)val).getDefaultValue(ScriptRuntime.StringClass);
            if (val instanceof Scriptable) {
                throw errorWithClassName("msg.primitive.expected", val);
            }
        }
        return "null";
    }
    
    static String defaultObjectToString(final Scriptable obj) {
        if (obj == null) {
            return "[object Null]";
        }
        if (Undefined.isUndefined(obj)) {
            return "[object Undefined]";
        }
        return "[object " + obj.getClassName() + ']';
    }
    
    public static String toString(final Object[] args, final int index) {
        return (index < args.length) ? toString(args[index]) : "undefined";
    }
    
    public static String toString(final double val) {
        return numberToString(val, 10);
    }
    
    public static String numberToString(final double d, final int base) {
        if (base < 2 || base > 36) {
            throw Context.reportRuntimeError1("msg.bad.radix", Integer.toString(base));
        }
        if (d != d) {
            return "NaN";
        }
        if (d == Double.POSITIVE_INFINITY) {
            return "Infinity";
        }
        if (d == Double.NEGATIVE_INFINITY) {
            return "-Infinity";
        }
        if (d == 0.0) {
            return "0";
        }
        if (base != 10) {
            return DToA.JS_dtobasestr(base, d);
        }
        final String result = FastDtoa.numberToString(d);
        if (result != null) {
            return result;
        }
        final StringBuilder buffer = new StringBuilder();
        DToA.JS_dtostr(buffer, 0, 0, d);
        return buffer.toString();
    }
    
    static String uneval(final Context cx, final Scriptable scope, final Object value) {
        if (value == null) {
            return "null";
        }
        if (value == Undefined.instance) {
            return "undefined";
        }
        if (value instanceof CharSequence) {
            final String escaped = escapeString(value.toString());
            final StringBuilder sb = new StringBuilder(escaped.length() + 2);
            sb.append('\"');
            sb.append(escaped);
            sb.append('\"');
            return sb.toString();
        }
        if (value instanceof Number) {
            final double d = ((Number)value).doubleValue();
            if (d == 0.0 && 1.0 / d < 0.0) {
                return "-0";
            }
            return toString(d);
        }
        else {
            if (value instanceof Boolean) {
                return toString(value);
            }
            if (value instanceof Scriptable) {
                final Scriptable obj = (Scriptable)value;
                if (ScriptableObject.hasProperty(obj, "toSource")) {
                    final Object v = ScriptableObject.getProperty(obj, "toSource");
                    if (v instanceof Function) {
                        final Function f = (Function)v;
                        return toString(f.call(cx, scope, obj, ScriptRuntime.emptyArgs));
                    }
                }
                return toString(value);
            }
            warnAboutNonJSObject(value);
            return value.toString();
        }
    }
    
    static String defaultObjectToSource(final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        boolean toplevel;
        boolean iterating;
        if (cx.iterating == null) {
            toplevel = true;
            iterating = false;
            cx.iterating = new ObjToIntMap(31);
        }
        else {
            toplevel = false;
            iterating = cx.iterating.has(thisObj);
        }
        final StringBuilder result = new StringBuilder(128);
        if (toplevel) {
            result.append("(");
        }
        result.append('{');
        try {
            if (!iterating) {
                cx.iterating.intern(thisObj);
                final Object[] ids = thisObj.getIds();
                for (int i = 0; i < ids.length; ++i) {
                    final Object id = ids[i];
                    Object value;
                    if (id instanceof Integer) {
                        final int intId = (int)id;
                        value = thisObj.get(intId, thisObj);
                        if (value == Scriptable.NOT_FOUND) {
                            continue;
                        }
                        if (i > 0) {
                            result.append(", ");
                        }
                        result.append(intId);
                    }
                    else {
                        final String strId = (String)id;
                        value = thisObj.get(strId, thisObj);
                        if (value == Scriptable.NOT_FOUND) {
                            continue;
                        }
                        if (i > 0) {
                            result.append(", ");
                        }
                        if (isValidIdentifierName(strId, cx, cx.isStrictMode())) {
                            result.append(strId);
                        }
                        else {
                            result.append('\'');
                            result.append(escapeString(strId, '\''));
                            result.append('\'');
                        }
                    }
                    result.append(':');
                    result.append(uneval(cx, scope, value));
                }
            }
        }
        finally {
            if (toplevel) {
                cx.iterating = null;
            }
        }
        if (toplevel) {
            cx.iterating = null;
        }
        result.append('}');
        if (toplevel) {
            result.append(')');
        }
        return result.toString();
    }
    
    public static Scriptable toObject(final Scriptable scope, final Object val) {
        if (val instanceof Scriptable) {
            return (Scriptable)val;
        }
        return toObject(Context.getContext(), scope, val);
    }
    
    @Deprecated
    public static Scriptable toObjectOrNull(final Context cx, final Object obj) {
        if (obj instanceof Scriptable) {
            return (Scriptable)obj;
        }
        if (obj != null && obj != Undefined.instance) {
            return toObject(cx, getTopCallScope(cx), obj);
        }
        return null;
    }
    
    public static Scriptable toObjectOrNull(final Context cx, final Object obj, final Scriptable scope) {
        if (obj instanceof Scriptable) {
            return (Scriptable)obj;
        }
        if (obj != null && obj != Undefined.instance) {
            return toObject(cx, scope, obj);
        }
        return null;
    }
    
    @Deprecated
    public static Scriptable toObject(final Scriptable scope, final Object val, final Class<?> staticClass) {
        if (val instanceof Scriptable) {
            return (Scriptable)val;
        }
        return toObject(Context.getContext(), scope, val);
    }
    
    public static Scriptable toObject(final Context cx, final Scriptable scope, final Object val) {
        if (val instanceof Scriptable) {
            return (Scriptable)val;
        }
        if (val instanceof CharSequence) {
            final NativeString result = new NativeString((CharSequence)val);
            setBuiltinProtoAndParent(result, scope, TopLevel.Builtins.String);
            return result;
        }
        if (val instanceof Number) {
            final NativeNumber result2 = new NativeNumber(((Number)val).doubleValue());
            setBuiltinProtoAndParent(result2, scope, TopLevel.Builtins.Number);
            return result2;
        }
        if (val instanceof Boolean) {
            final NativeBoolean result3 = new NativeBoolean((boolean)val);
            setBuiltinProtoAndParent(result3, scope, TopLevel.Builtins.Boolean);
            return result3;
        }
        if (val == null) {
            throw typeError0("msg.null.to.object");
        }
        if (val == Undefined.instance) {
            throw typeError0("msg.undef.to.object");
        }
        final Object wrapped = cx.getWrapFactory().wrap(cx, scope, val, null);
        if (wrapped instanceof Scriptable) {
            return (Scriptable)wrapped;
        }
        throw errorWithClassName("msg.invalid.type", val);
    }
    
    @Deprecated
    public static Scriptable toObject(final Context cx, final Scriptable scope, final Object val, final Class<?> staticClass) {
        return toObject(cx, scope, val);
    }
    
    @Deprecated
    public static Object call(final Context cx, final Object fun, final Object thisArg, final Object[] args, final Scriptable scope) {
        if (!(fun instanceof Function)) {
            throw notFunctionError(toString(fun));
        }
        final Function function = (Function)fun;
        final Scriptable thisObj = toObjectOrNull(cx, thisArg, scope);
        if (thisObj == null) {
            throw undefCallError(thisObj, "function");
        }
        return function.call(cx, scope, thisObj, args);
    }
    
    public static Scriptable newObject(final Context cx, Scriptable scope, final String constructorName, Object[] args) {
        scope = ScriptableObject.getTopLevelScope(scope);
        final Function ctor = getExistingCtor(cx, scope, constructorName);
        if (args == null) {
            args = ScriptRuntime.emptyArgs;
        }
        return ctor.construct(cx, scope, args);
    }
    
    public static Scriptable newBuiltinObject(final Context cx, Scriptable scope, final TopLevel.Builtins type, Object[] args) {
        scope = ScriptableObject.getTopLevelScope(scope);
        final Function ctor = TopLevel.getBuiltinCtor(cx, scope, type);
        if (args == null) {
            args = ScriptRuntime.emptyArgs;
        }
        return ctor.construct(cx, scope, args);
    }
    
    static Scriptable newNativeError(final Context cx, Scriptable scope, final TopLevel.NativeErrors type, Object[] args) {
        scope = ScriptableObject.getTopLevelScope(scope);
        final Function ctor = TopLevel.getNativeErrorCtor(cx, scope, type);
        if (args == null) {
            args = ScriptRuntime.emptyArgs;
        }
        return ctor.construct(cx, scope, args);
    }
    
    public static double toInteger(final Object val) {
        return toInteger(toNumber(val));
    }
    
    public static double toInteger(final double d) {
        if (d != d) {
            return 0.0;
        }
        if (d == 0.0 || d == Double.POSITIVE_INFINITY || d == Double.NEGATIVE_INFINITY) {
            return d;
        }
        if (d > 0.0) {
            return Math.floor(d);
        }
        return Math.ceil(d);
    }
    
    public static double toInteger(final Object[] args, final int index) {
        return (index < args.length) ? toInteger(args[index]) : 0.0;
    }
    
    public static int toInt32(final Object val) {
        if (val instanceof Integer) {
            return (int)val;
        }
        return toInt32(toNumber(val));
    }
    
    public static int toInt32(final Object[] args, final int index) {
        return (index < args.length) ? toInt32(args[index]) : 0;
    }
    
    public static int toInt32(final double d) {
        return DoubleConversion.doubleToInt32(d);
    }
    
    public static long toUint32(final double d) {
        return (long)DoubleConversion.doubleToInt32(d) & 0xFFFFFFFFL;
    }
    
    public static long toUint32(final Object val) {
        return toUint32(toNumber(val));
    }
    
    public static char toUint16(final Object val) {
        final double d = toNumber(val);
        return (char)DoubleConversion.doubleToInt32(d);
    }
    
    public static Object setDefaultNamespace(final Object namespace, final Context cx) {
        Scriptable scope = cx.currentActivationCall;
        if (scope == null) {
            scope = getTopCallScope(cx);
        }
        final XMLLib xmlLib = currentXMLLib(cx);
        final Object ns = xmlLib.toDefaultXmlNamespace(cx, namespace);
        if (!scope.has("__default_namespace__", scope)) {
            ScriptableObject.defineProperty(scope, "__default_namespace__", ns, 6);
        }
        else {
            scope.put("__default_namespace__", scope, ns);
        }
        return Undefined.instance;
    }
    
    public static Object searchDefaultNamespace(final Context cx) {
        Scriptable scope = cx.currentActivationCall;
        if (scope == null) {
            scope = getTopCallScope(cx);
        }
        Object nsObject;
        while (true) {
            final Scriptable parent = scope.getParentScope();
            if (parent == null) {
                nsObject = ScriptableObject.getProperty(scope, "__default_namespace__");
                if (nsObject == Scriptable.NOT_FOUND) {
                    return null;
                }
                break;
            }
            else {
                nsObject = scope.get("__default_namespace__", scope);
                if (nsObject != Scriptable.NOT_FOUND) {
                    break;
                }
                scope = parent;
            }
        }
        return nsObject;
    }
    
    public static Object getTopLevelProp(Scriptable scope, final String id) {
        scope = ScriptableObject.getTopLevelScope(scope);
        return ScriptableObject.getProperty(scope, id);
    }
    
    static Function getExistingCtor(final Context cx, final Scriptable scope, final String constructorName) {
        final Object ctorVal = ScriptableObject.getProperty(scope, constructorName);
        if (ctorVal instanceof Function) {
            return (Function)ctorVal;
        }
        if (ctorVal == Scriptable.NOT_FOUND) {
            throw Context.reportRuntimeError1("msg.ctor.not.found", constructorName);
        }
        throw Context.reportRuntimeError1("msg.not.ctor", constructorName);
    }
    
    public static long indexFromString(final String str) {
        final int MAX_VALUE_LENGTH = 10;
        final int len = str.length();
        if (len > 0) {
            int i = 0;
            boolean negate = false;
            int c = str.charAt(0);
            if (c == 45 && len > 1) {
                c = str.charAt(1);
                if (c == 48) {
                    return -1L;
                }
                i = 1;
                negate = true;
            }
            c -= 48;
            if (c >= 0 && c <= 9 && len <= (negate ? 11 : 10)) {
                int index = -c;
                int oldIndex = 0;
                ++i;
                if (index != 0) {
                    while (i != len && (c = str.charAt(i) - '0') >= 0 && c <= 9) {
                        oldIndex = index;
                        index = 10 * index - c;
                        ++i;
                    }
                }
                if (i == len && (oldIndex > -214748364 || (oldIndex == -214748364 && c <= (negate ? 8 : 7)))) {
                    return 0xFFFFFFFFL & (long)(negate ? index : (-index));
                }
            }
        }
        return -1L;
    }
    
    public static long testUint32String(final String str) {
        final int MAX_VALUE_LENGTH = 10;
        final int len = str.length();
        if (1 <= len && len <= 10) {
            int c = str.charAt(0);
            c -= 48;
            if (c == 0) {
                return (len == 1) ? 0L : -1L;
            }
            if (1 <= c && c <= 9) {
                long v = c;
                for (int i = 1; i != len; ++i) {
                    c = str.charAt(i) - '0';
                    if (c < 0 || c > 9) {
                        return -1L;
                    }
                    v = 10L * v + c;
                }
                if (v >>> 32 == 0L) {
                    return v;
                }
            }
        }
        return -1L;
    }
    
    static Object getIndexObject(final String s) {
        final long indexTest = indexFromString(s);
        if (indexTest >= 0L) {
            return (int)indexTest;
        }
        return s;
    }
    
    static Object getIndexObject(final double d) {
        final int i = (int)d;
        if (i == d) {
            return i;
        }
        return toString(d);
    }
    
    static String toStringIdOrIndex(final Context cx, final Object id) {
        if (id instanceof Number) {
            final double d = ((Number)id).doubleValue();
            final int index = (int)d;
            if (index == d) {
                storeIndexResult(cx, index);
                return null;
            }
            return toString(id);
        }
        else {
            String s;
            if (id instanceof String) {
                s = (String)id;
            }
            else {
                s = toString(id);
            }
            final long indexTest = indexFromString(s);
            if (indexTest >= 0L) {
                storeIndexResult(cx, (int)indexTest);
                return null;
            }
            return s;
        }
    }
    
    @Deprecated
    public static Object getObjectElem(final Object obj, final Object elem, final Context cx) {
        return getObjectElem(obj, elem, cx, getTopCallScope(cx));
    }
    
    public static Object getObjectElem(final Object obj, final Object elem, final Context cx, final Scriptable scope) {
        final Scriptable sobj = toObjectOrNull(cx, obj, scope);
        if (sobj == null) {
            throw undefReadError(obj, elem);
        }
        return getObjectElem(sobj, elem, cx);
    }
    
    public static Object getObjectElem(final Scriptable obj, final Object elem, final Context cx) {
        Object result;
        if (obj instanceof XMLObject) {
            result = ((XMLObject)obj).get(cx, elem);
        }
        else {
            final String s = toStringIdOrIndex(cx, elem);
            if (s == null) {
                final int index = lastIndexResult(cx);
                result = ScriptableObject.getProperty(obj, index);
            }
            else {
                result = ScriptableObject.getProperty(obj, s);
            }
        }
        if (result == Scriptable.NOT_FOUND) {
            result = Undefined.instance;
        }
        return result;
    }
    
    @Deprecated
    public static Object getObjectProp(final Object obj, final String property, final Context cx) {
        return getObjectProp(obj, property, cx, getTopCallScope(cx));
    }
    
    public static Object getObjectProp(final Object obj, final String property, final Context cx, final Scriptable scope) {
        final Scriptable sobj = toObjectOrNull(cx, obj, scope);
        if (sobj == null) {
            throw undefReadError(obj, property);
        }
        return getObjectProp(sobj, property, cx);
    }
    
    public static Object getObjectProp(final Scriptable obj, final String property, final Context cx) {
        Object result = ScriptableObject.getProperty(obj, property);
        if (result == Scriptable.NOT_FOUND) {
            if (cx.hasFeature(11)) {
                Context.reportWarning(getMessage1("msg.ref.undefined.prop", property));
            }
            result = Undefined.instance;
        }
        return result;
    }
    
    @Deprecated
    public static Object getObjectPropNoWarn(final Object obj, final String property, final Context cx) {
        return getObjectPropNoWarn(obj, property, cx, getTopCallScope(cx));
    }
    
    public static Object getObjectPropNoWarn(final Object obj, final String property, final Context cx, final Scriptable scope) {
        final Scriptable sobj = toObjectOrNull(cx, obj, scope);
        if (sobj == null) {
            throw undefReadError(obj, property);
        }
        final Object result = ScriptableObject.getProperty(sobj, property);
        if (result == Scriptable.NOT_FOUND) {
            return Undefined.instance;
        }
        return result;
    }
    
    @Deprecated
    public static Object getObjectIndex(final Object obj, final double dblIndex, final Context cx) {
        return getObjectIndex(obj, dblIndex, cx, getTopCallScope(cx));
    }
    
    public static Object getObjectIndex(final Object obj, final double dblIndex, final Context cx, final Scriptable scope) {
        final Scriptable sobj = toObjectOrNull(cx, obj, scope);
        if (sobj == null) {
            throw undefReadError(obj, toString(dblIndex));
        }
        final int index = (int)dblIndex;
        if (index == dblIndex) {
            return getObjectIndex(sobj, index, cx);
        }
        final String s = toString(dblIndex);
        return getObjectProp(sobj, s, cx);
    }
    
    public static Object getObjectIndex(final Scriptable obj, final int index, final Context cx) {
        Object result = ScriptableObject.getProperty(obj, index);
        if (result == Scriptable.NOT_FOUND) {
            result = Undefined.instance;
        }
        return result;
    }
    
    @Deprecated
    public static Object setObjectElem(final Object obj, final Object elem, final Object value, final Context cx) {
        return setObjectElem(obj, elem, value, cx, getTopCallScope(cx));
    }
    
    public static Object setObjectElem(final Object obj, final Object elem, final Object value, final Context cx, final Scriptable scope) {
        final Scriptable sobj = toObjectOrNull(cx, obj, scope);
        if (sobj == null) {
            throw undefWriteError(obj, elem, value);
        }
        return setObjectElem(sobj, elem, value, cx);
    }
    
    public static Object setObjectElem(final Scriptable obj, final Object elem, final Object value, final Context cx) {
        if (obj instanceof XMLObject) {
            ((XMLObject)obj).put(cx, elem, value);
        }
        else {
            final String s = toStringIdOrIndex(cx, elem);
            if (s == null) {
                final int index = lastIndexResult(cx);
                ScriptableObject.putProperty(obj, index, value);
            }
            else {
                ScriptableObject.putProperty(obj, s, value);
            }
        }
        return value;
    }
    
    @Deprecated
    public static Object setObjectProp(final Object obj, final String property, final Object value, final Context cx) {
        return setObjectProp(obj, property, value, cx, getTopCallScope(cx));
    }
    
    public static Object setObjectProp(final Object obj, final String property, final Object value, final Context cx, final Scriptable scope) {
        final Scriptable sobj = toObjectOrNull(cx, obj, scope);
        if (sobj == null) {
            throw undefWriteError(obj, property, value);
        }
        return setObjectProp(sobj, property, value, cx);
    }
    
    public static Object setObjectProp(final Scriptable obj, final String property, final Object value, final Context cx) {
        ScriptableObject.putProperty(obj, property, value);
        return value;
    }
    
    @Deprecated
    public static Object setObjectIndex(final Object obj, final double dblIndex, final Object value, final Context cx) {
        return setObjectIndex(obj, dblIndex, value, cx, getTopCallScope(cx));
    }
    
    public static Object setObjectIndex(final Object obj, final double dblIndex, final Object value, final Context cx, final Scriptable scope) {
        final Scriptable sobj = toObjectOrNull(cx, obj, scope);
        if (sobj == null) {
            throw undefWriteError(obj, String.valueOf(dblIndex), value);
        }
        final int index = (int)dblIndex;
        if (index == dblIndex) {
            return setObjectIndex(sobj, index, value, cx);
        }
        final String s = toString(dblIndex);
        return setObjectProp(sobj, s, value, cx);
    }
    
    public static Object setObjectIndex(final Scriptable obj, final int index, final Object value, final Context cx) {
        ScriptableObject.putProperty(obj, index, value);
        return value;
    }
    
    public static boolean deleteObjectElem(final Scriptable target, final Object elem, final Context cx) {
        final String s = toStringIdOrIndex(cx, elem);
        if (s == null) {
            final int index = lastIndexResult(cx);
            target.delete(index);
            return !target.has(index, target);
        }
        target.delete(s);
        return !target.has(s, target);
    }
    
    public static boolean hasObjectElem(final Scriptable target, final Object elem, final Context cx) {
        final String s = toStringIdOrIndex(cx, elem);
        boolean result;
        if (s == null) {
            final int index = lastIndexResult(cx);
            result = ScriptableObject.hasProperty(target, index);
        }
        else {
            result = ScriptableObject.hasProperty(target, s);
        }
        return result;
    }
    
    public static Object refGet(final Ref ref, final Context cx) {
        return ref.get(cx);
    }
    
    @Deprecated
    public static Object refSet(final Ref ref, final Object value, final Context cx) {
        return refSet(ref, value, cx, getTopCallScope(cx));
    }
    
    public static Object refSet(final Ref ref, final Object value, final Context cx, final Scriptable scope) {
        return ref.set(cx, scope, value);
    }
    
    public static Object refDel(final Ref ref, final Context cx) {
        return wrapBoolean(ref.delete(cx));
    }
    
    static boolean isSpecialProperty(final String s) {
        return s.equals("__proto__") || s.equals("__parent__");
    }
    
    @Deprecated
    public static Ref specialRef(final Object obj, final String specialProperty, final Context cx) {
        return specialRef(obj, specialProperty, cx, getTopCallScope(cx));
    }
    
    public static Ref specialRef(final Object obj, final String specialProperty, final Context cx, final Scriptable scope) {
        return SpecialRef.createSpecial(cx, scope, obj, specialProperty);
    }
    
    @Deprecated
    public static Object delete(final Object obj, final Object id, final Context cx) {
        return delete(obj, id, cx, false);
    }
    
    @Deprecated
    public static Object delete(final Object obj, final Object id, final Context cx, final boolean isName) {
        return delete(obj, id, cx, getTopCallScope(cx), isName);
    }
    
    public static Object delete(final Object obj, final Object id, final Context cx, final Scriptable scope, final boolean isName) {
        final Scriptable sobj = toObjectOrNull(cx, obj, scope);
        if (sobj != null) {
            final boolean result = deleteObjectElem(sobj, id, cx);
            return wrapBoolean(result);
        }
        if (isName) {
            return Boolean.TRUE;
        }
        throw undefDeleteError(obj, id);
    }
    
    public static Object name(final Context cx, final Scriptable scope, final String name) {
        final Scriptable parent = scope.getParentScope();
        if (parent != null) {
            return nameOrFunction(cx, scope, parent, name, false);
        }
        final Object result = topScopeName(cx, scope, name);
        if (result == Scriptable.NOT_FOUND) {
            throw notFoundError(scope, name);
        }
        return result;
    }
    
    private static Object nameOrFunction(final Context cx, Scriptable scope, Scriptable parentScope, final String name, final boolean asFunctionCall) {
        Scriptable thisObj = scope;
        XMLObject firstXMLObject = null;
    Label_0217:
        while (true) {
            do {
                if (scope instanceof NativeWith) {
                    final Scriptable withObj = scope.getPrototype();
                    if (withObj instanceof XMLObject) {
                        final XMLObject xmlObj = (XMLObject)withObj;
                        if (xmlObj.has(name, xmlObj)) {
                            thisObj = xmlObj;
                            final Object result = xmlObj.get(name, xmlObj);
                            break Label_0217;
                        }
                        if (firstXMLObject == null) {
                            firstXMLObject = xmlObj;
                        }
                    }
                    else {
                        final Object result = ScriptableObject.getProperty(withObj, name);
                        if (result != Scriptable.NOT_FOUND) {
                            thisObj = withObj;
                            break Label_0217;
                        }
                    }
                }
                else if (scope instanceof NativeCall) {
                    final Object result = scope.get(name, scope);
                    if (result != Scriptable.NOT_FOUND) {
                        if (asFunctionCall) {
                            thisObj = ScriptableObject.getTopLevelScope(parentScope);
                        }
                        break Label_0217;
                    }
                }
                else {
                    final Object result = ScriptableObject.getProperty(scope, name);
                    if (result != Scriptable.NOT_FOUND) {
                        thisObj = scope;
                        break Label_0217;
                    }
                }
                scope = parentScope;
                parentScope = parentScope.getParentScope();
                continue;
                Object result = null;
                if (asFunctionCall) {
                    if (!(result instanceof Callable)) {
                        throw notFunctionError(result, name);
                    }
                    storeScriptable(cx, thisObj);
                }
                return result;
            } while (parentScope != null);
            Object result = topScopeName(cx, scope, name);
            if (result == Scriptable.NOT_FOUND) {
                if (firstXMLObject == null || asFunctionCall) {
                    throw notFoundError(scope, name);
                }
                result = firstXMLObject.get(name, firstXMLObject);
            }
            thisObj = scope;
            continue Label_0217;
        }
    }
    
    private static Object topScopeName(final Context cx, Scriptable scope, final String name) {
        if (cx.useDynamicScope) {
            scope = checkDynamicScope(cx.topCallScope, scope);
        }
        return ScriptableObject.getProperty(scope, name);
    }
    
    public static Scriptable bind(final Context cx, Scriptable scope, final String id) {
        Scriptable firstXMLObject = null;
        Scriptable parent = scope.getParentScope();
        Label_0130: {
            if (parent != null) {
                while (scope instanceof NativeWith) {
                    final Scriptable withObj = scope.getPrototype();
                    if (withObj instanceof XMLObject) {
                        final XMLObject xmlObject = (XMLObject)withObj;
                        if (xmlObject.has(cx, id)) {
                            return xmlObject;
                        }
                        if (firstXMLObject == null) {
                            firstXMLObject = xmlObject;
                        }
                    }
                    else if (ScriptableObject.hasProperty(withObj, id)) {
                        return withObj;
                    }
                    scope = parent;
                    parent = parent.getParentScope();
                    if (parent == null) {
                        break Label_0130;
                    }
                }
                while (!ScriptableObject.hasProperty(scope, id)) {
                    scope = parent;
                    parent = parent.getParentScope();
                    if (parent == null) {
                        break Label_0130;
                    }
                }
                return scope;
            }
        }
        if (cx.useDynamicScope) {
            scope = checkDynamicScope(cx.topCallScope, scope);
        }
        if (ScriptableObject.hasProperty(scope, id)) {
            return scope;
        }
        return firstXMLObject;
    }
    
    public static Object setName(Scriptable bound, final Object value, final Context cx, final Scriptable scope, final String id) {
        if (bound != null) {
            ScriptableObject.putProperty(bound, id, value);
        }
        else {
            if (cx.hasFeature(11) || cx.hasFeature(8)) {
                Context.reportWarning(getMessage1("msg.assn.create.strict", id));
            }
            bound = ScriptableObject.getTopLevelScope(scope);
            if (cx.useDynamicScope) {
                bound = checkDynamicScope(cx.topCallScope, bound);
            }
            bound.put(id, bound, value);
        }
        return value;
    }
    
    public static Object strictSetName(final Scriptable bound, final Object value, final Context cx, final Scriptable scope, final String id) {
        if (bound != null) {
            ScriptableObject.putProperty(bound, id, value);
            return value;
        }
        final String msg = "Assignment to undefined \"" + id + "\" in strict mode";
        throw constructError("ReferenceError", msg);
    }
    
    public static Object setConst(final Scriptable bound, final Object value, final Context cx, final String id) {
        if (bound instanceof XMLObject) {
            bound.put(id, bound, value);
        }
        else {
            ScriptableObject.putConstProperty(bound, id, value);
        }
        return value;
    }
    
    public static Scriptable toIterator(final Context cx, final Scriptable scope, final Scriptable obj, final boolean keyOnly) {
        if (!ScriptableObject.hasProperty(obj, "__iterator__")) {
            return null;
        }
        Object v = ScriptableObject.getProperty(obj, "__iterator__");
        if (!(v instanceof Callable)) {
            throw typeError0("msg.invalid.iterator");
        }
        final Callable f = (Callable)v;
        final Object[] args = { keyOnly ? Boolean.TRUE : Boolean.FALSE };
        v = f.call(cx, scope, obj, args);
        if (!(v instanceof Scriptable)) {
            throw typeError0("msg.iterator.primitive");
        }
        return (Scriptable)v;
    }
    
    @Deprecated
    public static Object enumInit(final Object value, final Context cx, final boolean enumValues) {
        return enumInit(value, cx, enumValues ? 1 : 0);
    }
    
    @Deprecated
    public static Object enumInit(final Object value, final Context cx, final int enumType) {
        return enumInit(value, cx, getTopCallScope(cx), enumType);
    }
    
    public static Object enumInit(final Object value, final Context cx, final Scriptable scope, final int enumType) {
        final IdEnumeration x = new IdEnumeration(null);
        x.obj = toObjectOrNull(cx, value, scope);
        if (enumType == 6) {
            x.enumType = enumType;
            x.iterator = null;
            return enumInitInOrder(cx, x);
        }
        if (x.obj == null) {
            return x;
        }
        x.enumType = enumType;
        x.iterator = null;
        if (enumType != 3 && enumType != 4 && enumType != 5) {
            x.iterator = toIterator(cx, x.obj.getParentScope(), x.obj, enumType == 0);
        }
        if (x.iterator == null) {
            enumChangeObject(x);
        }
        return x;
    }
    
    private static Object enumInitInOrder(final Context cx, final IdEnumeration x) {
        if (x.obj == null || !ScriptableObject.hasProperty(x.obj, "@@iterator")) {
            throw typeError1("msg.not.iterable", toString(x.obj));
        }
        final Object iterator = ScriptableObject.getProperty(x.obj, "@@iterator");
        if (!(iterator instanceof Callable)) {
            throw typeError1("msg.not.iterable", toString(x.obj));
        }
        final Callable f = (Callable)iterator;
        final Scriptable scope = x.obj.getParentScope();
        final Object[] args = new Object[0];
        final Object v = f.call(cx, scope, x.obj, args);
        if (!(v instanceof Scriptable)) {
            throw typeError1("msg.not.iterable", toString(x.obj));
        }
        x.iterator = (Scriptable)v;
        return x;
    }
    
    public static void setEnumNumbers(final Object enumObj, final boolean enumNumbers) {
        ((IdEnumeration)enumObj).enumNumbers = enumNumbers;
    }
    
    public static Boolean enumNext(final Object enumObj) {
        final IdEnumeration x = (IdEnumeration)enumObj;
        if (x.iterator != null) {
            if (x.enumType == 6) {
                return enumNextInOrder(x);
            }
            final Object v = ScriptableObject.getProperty(x.iterator, "next");
            if (!(v instanceof Callable)) {
                return Boolean.FALSE;
            }
            final Callable f = (Callable)v;
            final Context cx = Context.getContext();
            try {
                x.currentId = f.call(cx, x.iterator.getParentScope(), x.iterator, ScriptRuntime.emptyArgs);
                return Boolean.TRUE;
            }
            catch (final JavaScriptException e) {
                if (e.getValue() instanceof NativeIterator.StopIteration) {
                    return Boolean.FALSE;
                }
                throw e;
            }
        }
        while (x.obj != null) {
            if (x.index == x.ids.length) {
                x.obj = x.obj.getPrototype();
                enumChangeObject(x);
            }
            else {
                final Object id = x.ids[x.index++];
                if (x.used != null && x.used.has(id)) {
                    continue;
                }
                if (id instanceof String) {
                    final String strId = (String)id;
                    if (!x.obj.has(strId, x.obj)) {
                        continue;
                    }
                    x.currentId = strId;
                }
                else {
                    final int intId = ((Number)id).intValue();
                    if (!x.obj.has(intId, x.obj)) {
                        continue;
                    }
                    x.currentId = (x.enumNumbers ? Integer.valueOf(intId) : String.valueOf(intId));
                }
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
    
    private static Boolean enumNextInOrder(final IdEnumeration enumObj) {
        final Object v = ScriptableObject.getProperty(enumObj.iterator, "next");
        if (!(v instanceof Callable)) {
            throw notFunctionError(enumObj.iterator, "next");
        }
        final Callable f = (Callable)v;
        final Context cx = Context.getContext();
        final Scriptable scope = enumObj.iterator.getParentScope();
        final Object r = f.call(cx, scope, enumObj.iterator, ScriptRuntime.emptyArgs);
        final Scriptable iteratorResult = toObject(cx, scope, r);
        final Object done = ScriptableObject.getProperty(iteratorResult, "done");
        if (done != ScriptableObject.NOT_FOUND && toBoolean(done)) {
            return Boolean.FALSE;
        }
        enumObj.currentId = ScriptableObject.getProperty(iteratorResult, "value");
        return Boolean.TRUE;
    }
    
    public static Object enumId(final Object enumObj, final Context cx) {
        final IdEnumeration x = (IdEnumeration)enumObj;
        if (x.iterator != null) {
            return x.currentId;
        }
        switch (x.enumType) {
            case 0:
            case 3: {
                return x.currentId;
            }
            case 1:
            case 4: {
                return enumValue(enumObj, cx);
            }
            case 2:
            case 5: {
                final Object[] elements = { x.currentId, enumValue(enumObj, cx) };
                return cx.newArray(ScriptableObject.getTopLevelScope(x.obj), elements);
            }
            default: {
                throw Kit.codeBug();
            }
        }
    }
    
    public static Object enumValue(final Object enumObj, final Context cx) {
        final IdEnumeration x = (IdEnumeration)enumObj;
        final String s = toStringIdOrIndex(cx, x.currentId);
        Object result;
        if (s == null) {
            final int index = lastIndexResult(cx);
            result = x.obj.get(index, x.obj);
        }
        else {
            result = x.obj.get(s, x.obj);
        }
        return result;
    }
    
    private static void enumChangeObject(final IdEnumeration x) {
        Object[] ids = null;
        while (x.obj != null) {
            ids = x.obj.getIds();
            if (ids.length != 0) {
                break;
            }
            x.obj = x.obj.getPrototype();
        }
        if (x.obj != null && x.ids != null) {
            final Object[] previous = x.ids;
            final int L = previous.length;
            if (x.used == null) {
                x.used = new ObjToIntMap(L);
            }
            for (int i = 0; i != L; ++i) {
                x.used.intern(previous[i]);
            }
        }
        x.ids = ids;
        x.index = 0;
    }
    
    public static Callable getNameFunctionAndThis(final String name, final Context cx, final Scriptable scope) {
        final Scriptable parent = scope.getParentScope();
        if (parent != null) {
            return (Callable)nameOrFunction(cx, scope, parent, name, true);
        }
        final Object result = topScopeName(cx, scope, name);
        if (result instanceof Callable) {
            final Scriptable thisObj = scope;
            storeScriptable(cx, thisObj);
            return (Callable)result;
        }
        if (result == Scriptable.NOT_FOUND) {
            throw notFoundError(scope, name);
        }
        throw notFunctionError(result, name);
    }
    
    @Deprecated
    public static Callable getElemFunctionAndThis(final Object obj, final Object elem, final Context cx) {
        return getElemFunctionAndThis(obj, elem, cx, getTopCallScope(cx));
    }
    
    public static Callable getElemFunctionAndThis(final Object obj, final Object elem, final Context cx, final Scriptable scope) {
        final String str = toStringIdOrIndex(cx, elem);
        if (str != null) {
            return getPropFunctionAndThis(obj, str, cx, scope);
        }
        final int index = lastIndexResult(cx);
        final Scriptable thisObj = toObjectOrNull(cx, obj, scope);
        if (thisObj == null) {
            throw undefCallError(obj, String.valueOf(index));
        }
        final Object value = ScriptableObject.getProperty(thisObj, index);
        if (!(value instanceof Callable)) {
            throw notFunctionError(value, elem);
        }
        storeScriptable(cx, thisObj);
        return (Callable)value;
    }
    
    @Deprecated
    public static Callable getPropFunctionAndThis(final Object obj, final String property, final Context cx) {
        return getPropFunctionAndThis(obj, property, cx, getTopCallScope(cx));
    }
    
    public static Callable getPropFunctionAndThis(final Object obj, final String property, final Context cx, final Scriptable scope) {
        final Scriptable thisObj = toObjectOrNull(cx, obj, scope);
        return getPropFunctionAndThisHelper(obj, property, cx, thisObj);
    }
    
    private static Callable getPropFunctionAndThisHelper(final Object obj, final String property, final Context cx, final Scriptable thisObj) {
        if (thisObj == null) {
            throw undefCallError(obj, property);
        }
        Object value = ScriptableObject.getProperty(thisObj, property);
        if (!(value instanceof Callable)) {
            final Object noSuchMethod = ScriptableObject.getProperty(thisObj, "__noSuchMethod__");
            if (noSuchMethod instanceof Callable) {
                value = new NoSuchMethodShim((Callable)noSuchMethod, property);
            }
        }
        if (!(value instanceof Callable)) {
            throw notFunctionError(thisObj, value, property);
        }
        storeScriptable(cx, thisObj);
        return (Callable)value;
    }
    
    public static Callable getValueFunctionAndThis(final Object value, final Context cx) {
        if (!(value instanceof Callable)) {
            throw notFunctionError(value);
        }
        final Callable f = (Callable)value;
        Scriptable thisObj = null;
        if (f instanceof Scriptable) {
            thisObj = ((Scriptable)f).getParentScope();
        }
        if (thisObj == null) {
            if (cx.topCallScope == null) {
                throw new IllegalStateException();
            }
            thisObj = cx.topCallScope;
        }
        if (thisObj.getParentScope() != null && !(thisObj instanceof NativeWith) && thisObj instanceof NativeCall) {
            thisObj = ScriptableObject.getTopLevelScope(thisObj);
        }
        storeScriptable(cx, thisObj);
        return f;
    }
    
    public static Ref callRef(final Callable function, final Scriptable thisObj, final Object[] args, final Context cx) {
        if (!(function instanceof RefCallable)) {
            final String msg = getMessage1("msg.no.ref.from.function", toString(function));
            throw constructError("ReferenceError", msg);
        }
        final RefCallable rfunction = (RefCallable)function;
        final Ref ref = rfunction.refCall(cx, thisObj, args);
        if (ref == null) {
            throw new IllegalStateException(String.valueOf(rfunction.getClass().getName()) + ".refCall() returned null");
        }
        return ref;
    }
    
    public static Scriptable newObject(final Object fun, final Context cx, final Scriptable scope, final Object[] args) {
        if (!(fun instanceof Function)) {
            throw notFunctionError(fun);
        }
        final Function function = (Function)fun;
        return function.construct(cx, scope, args);
    }
    
    public static Object callSpecial(final Context cx, final Callable fun, final Scriptable thisObj, final Object[] args, final Scriptable scope, final Scriptable callerThis, final int callType, final String filename, final int lineNumber) {
        if (callType == 1) {
            if (thisObj.getParentScope() == null && NativeGlobal.isEvalFunction(fun)) {
                return evalSpecial(cx, scope, callerThis, args, filename, lineNumber);
            }
        }
        else {
            if (callType != 2) {
                throw Kit.codeBug();
            }
            if (NativeWith.isWithFunction(fun)) {
                throw Context.reportRuntimeError1("msg.only.from.new", "With");
            }
        }
        return fun.call(cx, scope, thisObj, args);
    }
    
    public static Object newSpecial(final Context cx, final Object fun, final Object[] args, final Scriptable scope, final int callType) {
        if (callType == 1) {
            if (NativeGlobal.isEvalFunction(fun)) {
                throw typeError1("msg.not.ctor", "eval");
            }
        }
        else {
            if (callType != 2) {
                throw Kit.codeBug();
            }
            if (NativeWith.isWithFunction(fun)) {
                return NativeWith.newWithSpecial(cx, scope, args);
            }
        }
        return newObject(fun, cx, scope, args);
    }
    
    public static Object applyOrCall(final boolean isApply, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        final int L = args.length;
        final Callable function = getCallable(thisObj);
        Scriptable callThis = null;
        if (L != 0) {
            if (cx.hasFeature(15)) {
                callThis = toObjectOrNull(cx, args[0], scope);
            }
            else {
                callThis = ((args[0] == Undefined.instance) ? Undefined.SCRIPTABLE_UNDEFINED : toObjectOrNull(cx, args[0], scope));
            }
        }
        if (callThis == null && cx.hasFeature(15)) {
            callThis = getTopCallScope(cx);
        }
        Object[] callArgs;
        if (isApply) {
            callArgs = ((L <= 1) ? ScriptRuntime.emptyArgs : getApplyArguments(cx, args[1]));
        }
        else if (L <= 1) {
            callArgs = ScriptRuntime.emptyArgs;
        }
        else {
            callArgs = new Object[L - 1];
            System.arraycopy(args, 1, callArgs, 0, L - 1);
        }
        return function.call(cx, scope, callThis, callArgs);
    }
    
    static Object[] getApplyArguments(final Context cx, final Object arg1) {
        if (arg1 == null || arg1 == Undefined.instance) {
            return ScriptRuntime.emptyArgs;
        }
        if (arg1 instanceof NativeArray || arg1 instanceof Arguments) {
            return cx.getElements((Scriptable)arg1);
        }
        throw typeError0("msg.arg.isnt.array");
    }
    
    static Callable getCallable(final Scriptable thisObj) {
        Callable function;
        if (thisObj instanceof Callable) {
            function = (Callable)thisObj;
        }
        else {
            final Object value = thisObj.getDefaultValue(ScriptRuntime.FunctionClass);
            if (!(value instanceof Callable)) {
                throw notFunctionError(value, thisObj);
            }
            function = (Callable)value;
        }
        return function;
    }
    
    public static Object evalSpecial(final Context cx, final Scriptable scope, final Object thisArg, final Object[] args, String filename, int lineNumber) {
        if (args.length < 1) {
            return Undefined.instance;
        }
        final Object x = args[0];
        if (!(x instanceof CharSequence)) {
            if (cx.hasFeature(11) || cx.hasFeature(9)) {
                throw Context.reportRuntimeError0("msg.eval.nonstring.strict");
            }
            final String message = getMessage0("msg.eval.nonstring");
            Context.reportWarning(message);
            return x;
        }
        else {
            if (filename == null) {
                final int[] linep = { 0 };
                filename = Context.getSourcePositionFromStack(linep);
                if (filename != null) {
                    lineNumber = linep[0];
                }
                else {
                    filename = "";
                }
            }
            final String sourceName = makeUrlForGeneratedScript(true, filename, lineNumber);
            final ErrorReporter reporter = DefaultErrorReporter.forEval(cx.getErrorReporter());
            final Evaluator evaluator = Context.createInterpreter();
            if (evaluator == null) {
                throw new JavaScriptException("Interpreter not present", filename, lineNumber);
            }
            final Script script = cx.compileString(x.toString(), evaluator, reporter, sourceName, 1, null);
            evaluator.setEvalScriptFlag(script);
            final Callable c = (Callable)script;
            return c.call(cx, scope, (Scriptable)thisArg, ScriptRuntime.emptyArgs);
        }
    }
    
    public static String typeof(final Object value) {
        if (value == null) {
            return "object";
        }
        if (value == Undefined.instance) {
            return "undefined";
        }
        if (value instanceof ScriptableObject) {
            return ((ScriptableObject)value).getTypeOf();
        }
        if (value instanceof Scriptable) {
            return (value instanceof Callable) ? "function" : "object";
        }
        if (value instanceof CharSequence) {
            return "string";
        }
        if (value instanceof Number) {
            return "number";
        }
        if (value instanceof Boolean) {
            return "boolean";
        }
        throw errorWithClassName("msg.invalid.type", value);
    }
    
    public static String typeofName(final Scriptable scope, final String id) {
        final Context cx = Context.getContext();
        final Scriptable val = bind(cx, scope, id);
        if (val == null) {
            return "undefined";
        }
        return typeof(getObjectProp(val, id, cx));
    }
    
    public static Object add(Object val1, Object val2, final Context cx) {
        if (val1 instanceof Number && val2 instanceof Number) {
            return wrapNumber(((Number)val1).doubleValue() + ((Number)val2).doubleValue());
        }
        if (val1 instanceof XMLObject) {
            final Object test = ((XMLObject)val1).addValues(cx, true, val2);
            if (test != Scriptable.NOT_FOUND) {
                return test;
            }
        }
        if (val2 instanceof XMLObject) {
            final Object test = ((XMLObject)val2).addValues(cx, false, val1);
            if (test != Scriptable.NOT_FOUND) {
                return test;
            }
        }
        if (val1 instanceof Scriptable) {
            val1 = ((Scriptable)val1).getDefaultValue(null);
        }
        if (val2 instanceof Scriptable) {
            val2 = ((Scriptable)val2).getDefaultValue(null);
        }
        if (val1 instanceof CharSequence || val2 instanceof CharSequence) {
            return new ConsString(toCharSequence(val1), toCharSequence(val2));
        }
        if (val1 instanceof Number && val2 instanceof Number) {
            return wrapNumber(((Number)val1).doubleValue() + ((Number)val2).doubleValue());
        }
        return wrapNumber(toNumber(val1) + toNumber(val2));
    }
    
    public static CharSequence add(final CharSequence val1, final Object val2) {
        return new ConsString(val1, toCharSequence(val2));
    }
    
    public static CharSequence add(final Object val1, final CharSequence val2) {
        return new ConsString(toCharSequence(val1), val2);
    }
    
    @Deprecated
    public static Object nameIncrDecr(final Scriptable scopeChain, final String id, final int incrDecrMask) {
        return nameIncrDecr(scopeChain, id, Context.getContext(), incrDecrMask);
    }
    
    public static Object nameIncrDecr(Scriptable scopeChain, final String id, final Context cx, final int incrDecrMask) {
        do {
            Label_0000: {
                if (cx.useDynamicScope && scopeChain.getParentScope() == null) {
                    scopeChain = checkDynamicScope(cx.topCallScope, scopeChain);
                }
            }
            Scriptable target = scopeChain;
            while (true) {
                while (!(target instanceof NativeWith) || !(target.getPrototype() instanceof XMLObject)) {
                    final Object value = target.get(id, scopeChain);
                    if (value != Scriptable.NOT_FOUND) {
                        return doScriptableIncrDecr(target, id, scopeChain, value, incrDecrMask);
                    }
                    target = target.getPrototype();
                    if (target == null) {
                        scopeChain = scopeChain.getParentScope();
                        continue Label_0000;
                    }
                }
                continue;
            }
        } while (scopeChain != null);
        throw notFoundError(scopeChain, id);
    }
    
    @Deprecated
    public static Object propIncrDecr(final Object obj, final String id, final Context cx, final int incrDecrMask) {
        return propIncrDecr(obj, id, cx, getTopCallScope(cx), incrDecrMask);
    }
    
    public static Object propIncrDecr(final Object obj, final String id, final Context cx, final Scriptable scope, final int incrDecrMask) {
        final Scriptable start = toObjectOrNull(cx, obj, scope);
        if (start == null) {
            throw undefReadError(obj, id);
        }
        Scriptable target = start;
        do {
            final Object value = target.get(id, start);
            if (value != Scriptable.NOT_FOUND) {
                return doScriptableIncrDecr(target, id, start, value, incrDecrMask);
            }
            target = target.getPrototype();
        } while (target != null);
        start.put(id, start, ScriptRuntime.NaNobj);
        return ScriptRuntime.NaNobj;
    }
    
    private static Object doScriptableIncrDecr(final Scriptable target, final String id, final Scriptable protoChainStart, Object value, final int incrDecrMask) {
        final boolean post = (incrDecrMask & 0x2) != 0x0;
        double number;
        if (value instanceof Number) {
            number = ((Number)value).doubleValue();
        }
        else {
            number = toNumber(value);
            if (post) {
                value = wrapNumber(number);
            }
        }
        if ((incrDecrMask & 0x1) == 0x0) {
            ++number;
        }
        else {
            --number;
        }
        final Number result = wrapNumber(number);
        target.put(id, protoChainStart, result);
        if (post) {
            return value;
        }
        return result;
    }
    
    @Deprecated
    public static Object elemIncrDecr(final Object obj, final Object index, final Context cx, final int incrDecrMask) {
        return elemIncrDecr(obj, index, cx, getTopCallScope(cx), incrDecrMask);
    }
    
    public static Object elemIncrDecr(final Object obj, final Object index, final Context cx, final Scriptable scope, final int incrDecrMask) {
        Object value = getObjectElem(obj, index, cx, scope);
        final boolean post = (incrDecrMask & 0x2) != 0x0;
        double number;
        if (value instanceof Number) {
            number = ((Number)value).doubleValue();
        }
        else {
            number = toNumber(value);
            if (post) {
                value = wrapNumber(number);
            }
        }
        if ((incrDecrMask & 0x1) == 0x0) {
            ++number;
        }
        else {
            --number;
        }
        final Number result = wrapNumber(number);
        setObjectElem(obj, index, result, cx, scope);
        if (post) {
            return value;
        }
        return result;
    }
    
    @Deprecated
    public static Object refIncrDecr(final Ref ref, final Context cx, final int incrDecrMask) {
        return refIncrDecr(ref, cx, getTopCallScope(cx), incrDecrMask);
    }
    
    public static Object refIncrDecr(final Ref ref, final Context cx, final Scriptable scope, final int incrDecrMask) {
        Object value = ref.get(cx);
        final boolean post = (incrDecrMask & 0x2) != 0x0;
        double number;
        if (value instanceof Number) {
            number = ((Number)value).doubleValue();
        }
        else {
            number = toNumber(value);
            if (post) {
                value = wrapNumber(number);
            }
        }
        if ((incrDecrMask & 0x1) == 0x0) {
            ++number;
        }
        else {
            --number;
        }
        final Number result = wrapNumber(number);
        ref.set(cx, scope, result);
        if (post) {
            return value;
        }
        return result;
    }
    
    public static Object toPrimitive(final Object val) {
        return toPrimitive(val, null);
    }
    
    public static Object toPrimitive(final Object val, final Class<?> typeHint) {
        if (!(val instanceof Scriptable)) {
            return val;
        }
        final Scriptable s = (Scriptable)val;
        final Object result = s.getDefaultValue(typeHint);
        if (result instanceof Scriptable) {
            throw typeError0("msg.bad.default.value");
        }
        return result;
    }
    
    public static boolean eq(final Object x, final Object y) {
        if (x == null || x == Undefined.instance) {
            if (y == null || y == Undefined.instance) {
                return true;
            }
            if (y instanceof ScriptableObject) {
                final Object test = ((ScriptableObject)y).equivalentValues(x);
                if (test != Scriptable.NOT_FOUND) {
                    return (boolean)test;
                }
            }
            return false;
        }
        else {
            if (x instanceof Number) {
                return eqNumber(((Number)x).doubleValue(), y);
            }
            if (x == y) {
                return true;
            }
            if (x instanceof CharSequence) {
                return eqString((CharSequence)x, y);
            }
            if (x instanceof Boolean) {
                final boolean b = (boolean)x;
                if (y instanceof Boolean) {
                    return b == (boolean)y;
                }
                if (y instanceof ScriptableObject) {
                    final Object test2 = ((ScriptableObject)y).equivalentValues(x);
                    if (test2 != Scriptable.NOT_FOUND) {
                        return (boolean)test2;
                    }
                }
                return eqNumber(b ? 1.0 : 0.0, y);
            }
            else {
                if (!(x instanceof Scriptable)) {
                    warnAboutNonJSObject(x);
                    return x == y;
                }
                if (y instanceof Scriptable) {
                    if (x instanceof ScriptableObject) {
                        final Object test = ((ScriptableObject)x).equivalentValues(y);
                        if (test != Scriptable.NOT_FOUND) {
                            return (boolean)test;
                        }
                    }
                    if (y instanceof ScriptableObject) {
                        final Object test = ((ScriptableObject)y).equivalentValues(x);
                        if (test != Scriptable.NOT_FOUND) {
                            return (boolean)test;
                        }
                    }
                    if (x instanceof Wrapper && y instanceof Wrapper) {
                        final Object unwrappedX = ((Wrapper)x).unwrap();
                        final Object unwrappedY = ((Wrapper)y).unwrap();
                        return unwrappedX == unwrappedY || (isPrimitive(unwrappedX) && isPrimitive(unwrappedY) && eq(unwrappedX, unwrappedY));
                    }
                    return false;
                }
                else {
                    if (y instanceof Boolean) {
                        if (x instanceof ScriptableObject) {
                            final Object test = ((ScriptableObject)x).equivalentValues(y);
                            if (test != Scriptable.NOT_FOUND) {
                                return (boolean)test;
                            }
                        }
                        final double d = y ? 1.0 : 0.0;
                        return eqNumber(d, x);
                    }
                    if (y instanceof Number) {
                        return eqNumber(((Number)y).doubleValue(), x);
                    }
                    return y instanceof CharSequence && eqString((CharSequence)y, x);
                }
            }
        }
    }
    
    public static boolean isPrimitive(final Object obj) {
        return obj == null || obj == Undefined.instance || obj instanceof Number || obj instanceof String || obj instanceof Boolean;
    }
    
    static boolean eqNumber(final double x, Object y) {
        while (y != null && y != Undefined.instance) {
            if (y instanceof Number) {
                return x == ((Number)y).doubleValue();
            }
            if (y instanceof CharSequence) {
                return x == toNumber(y);
            }
            if (y instanceof Boolean) {
                return x == (y ? 1.0 : 0.0);
            }
            if (!(y instanceof Scriptable)) {
                warnAboutNonJSObject(y);
                return false;
            }
            if (y instanceof ScriptableObject) {
                final Object xval = wrapNumber(x);
                final Object test = ((ScriptableObject)y).equivalentValues(xval);
                if (test != Scriptable.NOT_FOUND) {
                    return (boolean)test;
                }
            }
            y = toPrimitive(y);
        }
        return false;
    }
    
    private static boolean eqString(final CharSequence x, Object y) {
        while (y != null && y != Undefined.instance) {
            if (y instanceof CharSequence) {
                final CharSequence c = (CharSequence)y;
                return x.length() == c.length() && x.toString().equals(c.toString());
            }
            if (y instanceof Number) {
                return toNumber(x.toString()) == ((Number)y).doubleValue();
            }
            if (y instanceof Boolean) {
                return toNumber(x.toString()) == (y ? 1.0 : 0.0);
            }
            if (!(y instanceof Scriptable)) {
                warnAboutNonJSObject(y);
                return false;
            }
            if (y instanceof ScriptableObject) {
                final Object test = ((ScriptableObject)y).equivalentValues(x.toString());
                if (test != Scriptable.NOT_FOUND) {
                    return (boolean)test;
                }
            }
            y = toPrimitive(y);
        }
        return false;
    }
    
    public static boolean shallowEq(final Object x, final Object y) {
        if (x == y) {
            if (!(x instanceof Number)) {
                return true;
            }
            final double d = ((Number)x).doubleValue();
            return d == d;
        }
        else {
            if (x == null || x == Undefined.instance || x == Undefined.SCRIPTABLE_UNDEFINED) {
                return (x == Undefined.instance && y == Undefined.SCRIPTABLE_UNDEFINED) || (x == Undefined.SCRIPTABLE_UNDEFINED && y == Undefined.instance);
            }
            if (x instanceof Number) {
                if (y instanceof Number) {
                    return ((Number)x).doubleValue() == ((Number)y).doubleValue();
                }
            }
            else if (x instanceof CharSequence) {
                if (y instanceof CharSequence) {
                    return x.toString().equals(y.toString());
                }
            }
            else if (x instanceof Boolean) {
                if (y instanceof Boolean) {
                    return x.equals(y);
                }
            }
            else {
                if (!(x instanceof Scriptable)) {
                    warnAboutNonJSObject(x);
                    return x == y;
                }
                if (x instanceof Wrapper && y instanceof Wrapper) {
                    return ((Wrapper)x).unwrap() == ((Wrapper)y).unwrap();
                }
            }
            return false;
        }
    }
    
    public static boolean instanceOf(final Object a, final Object b, final Context cx) {
        if (!(b instanceof Scriptable)) {
            throw typeError0("msg.instanceof.not.object");
        }
        return a instanceof Scriptable && ((Scriptable)b).hasInstance((Scriptable)a);
    }
    
    public static boolean jsDelegatesTo(final Scriptable lhs, final Scriptable rhs) {
        for (Scriptable proto = lhs.getPrototype(); proto != null; proto = proto.getPrototype()) {
            if (proto.equals(rhs)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean in(final Object a, final Object b, final Context cx) {
        if (!(b instanceof Scriptable)) {
            throw typeError0("msg.in.not.object");
        }
        return hasObjectElem((Scriptable)b, a, cx);
    }
    
    public static boolean cmp_LT(Object val1, Object val2) {
        double d1;
        double d2;
        if (val1 instanceof Number && val2 instanceof Number) {
            d1 = ((Number)val1).doubleValue();
            d2 = ((Number)val2).doubleValue();
        }
        else {
            if (val1 instanceof Scriptable) {
                val1 = ((Scriptable)val1).getDefaultValue(ScriptRuntime.NumberClass);
            }
            if (val2 instanceof Scriptable) {
                val2 = ((Scriptable)val2).getDefaultValue(ScriptRuntime.NumberClass);
            }
            if (val1 instanceof CharSequence && val2 instanceof CharSequence) {
                return val1.toString().compareTo(val2.toString()) < 0;
            }
            d1 = toNumber(val1);
            d2 = toNumber(val2);
        }
        return d1 < d2;
    }
    
    public static boolean cmp_LE(Object val1, Object val2) {
        double d1;
        double d2;
        if (val1 instanceof Number && val2 instanceof Number) {
            d1 = ((Number)val1).doubleValue();
            d2 = ((Number)val2).doubleValue();
        }
        else {
            if (val1 instanceof Scriptable) {
                val1 = ((Scriptable)val1).getDefaultValue(ScriptRuntime.NumberClass);
            }
            if (val2 instanceof Scriptable) {
                val2 = ((Scriptable)val2).getDefaultValue(ScriptRuntime.NumberClass);
            }
            if (val1 instanceof CharSequence && val2 instanceof CharSequence) {
                return val1.toString().compareTo(val2.toString()) <= 0;
            }
            d1 = toNumber(val1);
            d2 = toNumber(val2);
        }
        return d1 <= d2;
    }
    
    public static ScriptableObject getGlobal(final Context cx) {
        final String GLOBAL_CLASS = "org.mozilla.javascript.tools.shell.Global";
        final Class<?> globalClass = Kit.classOrNull("org.mozilla.javascript.tools.shell.Global");
        if (globalClass != null) {
            try {
                final Class[] parm = { ScriptRuntime.ContextClass };
                final Constructor<?> globalClassCtor = globalClass.getConstructor((Class<?>[])parm);
                final Object[] arg = { cx };
                return (ScriptableObject)globalClassCtor.newInstance(arg);
            }
            catch (final RuntimeException e) {
                throw e;
            }
            catch (final Exception ex) {}
        }
        return new ImporterTopLevel(cx);
    }
    
    public static boolean hasTopCall(final Context cx) {
        return cx.topCallScope != null;
    }
    
    public static Scriptable getTopCallScope(final Context cx) {
        final Scriptable scope = cx.topCallScope;
        if (scope == null) {
            throw new IllegalStateException();
        }
        return scope;
    }
    
    @Deprecated
    public static Object doTopCall(final Callable callable, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        return doTopCall(callable, cx, scope, thisObj, args, cx.isTopLevelStrict);
    }
    
    public static Object doTopCall(final Callable callable, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args, final boolean isTopLevelStrict) {
        if (scope == null) {
            throw new IllegalArgumentException();
        }
        if (cx.topCallScope != null) {
            throw new IllegalStateException();
        }
        cx.topCallScope = ScriptableObject.getTopLevelScope(scope);
        cx.useDynamicScope = cx.hasFeature(7);
        final boolean previousTopLevelStrict = cx.isTopLevelStrict;
        cx.isTopLevelStrict = isTopLevelStrict;
        final ContextFactory f = cx.getFactory();
        Object result;
        try {
            result = f.doTopCall(callable, cx, scope, thisObj, args);
        }
        finally {
            cx.topCallScope = null;
            cx.cachedXMLLib = null;
            cx.isTopLevelStrict = previousTopLevelStrict;
            if (cx.currentActivationCall != null) {
                throw new IllegalStateException();
            }
        }
        cx.topCallScope = null;
        cx.cachedXMLLib = null;
        cx.isTopLevelStrict = previousTopLevelStrict;
        if (cx.currentActivationCall != null) {
            throw new IllegalStateException();
        }
        return result;
    }
    
    static Scriptable checkDynamicScope(final Scriptable possibleDynamicScope, final Scriptable staticTopScope) {
        if (possibleDynamicScope == staticTopScope) {
            return possibleDynamicScope;
        }
        Scriptable proto = possibleDynamicScope;
        do {
            proto = proto.getPrototype();
            if (proto == staticTopScope) {
                return possibleDynamicScope;
            }
        } while (proto != null);
        return staticTopScope;
    }
    
    public static void addInstructionCount(final Context cx, final int instructionsToAdd) {
        cx.instructionCount += instructionsToAdd;
        if (cx.instructionCount > cx.instructionThreshold) {
            cx.observeInstructionCount(cx.instructionCount);
            cx.instructionCount = 0;
        }
    }
    
    public static void initScript(final NativeFunction funObj, final Scriptable thisObj, final Context cx, final Scriptable scope, final boolean evalScript) {
        if (cx.topCallScope == null) {
            throw new IllegalStateException();
        }
        final int varCount = funObj.getParamAndVarCount();
        if (varCount != 0) {
            Scriptable varScope;
            for (varScope = scope; varScope instanceof NativeWith; varScope = varScope.getParentScope()) {}
            int i = varCount;
            while (i-- != 0) {
                final String name = funObj.getParamOrVarName(i);
                final boolean isConst = funObj.getParamOrVarConst(i);
                if (!ScriptableObject.hasProperty(scope, name)) {
                    if (isConst) {
                        ScriptableObject.defineConstProperty(varScope, name);
                    }
                    else if (!evalScript) {
                        ScriptableObject.defineProperty(varScope, name, Undefined.instance, 4);
                    }
                    else {
                        varScope.put(name, varScope, Undefined.instance);
                    }
                }
                else {
                    ScriptableObject.redefineProperty(scope, name, isConst);
                }
            }
        }
    }
    
    @Deprecated
    public static Scriptable createFunctionActivation(final NativeFunction funObj, final Scriptable scope, final Object[] args) {
        return createFunctionActivation(funObj, scope, args, false);
    }
    
    public static Scriptable createFunctionActivation(final NativeFunction funObj, final Scriptable scope, final Object[] args, final boolean isStrict) {
        return new NativeCall(funObj, scope, args, false, isStrict);
    }
    
    public static Scriptable createArrowFunctionActivation(final NativeFunction funObj, final Scriptable scope, final Object[] args, final boolean isStrict) {
        return new NativeCall(funObj, scope, args, true, isStrict);
    }
    
    public static void enterActivationFunction(final Context cx, final Scriptable scope) {
        if (cx.topCallScope == null) {
            throw new IllegalStateException();
        }
        final NativeCall call = (NativeCall)scope;
        call.parentActivationCall = cx.currentActivationCall;
        (cx.currentActivationCall = call).defineAttributesForArguments();
    }
    
    public static void exitActivationFunction(final Context cx) {
        final NativeCall call = cx.currentActivationCall;
        cx.currentActivationCall = call.parentActivationCall;
        call.parentActivationCall = null;
    }
    
    static NativeCall findFunctionActivation(final Context cx, final Function f) {
        for (NativeCall call = cx.currentActivationCall; call != null; call = call.parentActivationCall) {
            if (call.function == f) {
                return call;
            }
        }
        return null;
    }
    
    public static Scriptable newCatchScope(final Throwable t, final Scriptable lastCatchScope, final String exceptionName, final Context cx, final Scriptable scope) {
        boolean cacheObj;
        Object obj;
        if (t instanceof JavaScriptException) {
            cacheObj = false;
            obj = ((JavaScriptException)t).getValue();
        }
        else {
            cacheObj = true;
            if (lastCatchScope != null) {
                final NativeObject last = (NativeObject)lastCatchScope;
                obj = last.getAssociatedValue(t);
                if (obj == null) {
                    Kit.codeBug();
                }
            }
            else {
                Throwable javaException = null;
                RhinoException re;
                TopLevel.NativeErrors type;
                String errorMsg;
                if (t instanceof EcmaError) {
                    final EcmaError ee = (EcmaError)(re = (EcmaError)t);
                    type = TopLevel.NativeErrors.valueOf(ee.getName());
                    errorMsg = ee.getErrorMessage();
                }
                else if (t instanceof WrappedException) {
                    final WrappedException we = (WrappedException)(re = (WrappedException)t);
                    javaException = we.getWrappedException();
                    type = TopLevel.NativeErrors.JavaException;
                    errorMsg = String.valueOf(javaException.getClass().getName()) + ": " + javaException.getMessage();
                }
                else if (t instanceof EvaluatorException) {
                    final EvaluatorException ee2 = (EvaluatorException)(re = (EvaluatorException)t);
                    type = TopLevel.NativeErrors.InternalError;
                    errorMsg = ee2.getMessage();
                }
                else {
                    if (!cx.hasFeature(13)) {
                        throw Kit.codeBug();
                    }
                    re = new WrappedException(t);
                    type = TopLevel.NativeErrors.JavaException;
                    errorMsg = t.toString();
                }
                String sourceUri = re.sourceName();
                if (sourceUri == null) {
                    sourceUri = "";
                }
                final int line = re.lineNumber();
                Object[] args;
                if (line > 0) {
                    args = new Object[] { errorMsg, sourceUri, line };
                }
                else {
                    args = new Object[] { errorMsg, sourceUri };
                }
                final Scriptable errorObject = newNativeError(cx, scope, type, args);
                if (errorObject instanceof NativeError) {
                    ((NativeError)errorObject).setStackProvider(re);
                }
                if (javaException != null && isVisible(cx, javaException)) {
                    final Object wrap = cx.getWrapFactory().wrap(cx, scope, javaException, null);
                    ScriptableObject.defineProperty(errorObject, "javaException", wrap, 7);
                }
                if (isVisible(cx, re)) {
                    final Object wrap = cx.getWrapFactory().wrap(cx, scope, re, null);
                    ScriptableObject.defineProperty(errorObject, "rhinoException", wrap, 7);
                }
                obj = errorObject;
            }
        }
        final NativeObject catchScopeObject = new NativeObject();
        catchScopeObject.defineProperty(exceptionName, obj, 4);
        if (isVisible(cx, t)) {
            catchScopeObject.defineProperty("__exception__", Context.javaToJS(t, scope), 6);
        }
        if (cacheObj) {
            catchScopeObject.associateValue(t, obj);
        }
        return catchScopeObject;
    }
    
    public static Scriptable wrapException(final Throwable t, final Scriptable scope, final Context cx) {
        Throwable javaException = null;
        RhinoException re;
        String errorName;
        String errorMsg;
        if (t instanceof EcmaError) {
            final EcmaError ee = (EcmaError)(re = (EcmaError)t);
            errorName = ee.getName();
            errorMsg = ee.getErrorMessage();
        }
        else if (t instanceof WrappedException) {
            final WrappedException we = (WrappedException)(re = (WrappedException)t);
            javaException = we.getWrappedException();
            errorName = "JavaException";
            errorMsg = String.valueOf(javaException.getClass().getName()) + ": " + javaException.getMessage();
        }
        else if (t instanceof EvaluatorException) {
            final EvaluatorException ee2 = (EvaluatorException)(re = (EvaluatorException)t);
            errorName = "InternalError";
            errorMsg = ee2.getMessage();
        }
        else {
            if (!cx.hasFeature(13)) {
                throw Kit.codeBug();
            }
            re = new WrappedException(t);
            errorName = "JavaException";
            errorMsg = t.toString();
        }
        String sourceUri = re.sourceName();
        if (sourceUri == null) {
            sourceUri = "";
        }
        final int line = re.lineNumber();
        Object[] args;
        if (line > 0) {
            args = new Object[] { errorMsg, sourceUri, line };
        }
        else {
            args = new Object[] { errorMsg, sourceUri };
        }
        final Scriptable errorObject = cx.newObject(scope, errorName, args);
        ScriptableObject.putProperty(errorObject, "name", errorName);
        if (errorObject instanceof NativeError) {
            ((NativeError)errorObject).setStackProvider(re);
        }
        if (javaException != null && isVisible(cx, javaException)) {
            final Object wrap = cx.getWrapFactory().wrap(cx, scope, javaException, null);
            ScriptableObject.defineProperty(errorObject, "javaException", wrap, 7);
        }
        if (isVisible(cx, re)) {
            final Object wrap = cx.getWrapFactory().wrap(cx, scope, re, null);
            ScriptableObject.defineProperty(errorObject, "rhinoException", wrap, 7);
        }
        return errorObject;
    }
    
    private static boolean isVisible(final Context cx, final Object obj) {
        final ClassShutter shutter = cx.getClassShutter();
        return shutter == null || shutter.visibleToScripts(obj.getClass().getName());
    }
    
    public static Scriptable enterWith(final Object obj, final Context cx, final Scriptable scope) {
        final Scriptable sobj = toObjectOrNull(cx, obj, scope);
        if (sobj == null) {
            throw typeError1("msg.undef.with", toString(obj));
        }
        if (sobj instanceof XMLObject) {
            final XMLObject xmlObject = (XMLObject)sobj;
            return xmlObject.enterWith(scope);
        }
        return new NativeWith(scope, sobj);
    }
    
    public static Scriptable leaveWith(final Scriptable scope) {
        final NativeWith nw = (NativeWith)scope;
        return nw.getParentScope();
    }
    
    public static Scriptable enterDotQuery(final Object value, final Scriptable scope) {
        if (!(value instanceof XMLObject)) {
            throw notXmlError(value);
        }
        final XMLObject object = (XMLObject)value;
        return object.enterDotQuery(scope);
    }
    
    public static Object updateDotQuery(final boolean value, final Scriptable scope) {
        final NativeWith nw = (NativeWith)scope;
        return nw.updateDotQuery(value);
    }
    
    public static Scriptable leaveDotQuery(final Scriptable scope) {
        final NativeWith nw = (NativeWith)scope;
        return nw.getParentScope();
    }
    
    public static void setFunctionProtoAndParent(final BaseFunction fn, final Scriptable scope) {
        fn.setParentScope(scope);
        fn.setPrototype(ScriptableObject.getFunctionPrototype(scope));
    }
    
    public static void setObjectProtoAndParent(final ScriptableObject object, Scriptable scope) {
        scope = ScriptableObject.getTopLevelScope(scope);
        object.setParentScope(scope);
        final Scriptable proto = ScriptableObject.getClassPrototype(scope, object.getClassName());
        object.setPrototype(proto);
    }
    
    public static void setBuiltinProtoAndParent(final ScriptableObject object, Scriptable scope, final TopLevel.Builtins type) {
        scope = ScriptableObject.getTopLevelScope(scope);
        object.setParentScope(scope);
        object.setPrototype(TopLevel.getBuiltinPrototype(scope, type));
    }
    
    public static void initFunction(final Context cx, Scriptable scope, final NativeFunction function, final int type, final boolean fromEvalCode) {
        if (type == 1) {
            final String name = function.getFunctionName();
            if (name != null && name.length() != 0) {
                if (!fromEvalCode) {
                    ScriptableObject.defineProperty(scope, name, function, 4);
                }
                else {
                    scope.put(name, scope, function);
                }
            }
        }
        else {
            if (type != 3) {
                throw Kit.codeBug();
            }
            final String name = function.getFunctionName();
            if (name != null && name.length() != 0) {
                while (scope instanceof NativeWith) {
                    scope = scope.getParentScope();
                }
                scope.put(name, scope, function);
            }
        }
    }
    
    public static Scriptable newArrayLiteral(final Object[] objects, final int[] skipIndices, final Context cx, final Scriptable scope) {
        final int SKIP_DENSITY = 2;
        final int count = objects.length;
        int skipCount = 0;
        if (skipIndices != null) {
            skipCount = skipIndices.length;
        }
        final int length = count + skipCount;
        if (length > 1 && skipCount * 2 < length) {
            Object[] sparse;
            if (skipCount == 0) {
                sparse = objects;
            }
            else {
                sparse = new Object[length];
                int skip = 0;
                int i = 0;
                int j = 0;
                while (i != length) {
                    if (skip != skipCount && skipIndices[skip] == i) {
                        sparse[i] = Scriptable.NOT_FOUND;
                        ++skip;
                    }
                    else {
                        sparse[i] = objects[j];
                        ++j;
                    }
                    ++i;
                }
            }
            return cx.newArray(scope, sparse);
        }
        final Scriptable array = cx.newArray(scope, length);
        int skip = 0;
        int i = 0;
        int j = 0;
        while (i != length) {
            if (skip != skipCount && skipIndices[skip] == i) {
                ++skip;
            }
            else {
                array.put(i, array, objects[j]);
                ++j;
            }
            ++i;
        }
        return array;
    }
    
    @Deprecated
    public static Scriptable newObjectLiteral(final Object[] propertyIds, final Object[] propertyValues, final Context cx, final Scriptable scope) {
        return newObjectLiteral(propertyIds, propertyValues, null, cx, scope);
    }
    
    public static Scriptable newObjectLiteral(final Object[] propertyIds, final Object[] propertyValues, final int[] getterSetters, final Context cx, final Scriptable scope) {
        final Scriptable object = cx.newObject(scope);
        for (int i = 0, end = propertyIds.length; i != end; ++i) {
            final Object id = propertyIds[i];
            final int getterSetter = (getterSetters == null) ? 0 : getterSetters[i];
            final Object value = propertyValues[i];
            if (id instanceof String) {
                if (getterSetter == 0) {
                    if (isSpecialProperty((String)id)) {
                        final Ref ref = specialRef(object, (String)id, cx, scope);
                        ref.set(cx, scope, value);
                    }
                    else {
                        object.put((String)id, object, value);
                    }
                }
                else {
                    final ScriptableObject so = (ScriptableObject)object;
                    final Callable getterOrSetter = (Callable)value;
                    final boolean isSetter = getterSetter == 1;
                    so.setGetterOrSetter((String)id, 0, getterOrSetter, isSetter);
                }
            }
            else {
                final int index = (int)id;
                object.put(index, object, value);
            }
        }
        return object;
    }
    
    public static boolean isArrayObject(final Object obj) {
        return obj instanceof NativeArray || obj instanceof Arguments;
    }
    
    public static Object[] getArrayElements(final Scriptable object) {
        final Context cx = Context.getContext();
        final long longLen = NativeArray.getLengthProperty(cx, object);
        if (longLen > 2147483647L) {
            throw new IllegalArgumentException();
        }
        final int len = (int)longLen;
        if (len == 0) {
            return ScriptRuntime.emptyArgs;
        }
        final Object[] result = new Object[len];
        for (int i = 0; i < len; ++i) {
            final Object elem = ScriptableObject.getProperty(object, i);
            result[i] = ((elem == Scriptable.NOT_FOUND) ? Undefined.instance : elem);
        }
        return result;
    }
    
    static void checkDeprecated(final Context cx, final String name) {
        final int version = cx.getLanguageVersion();
        if (version >= 140 || version == 0) {
            final String msg = getMessage1("msg.deprec.ctor", name);
            if (version != 0) {
                throw Context.reportRuntimeError(msg);
            }
            Context.reportWarning(msg);
        }
    }
    
    public static String getMessage0(final String messageId) {
        return getMessage(messageId, null);
    }
    
    public static String getMessage1(final String messageId, final Object arg1) {
        final Object[] arguments = { arg1 };
        return getMessage(messageId, arguments);
    }
    
    public static String getMessage2(final String messageId, final Object arg1, final Object arg2) {
        final Object[] arguments = { arg1, arg2 };
        return getMessage(messageId, arguments);
    }
    
    public static String getMessage3(final String messageId, final Object arg1, final Object arg2, final Object arg3) {
        final Object[] arguments = { arg1, arg2, arg3 };
        return getMessage(messageId, arguments);
    }
    
    public static String getMessage4(final String messageId, final Object arg1, final Object arg2, final Object arg3, final Object arg4) {
        final Object[] arguments = { arg1, arg2, arg3, arg4 };
        return getMessage(messageId, arguments);
    }
    
    public static String getMessage(final String messageId, final Object[] arguments) {
        return ScriptRuntime.messageProvider.getMessage(messageId, arguments);
    }
    
    public static EcmaError constructError(final String error, final String message) {
        final int[] linep = { 0 };
        final String filename = Context.getSourcePositionFromStack(linep);
        return constructError(error, message, filename, linep[0], null, 0);
    }
    
    public static EcmaError constructError(final String error, final String message, final int lineNumberDelta) {
        final int[] linep = { 0 };
        final String filename = Context.getSourcePositionFromStack(linep);
        if (linep[0] != 0) {
            final int[] array = linep;
            final int n = 0;
            array[n] += lineNumberDelta;
        }
        return constructError(error, message, filename, linep[0], null, 0);
    }
    
    public static EcmaError constructError(final String error, final String message, final String sourceName, final int lineNumber, final String lineSource, final int columnNumber) {
        return new EcmaError(error, message, sourceName, lineNumber, lineSource, columnNumber);
    }
    
    public static EcmaError rangeError(final String message) {
        return constructError("RangeError", message);
    }
    
    public static EcmaError typeError(final String message) {
        return constructError("TypeError", message);
    }
    
    public static EcmaError typeError0(final String messageId) {
        final String msg = getMessage0(messageId);
        return typeError(msg);
    }
    
    public static EcmaError typeError1(final String messageId, final Object arg1) {
        final String msg = getMessage1(messageId, arg1);
        return typeError(msg);
    }
    
    public static EcmaError typeError2(final String messageId, final Object arg1, final Object arg2) {
        final String msg = getMessage2(messageId, arg1, arg2);
        return typeError(msg);
    }
    
    public static EcmaError typeError3(final String messageId, final String arg1, final String arg2, final String arg3) {
        final String msg = getMessage3(messageId, arg1, arg2, arg3);
        return typeError(msg);
    }
    
    public static RuntimeException undefReadError(final Object object, final Object id) {
        return typeError2("msg.undef.prop.read", toString(object), toString(id));
    }
    
    public static RuntimeException undefCallError(final Object object, final Object id) {
        return typeError2("msg.undef.method.call", toString(object), toString(id));
    }
    
    public static RuntimeException undefWriteError(final Object object, final Object id, final Object value) {
        return typeError3("msg.undef.prop.write", toString(object), toString(id), toString(value));
    }
    
    private static RuntimeException undefDeleteError(final Object object, final Object id) {
        throw typeError2("msg.undef.prop.delete", toString(object), toString(id));
    }
    
    public static RuntimeException notFoundError(final Scriptable object, final String property) {
        final String msg = getMessage1("msg.is.not.defined", property);
        throw constructError("ReferenceError", msg);
    }
    
    public static RuntimeException notFunctionError(final Object value) {
        return notFunctionError(value, value);
    }
    
    public static RuntimeException notFunctionError(final Object value, final Object messageHelper) {
        final String msg = (messageHelper == null) ? "null" : messageHelper.toString();
        if (value == Scriptable.NOT_FOUND) {
            return typeError1("msg.function.not.found", msg);
        }
        return typeError2("msg.isnt.function", msg, typeof(value));
    }
    
    public static RuntimeException notFunctionError(final Object obj, final Object value, final String propertyName) {
        String objString = toString(obj);
        if (obj instanceof NativeFunction) {
            final int paren = objString.indexOf(41);
            final int curly = objString.indexOf(123, paren);
            if (curly > -1) {
                objString = String.valueOf(objString.substring(0, curly + 1)) + "...}";
            }
        }
        if (value == Scriptable.NOT_FOUND) {
            return typeError2("msg.function.not.found.in", propertyName, objString);
        }
        return typeError3("msg.isnt.function.in", propertyName, objString, typeof(value));
    }
    
    private static RuntimeException notXmlError(final Object value) {
        throw typeError1("msg.isnt.xml.object", toString(value));
    }
    
    private static void warnAboutNonJSObject(final Object nonJSObject) {
        final String message = "RHINO USAGE WARNING: Missed Context.javaToJS() conversion:\nRhino runtime detected object " + nonJSObject + " of class " + nonJSObject.getClass().getName() + " where it expected String, Number, Boolean or Scriptable instance. Please check your code for missing Context.javaToJS() call.";
        Context.reportWarning(message);
        System.err.println(message);
    }
    
    public static RegExpProxy getRegExpProxy(final Context cx) {
        return cx.getRegExpProxy();
    }
    
    public static void setRegExpProxy(final Context cx, final RegExpProxy proxy) {
        if (proxy == null) {
            throw new IllegalArgumentException();
        }
        cx.regExpProxy = proxy;
    }
    
    public static RegExpProxy checkRegExpProxy(final Context cx) {
        final RegExpProxy result = getRegExpProxy(cx);
        if (result == null) {
            throw Context.reportRuntimeError0("msg.no.regexp");
        }
        return result;
    }
    
    public static Scriptable wrapRegExp(final Context cx, final Scriptable scope, final Object compiled) {
        return cx.getRegExpProxy().wrapRegExp(cx, scope, compiled);
    }
    
    private static XMLLib currentXMLLib(final Context cx) {
        if (cx.topCallScope == null) {
            throw new IllegalStateException();
        }
        XMLLib xmlLib = cx.cachedXMLLib;
        if (xmlLib == null) {
            xmlLib = XMLLib.extractFromScope(cx.topCallScope);
            if (xmlLib == null) {
                throw new IllegalStateException();
            }
            cx.cachedXMLLib = xmlLib;
        }
        return xmlLib;
    }
    
    public static String escapeAttributeValue(final Object value, final Context cx) {
        final XMLLib xmlLib = currentXMLLib(cx);
        return xmlLib.escapeAttributeValue(value);
    }
    
    public static String escapeTextValue(final Object value, final Context cx) {
        final XMLLib xmlLib = currentXMLLib(cx);
        return xmlLib.escapeTextValue(value);
    }
    
    public static Ref memberRef(final Object obj, final Object elem, final Context cx, final int memberTypeFlags) {
        if (!(obj instanceof XMLObject)) {
            throw notXmlError(obj);
        }
        final XMLObject xmlObject = (XMLObject)obj;
        return xmlObject.memberRef(cx, elem, memberTypeFlags);
    }
    
    public static Ref memberRef(final Object obj, final Object namespace, final Object elem, final Context cx, final int memberTypeFlags) {
        if (!(obj instanceof XMLObject)) {
            throw notXmlError(obj);
        }
        final XMLObject xmlObject = (XMLObject)obj;
        return xmlObject.memberRef(cx, namespace, elem, memberTypeFlags);
    }
    
    public static Ref nameRef(final Object name, final Context cx, final Scriptable scope, final int memberTypeFlags) {
        final XMLLib xmlLib = currentXMLLib(cx);
        return xmlLib.nameRef(cx, name, scope, memberTypeFlags);
    }
    
    public static Ref nameRef(final Object namespace, final Object name, final Context cx, final Scriptable scope, final int memberTypeFlags) {
        final XMLLib xmlLib = currentXMLLib(cx);
        return xmlLib.nameRef(cx, namespace, name, scope, memberTypeFlags);
    }
    
    private static void storeIndexResult(final Context cx, final int index) {
        cx.scratchIndex = index;
    }
    
    static int lastIndexResult(final Context cx) {
        return cx.scratchIndex;
    }
    
    public static void storeUint32Result(final Context cx, final long value) {
        if (value >>> 32 != 0L) {
            throw new IllegalArgumentException();
        }
        cx.scratchUint32 = value;
    }
    
    public static long lastUint32Result(final Context cx) {
        final long value = cx.scratchUint32;
        if (value >>> 32 != 0L) {
            throw new IllegalStateException();
        }
        return value;
    }
    
    private static void storeScriptable(final Context cx, final Scriptable value) {
        if (cx.scratchScriptable != null) {
            throw new IllegalStateException();
        }
        cx.scratchScriptable = value;
    }
    
    public static Scriptable lastStoredScriptable(final Context cx) {
        final Scriptable result = cx.scratchScriptable;
        cx.scratchScriptable = null;
        return result;
    }
    
    static String makeUrlForGeneratedScript(final boolean isEval, final String masterScriptUrl, final int masterScriptLine) {
        if (isEval) {
            return String.valueOf(masterScriptUrl) + '#' + masterScriptLine + "(eval)";
        }
        return String.valueOf(masterScriptUrl) + '#' + masterScriptLine + "(Function)";
    }
    
    static boolean isGeneratedScript(final String sourceUrl) {
        return sourceUrl.indexOf("(eval)") >= 0 || sourceUrl.indexOf("(Function)") >= 0;
    }
    
    private static RuntimeException errorWithClassName(final String msg, final Object val) {
        return Context.reportRuntimeError1(msg, val.getClass().getName());
    }
    
    public static JavaScriptException throwError(final Context cx, final Scriptable scope, final String message) {
        final int[] linep = { 0 };
        final String filename = Context.getSourcePositionFromStack(linep);
        final Scriptable error = newBuiltinObject(cx, scope, TopLevel.Builtins.Error, new Object[] { message, filename, linep[0] });
        return new JavaScriptException(error, filename, linep[0]);
    }
    
    public static JavaScriptException throwCustomError(final Context cx, final Scriptable scope, final String constructorName, final String message) {
        final int[] linep = { 0 };
        final String filename = Context.getSourcePositionFromStack(linep);
        final Scriptable error = cx.newObject(scope, constructorName, new Object[] { message, filename, linep[0] });
        return new JavaScriptException(error, filename, linep[0]);
    }
    
    static class NoSuchMethodShim implements Callable
    {
        String methodName;
        Callable noSuchMethodMethod;
        
        NoSuchMethodShim(final Callable noSuchMethodMethod, final String methodName) {
            this.noSuchMethodMethod = noSuchMethodMethod;
            this.methodName = methodName;
        }
        
        @Override
        public Object call(final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
            final Object[] nestedArgs = { this.methodName, ScriptRuntime.newArrayLiteral(args, null, cx, scope) };
            return this.noSuchMethodMethod.call(cx, scope, thisObj, nestedArgs);
        }
    }
    
    private static class IdEnumeration implements Serializable
    {
        private static final long serialVersionUID = 1L;
        Scriptable obj;
        Object[] ids;
        int index;
        ObjToIntMap used;
        Object currentId;
        int enumType;
        boolean enumNumbers;
        Scriptable iterator;
    }
    
    private static class DefaultMessageProvider implements MessageProvider
    {
        @Override
        public String getMessage(final String messageId, final Object[] arguments) {
            final String defaultResource = "org.mozilla.javascript.resources.Messages";
            final Context cx = Context.getCurrentContext();
            final Locale locale = (cx != null) ? cx.getLocale() : Locale.getDefault();
            final ResourceBundle rb = ResourceBundle.getBundle("org.mozilla.javascript.resources.Messages", locale);
            String formatString;
            try {
                formatString = rb.getString(messageId);
            }
            catch (final MissingResourceException mre) {
                throw new RuntimeException("no message resource found for message property " + messageId);
            }
            final MessageFormat formatter = new MessageFormat(formatString);
            return formatter.format(arguments);
        }
    }
    
    public interface MessageProvider
    {
        String getMessage(final String p0, final Object[] p1);
    }
}
