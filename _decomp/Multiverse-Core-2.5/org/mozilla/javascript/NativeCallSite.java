// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class NativeCallSite extends IdScriptableObject
{
    private static final String CALLSITE_TAG = "CallSite";
    private ScriptStackElement element;
    private static final int Id_constructor = 1;
    private static final int Id_getThis = 2;
    private static final int Id_getTypeName = 3;
    private static final int Id_getFunction = 4;
    private static final int Id_getFunctionName = 5;
    private static final int Id_getMethodName = 6;
    private static final int Id_getFileName = 7;
    private static final int Id_getLineNumber = 8;
    private static final int Id_getColumnNumber = 9;
    private static final int Id_getEvalOrigin = 10;
    private static final int Id_isToplevel = 11;
    private static final int Id_isEval = 12;
    private static final int Id_isNative = 13;
    private static final int Id_isConstructor = 14;
    private static final int Id_toString = 15;
    private static final int MAX_PROTOTYPE_ID = 15;
    
    static void init(final Scriptable scope, final boolean sealed) {
        final NativeCallSite cs = new NativeCallSite();
        cs.exportAsJSClass(15, scope, sealed);
    }
    
    static NativeCallSite make(final Scriptable scope, final Scriptable ctorObj) {
        final NativeCallSite cs = new NativeCallSite();
        final Scriptable proto = (Scriptable)ctorObj.get("prototype", ctorObj);
        cs.setParentScope(scope);
        cs.setPrototype(proto);
        return cs;
    }
    
    private NativeCallSite() {
    }
    
    void setElement(final ScriptStackElement elt) {
        this.element = elt;
    }
    
    @Override
    public String getClassName() {
        return "CallSite";
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        int arity = 0;
        String s = null;
        switch (id) {
            case 1: {
                arity = 0;
                s = "constructor";
                break;
            }
            case 2: {
                arity = 0;
                s = "getThis";
                break;
            }
            case 3: {
                arity = 0;
                s = "getTypeName";
                break;
            }
            case 4: {
                arity = 0;
                s = "getFunction";
                break;
            }
            case 5: {
                arity = 0;
                s = "getFunctionName";
                break;
            }
            case 6: {
                arity = 0;
                s = "getMethodName";
                break;
            }
            case 7: {
                arity = 0;
                s = "getFileName";
                break;
            }
            case 8: {
                arity = 0;
                s = "getLineNumber";
                break;
            }
            case 9: {
                arity = 0;
                s = "getColumnNumber";
                break;
            }
            case 10: {
                arity = 0;
                s = "getEvalOrigin";
                break;
            }
            case 11: {
                arity = 0;
                s = "isToplevel";
                break;
            }
            case 12: {
                arity = 0;
                s = "isEval";
                break;
            }
            case 13: {
                arity = 0;
                s = "isNative";
                break;
            }
            case 14: {
                arity = 0;
                s = "isConstructor";
                break;
            }
            case 15: {
                arity = 0;
                s = "toString";
                break;
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
        this.initPrototypeMethod("CallSite", id, s, arity);
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag("CallSite")) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int id = f.methodId();
        switch (id) {
            case 1: {
                return make(scope, f);
            }
            case 5: {
                return this.getFunctionName(thisObj);
            }
            case 7: {
                return this.getFileName(thisObj);
            }
            case 8: {
                return this.getLineNumber(thisObj);
            }
            case 2:
            case 3:
            case 4:
            case 9: {
                return this.getUndefined();
            }
            case 6: {
                return this.getNull();
            }
            case 10:
            case 11:
            case 12:
            case 13:
            case 14: {
                return this.getFalse();
            }
            case 15: {
                return this.js_toString(thisObj);
            }
            default: {
                throw new IllegalArgumentException(String.valueOf(id));
            }
        }
    }
    
    @Override
    public String toString() {
        if (this.element == null) {
            return "";
        }
        return this.element.toString();
    }
    
    private Object js_toString(Scriptable obj) {
        while (obj != null && !(obj instanceof NativeCallSite)) {
            obj = obj.getPrototype();
        }
        if (obj == null) {
            return NativeCallSite.NOT_FOUND;
        }
        final NativeCallSite cs = (NativeCallSite)obj;
        final StringBuilder sb = new StringBuilder();
        cs.element.renderJavaStyle(sb);
        return sb.toString();
    }
    
    private Object getUndefined() {
        return Undefined.instance;
    }
    
    private Object getNull() {
        return null;
    }
    
    private Object getFalse() {
        return Boolean.FALSE;
    }
    
    private Object getFunctionName(Scriptable obj) {
        while (obj != null && !(obj instanceof NativeCallSite)) {
            obj = obj.getPrototype();
        }
        if (obj == null) {
            return NativeCallSite.NOT_FOUND;
        }
        final NativeCallSite cs = (NativeCallSite)obj;
        return (cs.element == null) ? null : cs.element.functionName;
    }
    
    private Object getFileName(Scriptable obj) {
        while (obj != null && !(obj instanceof NativeCallSite)) {
            obj = obj.getPrototype();
        }
        if (obj == null) {
            return NativeCallSite.NOT_FOUND;
        }
        final NativeCallSite cs = (NativeCallSite)obj;
        return (cs.element == null) ? null : cs.element.fileName;
    }
    
    private Object getLineNumber(Scriptable obj) {
        while (obj != null && !(obj instanceof NativeCallSite)) {
            obj = obj.getPrototype();
        }
        if (obj == null) {
            return NativeCallSite.NOT_FOUND;
        }
        final NativeCallSite cs = (NativeCallSite)obj;
        if (cs.element == null || cs.element.lineNumber < 0) {
            return Undefined.instance;
        }
        return cs.element.lineNumber;
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        int id = 0;
        String X = null;
        Label_0334: {
            switch (s.length()) {
                case 6: {
                    X = "isEval";
                    id = 12;
                    break;
                }
                case 7: {
                    X = "getThis";
                    id = 2;
                    break;
                }
                case 8: {
                    final int c = s.charAt(0);
                    if (c == 105) {
                        X = "isNative";
                        id = 13;
                        break;
                    }
                    if (c == 116) {
                        X = "toString";
                        id = 15;
                        break;
                    }
                    break;
                }
                case 10: {
                    X = "isToplevel";
                    id = 11;
                    break;
                }
                case 11: {
                    switch (s.charAt(4)) {
                        case 'i': {
                            X = "getFileName";
                            id = 7;
                            break Label_0334;
                        }
                        case 't': {
                            X = "constructor";
                            id = 1;
                            break Label_0334;
                        }
                        case 'u': {
                            X = "getFunction";
                            id = 4;
                            break Label_0334;
                        }
                        case 'y': {
                            X = "getTypeName";
                            id = 3;
                            break Label_0334;
                        }
                        default: {
                            break Label_0334;
                        }
                    }
                    break;
                }
                case 13: {
                    switch (s.charAt(3)) {
                        case 'E': {
                            X = "getEvalOrigin";
                            id = 10;
                            break Label_0334;
                        }
                        case 'L': {
                            X = "getLineNumber";
                            id = 8;
                            break Label_0334;
                        }
                        case 'M': {
                            X = "getMethodName";
                            id = 6;
                            break Label_0334;
                        }
                        case 'o': {
                            X = "isConstructor";
                            id = 14;
                            break Label_0334;
                        }
                        default: {
                            break Label_0334;
                        }
                    }
                    break;
                }
                case 15: {
                    final int c = s.charAt(3);
                    if (c == 67) {
                        X = "getColumnNumber";
                        id = 9;
                        break;
                    }
                    if (c == 70) {
                        X = "getFunctionName";
                        id = 5;
                        break;
                    }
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
