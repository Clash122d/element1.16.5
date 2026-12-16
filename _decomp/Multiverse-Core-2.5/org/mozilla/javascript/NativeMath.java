// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import org.mozilla.javascript.typedarrays.Conversions;

final class NativeMath extends IdScriptableObject
{
    static final long serialVersionUID = -8838847185801131569L;
    private static final Object MATH_TAG;
    private static final int Id_toSource = 1;
    private static final int Id_abs = 2;
    private static final int Id_acos = 3;
    private static final int Id_asin = 4;
    private static final int Id_atan = 5;
    private static final int Id_atan2 = 6;
    private static final int Id_ceil = 7;
    private static final int Id_cos = 8;
    private static final int Id_exp = 9;
    private static final int Id_floor = 10;
    private static final int Id_log = 11;
    private static final int Id_max = 12;
    private static final int Id_min = 13;
    private static final int Id_pow = 14;
    private static final int Id_random = 15;
    private static final int Id_round = 16;
    private static final int Id_sin = 17;
    private static final int Id_sqrt = 18;
    private static final int Id_tan = 19;
    private static final int Id_cbrt = 20;
    private static final int Id_cosh = 21;
    private static final int Id_expm1 = 22;
    private static final int Id_hypot = 23;
    private static final int Id_log1p = 24;
    private static final int Id_log10 = 25;
    private static final int Id_sinh = 26;
    private static final int Id_tanh = 27;
    private static final int Id_imul = 28;
    private static final int Id_trunc = 29;
    private static final int LAST_METHOD_ID = 29;
    private static final int Id_E = 30;
    private static final int Id_PI = 31;
    private static final int Id_LN10 = 32;
    private static final int Id_LN2 = 33;
    private static final int Id_LOG2E = 34;
    private static final int Id_LOG10E = 35;
    private static final int Id_SQRT1_2 = 36;
    private static final int Id_SQRT2 = 37;
    private static final int MAX_ID = 37;
    
    static {
        MATH_TAG = "Math";
    }
    
    static void init(final Scriptable scope, final boolean sealed) {
        final NativeMath obj = new NativeMath();
        obj.activatePrototypeMap(37);
        obj.setPrototype(ScriptableObject.getObjectPrototype(scope));
        obj.setParentScope(scope);
        if (sealed) {
            obj.sealObject();
        }
        ScriptableObject.defineProperty(scope, "Math", obj, 2);
    }
    
    private NativeMath() {
    }
    
    @Override
    public String getClassName() {
        return "Math";
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        if (id <= 29) {
            int arity = 0;
            String name = null;
            switch (id) {
                case 1: {
                    arity = 0;
                    name = "toSource";
                    break;
                }
                case 2: {
                    arity = 1;
                    name = "abs";
                    break;
                }
                case 3: {
                    arity = 1;
                    name = "acos";
                    break;
                }
                case 4: {
                    arity = 1;
                    name = "asin";
                    break;
                }
                case 5: {
                    arity = 1;
                    name = "atan";
                    break;
                }
                case 6: {
                    arity = 2;
                    name = "atan2";
                    break;
                }
                case 20: {
                    arity = 1;
                    name = "cbrt";
                    break;
                }
                case 7: {
                    arity = 1;
                    name = "ceil";
                    break;
                }
                case 8: {
                    arity = 1;
                    name = "cos";
                    break;
                }
                case 21: {
                    arity = 1;
                    name = "cosh";
                    break;
                }
                case 9: {
                    arity = 1;
                    name = "exp";
                    break;
                }
                case 22: {
                    arity = 1;
                    name = "expm1";
                    break;
                }
                case 10: {
                    arity = 1;
                    name = "floor";
                    break;
                }
                case 23: {
                    arity = 2;
                    name = "hypot";
                    break;
                }
                case 28: {
                    arity = 2;
                    name = "imul";
                    break;
                }
                case 11: {
                    arity = 1;
                    name = "log";
                    break;
                }
                case 24: {
                    arity = 1;
                    name = "log1p";
                    break;
                }
                case 25: {
                    arity = 1;
                    name = "log10";
                    break;
                }
                case 12: {
                    arity = 2;
                    name = "max";
                    break;
                }
                case 13: {
                    arity = 2;
                    name = "min";
                    break;
                }
                case 14: {
                    arity = 2;
                    name = "pow";
                    break;
                }
                case 15: {
                    arity = 0;
                    name = "random";
                    break;
                }
                case 16: {
                    arity = 1;
                    name = "round";
                    break;
                }
                case 17: {
                    arity = 1;
                    name = "sin";
                    break;
                }
                case 26: {
                    arity = 1;
                    name = "sinh";
                    break;
                }
                case 18: {
                    arity = 1;
                    name = "sqrt";
                    break;
                }
                case 19: {
                    arity = 1;
                    name = "tan";
                    break;
                }
                case 27: {
                    arity = 1;
                    name = "tanh";
                    break;
                }
                case 29: {
                    arity = 1;
                    name = "trunc";
                    break;
                }
                default: {
                    throw new IllegalStateException(String.valueOf(id));
                }
            }
            this.initPrototypeMethod(NativeMath.MATH_TAG, id, name, arity);
        }
        else {
            String name = null;
            double x = 0.0;
            switch (id) {
                case 30: {
                    x = 2.718281828459045;
                    name = "E";
                    break;
                }
                case 31: {
                    x = 3.141592653589793;
                    name = "PI";
                    break;
                }
                case 32: {
                    x = 2.302585092994046;
                    name = "LN10";
                    break;
                }
                case 33: {
                    x = 0.6931471805599453;
                    name = "LN2";
                    break;
                }
                case 34: {
                    x = 1.4426950408889634;
                    name = "LOG2E";
                    break;
                }
                case 35: {
                    x = 0.4342944819032518;
                    name = "LOG10E";
                    break;
                }
                case 36: {
                    x = 0.7071067811865476;
                    name = "SQRT1_2";
                    break;
                }
                case 37: {
                    x = 1.4142135623730951;
                    name = "SQRT2";
                    break;
                }
                default: {
                    throw new IllegalStateException(String.valueOf(id));
                }
            }
            this.initPrototypeValue(id, name, ScriptRuntime.wrapNumber(x), 7);
        }
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag(NativeMath.MATH_TAG)) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int methodId = f.methodId();
        double x = 0.0;
        switch (methodId) {
            case 1: {
                return "Math";
            }
            case 2: {
                x = ScriptRuntime.toNumber(args, 0);
                x = ((x == 0.0) ? 0.0 : ((x < 0.0) ? (-x) : x));
                break;
            }
            case 3:
            case 4: {
                x = ScriptRuntime.toNumber(args, 0);
                if (x == x && -1.0 <= x && x <= 1.0) {
                    x = ((methodId == 3) ? Math.acos(x) : Math.asin(x));
                    break;
                }
                x = Double.NaN;
                break;
            }
            case 5: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.atan(x);
                break;
            }
            case 6: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.atan2(x, ScriptRuntime.toNumber(args, 1));
                break;
            }
            case 20: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.cbrt(x);
                break;
            }
            case 7: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.ceil(x);
                break;
            }
            case 8: {
                x = ScriptRuntime.toNumber(args, 0);
                x = ((x == Double.POSITIVE_INFINITY || x == Double.NEGATIVE_INFINITY) ? Double.NaN : Math.cos(x));
                break;
            }
            case 21: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.cosh(x);
                break;
            }
            case 23: {
                x = this.js_hypot(args);
                break;
            }
            case 9: {
                x = ScriptRuntime.toNumber(args, 0);
                x = ((x == Double.POSITIVE_INFINITY) ? x : ((x == Double.NEGATIVE_INFINITY) ? 0.0 : Math.exp(x)));
                break;
            }
            case 22: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.expm1(x);
                break;
            }
            case 10: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.floor(x);
                break;
            }
            case 28: {
                return this.js_imul(args);
            }
            case 11: {
                x = ScriptRuntime.toNumber(args, 0);
                x = ((x < 0.0) ? Double.NaN : Math.log(x));
                break;
            }
            case 24: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.log1p(x);
                break;
            }
            case 25: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.log10(x);
                break;
            }
            case 12:
            case 13: {
                x = ((methodId == 12) ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
                for (int i = 0; i != args.length; ++i) {
                    final double d = ScriptRuntime.toNumber(args[i]);
                    if (d != d) {
                        x = d;
                        break;
                    }
                    if (methodId == 12) {
                        x = Math.max(x, d);
                    }
                    else {
                        x = Math.min(x, d);
                    }
                }
                break;
            }
            case 14: {
                x = ScriptRuntime.toNumber(args, 0);
                x = this.js_pow(x, ScriptRuntime.toNumber(args, 1));
                break;
            }
            case 15: {
                x = Math.random();
                break;
            }
            case 16: {
                x = ScriptRuntime.toNumber(args, 0);
                if (x != x || x == Double.POSITIVE_INFINITY || x == Double.NEGATIVE_INFINITY) {
                    break;
                }
                final long l = Math.round(x);
                if (l != 0L) {
                    x = (double)l;
                    break;
                }
                if (x < 0.0) {
                    x = ScriptRuntime.negativeZero;
                    break;
                }
                if (x != 0.0) {
                    x = 0.0;
                    break;
                }
                break;
            }
            case 17: {
                x = ScriptRuntime.toNumber(args, 0);
                x = ((x == Double.POSITIVE_INFINITY || x == Double.NEGATIVE_INFINITY) ? Double.NaN : Math.sin(x));
                break;
            }
            case 26: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.sinh(x);
                break;
            }
            case 18: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.sqrt(x);
                break;
            }
            case 19: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.tan(x);
                break;
            }
            case 27: {
                x = ScriptRuntime.toNumber(args, 0);
                x = Math.tanh(x);
                break;
            }
            case 29: {
                x = ScriptRuntime.toNumber(args, 0);
                x = this.js_trunc(x);
                break;
            }
            default: {
                throw new IllegalStateException(String.valueOf(methodId));
            }
        }
        return ScriptRuntime.wrapNumber(x);
    }
    
    private double js_pow(final double x, final double y) {
        double result;
        if (y != y) {
            result = y;
        }
        else if (y == 0.0) {
            result = 1.0;
        }
        else if (x == 0.0) {
            if (1.0 / x > 0.0) {
                result = ((y > 0.0) ? 0.0 : Double.POSITIVE_INFINITY);
            }
            else {
                final long y_long = (long)y;
                if (y_long == y && (y_long & 0x1L) != 0x0L) {
                    result = ((y > 0.0) ? -0.0 : Double.NEGATIVE_INFINITY);
                }
                else {
                    result = ((y > 0.0) ? 0.0 : Double.POSITIVE_INFINITY);
                }
            }
        }
        else {
            result = Math.pow(x, y);
            if (result != result) {
                if (y == Double.POSITIVE_INFINITY) {
                    if (x < -1.0 || 1.0 < x) {
                        result = Double.POSITIVE_INFINITY;
                    }
                    else if (-1.0 < x && x < 1.0) {
                        result = 0.0;
                    }
                }
                else if (y == Double.NEGATIVE_INFINITY) {
                    if (x < -1.0 || 1.0 < x) {
                        result = 0.0;
                    }
                    else if (-1.0 < x && x < 1.0) {
                        result = Double.POSITIVE_INFINITY;
                    }
                }
                else if (x == Double.POSITIVE_INFINITY) {
                    result = ((y > 0.0) ? Double.POSITIVE_INFINITY : 0.0);
                }
                else if (x == Double.NEGATIVE_INFINITY) {
                    final long y_long = (long)y;
                    if (y_long == y && (y_long & 0x1L) != 0x0L) {
                        result = ((y > 0.0) ? Double.NEGATIVE_INFINITY : -0.0);
                    }
                    else {
                        result = ((y > 0.0) ? Double.POSITIVE_INFINITY : 0.0);
                    }
                }
            }
        }
        return result;
    }
    
    private double js_hypot(final Object[] args) {
        if (args == null) {
            return 0.0;
        }
        double y = 0.0;
        for (final Object o : args) {
            final double d = ScriptRuntime.toNumber(o);
            if (d == ScriptRuntime.NaN) {
                return d;
            }
            if (d == Double.POSITIVE_INFINITY || d == Double.NEGATIVE_INFINITY) {
                return Double.POSITIVE_INFINITY;
            }
            y += d * d;
        }
        return Math.sqrt(y);
    }
    
    private double js_trunc(final double d) {
        return (d < 0.0) ? Math.ceil(d) : Math.floor(d);
    }
    
    private Object js_imul(final Object[] args) {
        if (args == null || args.length < 2) {
            return ScriptRuntime.wrapNumber(ScriptRuntime.NaN);
        }
        final long x = Conversions.toUint32(args[0]);
        final long y = Conversions.toUint32(args[1]);
        final long product = x * y % 4294967296L;
        final long result = (product >= 2147483648L) ? (product - 4294967296L) : product;
        return ScriptRuntime.toNumber(result);
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        int id = 0;
        String X = null;
        Label_0907: {
            switch (s.length()) {
                case 1: {
                    if (s.charAt(0) == 'E') {
                        id = 30;
                        return id;
                    }
                    break;
                }
                case 2: {
                    if (s.charAt(0) == 'P' && s.charAt(1) == 'I') {
                        id = 31;
                        return id;
                    }
                    break;
                }
                case 3: {
                    switch (s.charAt(0)) {
                        case 'L': {
                            if (s.charAt(2) == '2' && s.charAt(1) == 'N') {
                                id = 33;
                                return id;
                            }
                            break Label_0907;
                        }
                        case 'a': {
                            if (s.charAt(2) == 's' && s.charAt(1) == 'b') {
                                id = 2;
                                return id;
                            }
                            break Label_0907;
                        }
                        case 'c': {
                            if (s.charAt(2) == 's' && s.charAt(1) == 'o') {
                                id = 8;
                                return id;
                            }
                            break Label_0907;
                        }
                        case 'e': {
                            if (s.charAt(2) == 'p' && s.charAt(1) == 'x') {
                                id = 9;
                                return id;
                            }
                            break Label_0907;
                        }
                        case 'l': {
                            if (s.charAt(2) == 'g' && s.charAt(1) == 'o') {
                                id = 11;
                                return id;
                            }
                            break Label_0907;
                        }
                        case 'm': {
                            final int c = s.charAt(2);
                            if (c == 110) {
                                if (s.charAt(1) == 'i') {
                                    id = 13;
                                    return id;
                                }
                                break Label_0907;
                            }
                            else {
                                if (c == 120 && s.charAt(1) == 'a') {
                                    id = 12;
                                    return id;
                                }
                                break Label_0907;
                            }
                            break;
                        }
                        case 'p': {
                            if (s.charAt(2) == 'w' && s.charAt(1) == 'o') {
                                id = 14;
                                return id;
                            }
                            break Label_0907;
                        }
                        case 's': {
                            if (s.charAt(2) == 'n' && s.charAt(1) == 'i') {
                                id = 17;
                                return id;
                            }
                            break Label_0907;
                        }
                        case 't': {
                            if (s.charAt(2) == 'n' && s.charAt(1) == 'a') {
                                id = 19;
                                return id;
                            }
                            break Label_0907;
                        }
                        default: {
                            break Label_0907;
                        }
                    }
                    break;
                }
                case 4: {
                    switch (s.charAt(1)) {
                        case 'N': {
                            X = "LN10";
                            id = 32;
                            break Label_0907;
                        }
                        case 'a': {
                            X = "tanh";
                            id = 27;
                            break Label_0907;
                        }
                        case 'b': {
                            X = "cbrt";
                            id = 20;
                            break Label_0907;
                        }
                        case 'c': {
                            X = "acos";
                            id = 3;
                            break Label_0907;
                        }
                        case 'e': {
                            X = "ceil";
                            id = 7;
                            break Label_0907;
                        }
                        case 'i': {
                            X = "sinh";
                            id = 26;
                            break Label_0907;
                        }
                        case 'm': {
                            X = "imul";
                            id = 28;
                            break Label_0907;
                        }
                        case 'o': {
                            X = "cosh";
                            id = 21;
                            break Label_0907;
                        }
                        case 'q': {
                            X = "sqrt";
                            id = 18;
                            break Label_0907;
                        }
                        case 's': {
                            X = "asin";
                            id = 4;
                            break Label_0907;
                        }
                        case 't': {
                            X = "atan";
                            id = 5;
                            break Label_0907;
                        }
                        default: {
                            break Label_0907;
                        }
                    }
                    break;
                }
                case 5: {
                    switch (s.charAt(0)) {
                        case 'L': {
                            X = "LOG2E";
                            id = 34;
                            break Label_0907;
                        }
                        case 'S': {
                            X = "SQRT2";
                            id = 37;
                            break Label_0907;
                        }
                        case 'a': {
                            X = "atan2";
                            id = 6;
                            break Label_0907;
                        }
                        case 'e': {
                            X = "expm1";
                            id = 22;
                            break Label_0907;
                        }
                        case 'f': {
                            X = "floor";
                            id = 10;
                            break Label_0907;
                        }
                        case 'h': {
                            X = "hypot";
                            id = 23;
                            break Label_0907;
                        }
                        case 'l': {
                            final int c = s.charAt(4);
                            if (c == 48) {
                                X = "log10";
                                id = 25;
                                break Label_0907;
                            }
                            if (c == 112) {
                                X = "log1p";
                                id = 24;
                                break Label_0907;
                            }
                            break Label_0907;
                        }
                        case 'r': {
                            X = "round";
                            id = 16;
                            break Label_0907;
                        }
                        case 't': {
                            X = "trunc";
                            id = 29;
                            break Label_0907;
                        }
                        default: {
                            break Label_0907;
                        }
                    }
                    break;
                }
                case 6: {
                    final int c = s.charAt(0);
                    if (c == 76) {
                        X = "LOG10E";
                        id = 35;
                        break;
                    }
                    if (c == 114) {
                        X = "random";
                        id = 15;
                        break;
                    }
                    break;
                }
                case 7: {
                    X = "SQRT1_2";
                    id = 36;
                    break;
                }
                case 8: {
                    X = "toSource";
                    id = 1;
                    break;
                }
            }
        }
        if (X != null && X != s && !X.equals(s)) {
            id = 0;
        }
        return id;
    }
}
