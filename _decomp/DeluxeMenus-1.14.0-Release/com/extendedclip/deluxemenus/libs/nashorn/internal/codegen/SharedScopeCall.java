// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.codegen;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.options.Options;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.UnwarrantedOptimismException;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptObject;
import java.util.EnumSet;
import java.util.Arrays;
import com.extendedclip.deluxemenus.libs.nashorn.internal.ir.Symbol;
import com.extendedclip.deluxemenus.libs.nashorn.internal.codegen.types.Type;

class SharedScopeCall
{
    public static final int SHARED_CALL_THRESHOLD;
    public static final int SHARED_GET_THRESHOLD;
    private static final CompilerConstants.Call REPLACE_PROGRAM_POINT;
    private static final int FIXED_PARAM_COUNT = 3;
    private final Type valueType;
    private final Symbol symbol;
    private final Type returnType;
    private final Type[] paramTypes;
    private final int flags;
    private final boolean isCall;
    private final boolean isOptimistic;
    private CompileUnit compileUnit;
    private String methodName;
    private String staticSignature;
    
    SharedScopeCall(final Symbol symbol, final Type valueType, final Type returnType, final Type[] paramTypes, final int flags, final boolean isOptimistic) {
        this.symbol = symbol;
        this.valueType = valueType;
        this.returnType = returnType;
        this.paramTypes = paramTypes;
        this.flags = flags;
        this.isCall = (paramTypes != null);
        this.isOptimistic = isOptimistic;
    }
    
    @Override
    public int hashCode() {
        return this.symbol.hashCode() ^ this.returnType.hashCode() ^ Arrays.hashCode(this.paramTypes) ^ this.flags ^ Boolean.hashCode(this.isOptimistic);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof SharedScopeCall) {
            final SharedScopeCall c = (SharedScopeCall)obj;
            return this.symbol.equals(c.symbol) && this.flags == c.flags && this.returnType.equals(c.returnType) && Arrays.equals(this.paramTypes, c.paramTypes) && this.isOptimistic == c.isOptimistic;
        }
        return false;
    }
    
    protected void setClassAndName(final CompileUnit compileUnit, final String methodName) {
        this.compileUnit = compileUnit;
        this.methodName = methodName;
    }
    
    public void generateInvoke(final MethodEmitter method) {
        method.invokestatic(this.compileUnit.getUnitClassName(), this.methodName, this.getStaticSignature());
    }
    
    protected void generateScopeCall() {
        final ClassEmitter classEmitter = this.compileUnit.getClassEmitter();
        final EnumSet<ClassEmitter.Flag> methodFlags = EnumSet.of(ClassEmitter.Flag.STATIC);
        final MethodEmitter method = classEmitter.method(methodFlags, this.methodName, this.getStaticSignature());
        method.begin();
        method.load(Type.OBJECT, 0);
        method.load(Type.INT, 1);
        method.invoke(ScriptObject.GET_PROTO_DEPTH);
        assert !(!this.valueType.isObject());
        Label endTry;
        Label catchLabel;
        if (this.isOptimistic) {
            final Label beginTry = new Label("begin_try");
            endTry = new Label("end_try");
            catchLabel = new Label("catch_label");
            method.label(beginTry);
            method._try(beginTry, endTry, catchLabel, UnwarrantedOptimismException.class, false);
        }
        else {
            final Label beginTry;
            endTry = (beginTry = (catchLabel = null));
        }
        final int getFlags = (this.isOptimistic && !this.isCall) ? (this.flags | 0x80) : this.flags;
        method.dynamicGet(this.valueType, this.symbol.getName(), getFlags, this.isCall, false);
        if (this.isCall) {
            method.convert(Type.OBJECT);
            method.loadUndefined(Type.OBJECT);
            int slot = 3;
            for (final Type type : this.paramTypes) {
                method.load(type, slot);
                slot += type.getSlots();
            }
            final int callFlags = this.isOptimistic ? (this.flags | 0x80) : this.flags;
            method.dynamicCall(this.returnType, 2 + this.paramTypes.length, callFlags, this.symbol.getName());
        }
        if (this.isOptimistic) {
            method.label(endTry);
        }
        method._return(this.returnType);
        if (this.isOptimistic) {
            method._catch(catchLabel);
            method.load(Type.INT, 2);
            method.invoke(SharedScopeCall.REPLACE_PROGRAM_POINT);
            method.athrow();
        }
        method.end();
    }
    
    private String getStaticSignature() {
        if (this.staticSignature == null) {
            if (this.paramTypes == null) {
                this.staticSignature = Type.getMethodDescriptor(this.returnType, Type.typeFor(ScriptObject.class), Type.INT, Type.INT);
            }
            else {
                final Type[] params = new Type[this.paramTypes.length + 3];
                params[0] = Type.typeFor(ScriptObject.class);
                params[1] = Type.INT;
                params[2] = Type.INT;
                System.arraycopy(this.paramTypes, 0, params, 3, this.paramTypes.length);
                this.staticSignature = Type.getMethodDescriptor(this.returnType, params);
            }
        }
        return this.staticSignature;
    }
    
    @Override
    public String toString() {
        return this.methodName + " " + this.staticSignature;
    }
    
    static {
        SHARED_CALL_THRESHOLD = Options.getIntProperty("nashorn.shared.scope.call.threshold", 5);
        SHARED_GET_THRESHOLD = Options.getIntProperty("nashorn.shared.scope.get.threshold", 100);
        REPLACE_PROGRAM_POINT = CompilerConstants.virtualCallNoLookup(UnwarrantedOptimismException.class, "replaceProgramPoint", UnwarrantedOptimismException.class, Integer.TYPE);
    }
}
