// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class NativeSymbol extends IdScriptableObject
{
    public static final String SPECIES_PROPERTY = "@@species";
    public static final String ITERATOR_PROPERTY = "@@iterator";
    public static final String TO_STRING_TAG_PROPERTY = "@@toStringTag";
    public static final String CLASS_NAME = "Symbol";
    private static final int Id_constructor = 1;
    private static final int MAX_PROTOTYPE_ID = 1;
    
    public static void init(final Context cx, final Scriptable scope, final boolean sealed) {
        final NativeSymbol obj = new NativeSymbol();
        obj.exportAsJSClass(1, scope, sealed);
    }
    
    private NativeSymbol() {
    }
    
    @Override
    public String getClassName() {
        return "Symbol";
    }
    
    @Override
    protected void fillConstructorProperties(final IdFunctionObject ctor) {
        super.fillConstructorProperties(ctor);
        ctor.defineProperty("iterator", "@@iterator", 7);
        ctor.defineProperty("species", "@@species", 7);
        ctor.defineProperty("toStringTag", "@@toStringTag", 7);
    }
    
    @Override
    protected int findPrototypeId(final String s) {
        int id = 0;
        id = 0;
        String X = null;
        if (s.length() == 11) {
            X = "constructor";
            id = 1;
        }
        if (X != null && X != s && !X.equals(s)) {
            id = 0;
        }
        return id;
    }
    
    @Override
    protected void initPrototypeId(final int id) {
        String s = null;
        int arity = -1;
        switch (id) {
            case 1: {
                arity = 0;
                s = "constructor";
                break;
            }
            default: {
                super.initPrototypeId(id);
                break;
            }
        }
        this.initPrototypeMethod("Symbol", id, s, arity);
    }
    
    @Override
    public Object execIdCall(final IdFunctionObject f, final Context cx, final Scriptable scope, final Scriptable thisObj, final Object[] args) {
        if (!f.hasTag("Symbol")) {
            return super.execIdCall(f, cx, scope, thisObj, args);
        }
        final int id = f.methodId();
        switch (id) {
            case 1: {
                return new NativeSymbol();
            }
            default: {
                return super.execIdCall(f, cx, scope, thisObj, args);
            }
        }
    }
    
    @Override
    public String getTypeOf() {
        return "symbol";
    }
}
