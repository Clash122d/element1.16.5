// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import org.mozilla.javascript.debug.DebuggableScript;

public abstract class NativeFunction extends BaseFunction
{
    static final long serialVersionUID = 8713897114082216401L;
    
    public final void initScriptFunction(final Context cx, final Scriptable scope) {
        ScriptRuntime.setFunctionProtoAndParent(this, scope);
    }
    
    @Override
    final String decompile(final int indent, final int flags) {
        final String encodedSource = this.getEncodedSource();
        if (encodedSource == null) {
            return super.decompile(indent, flags);
        }
        final UintMap properties = new UintMap(1);
        properties.put(1, indent);
        return Decompiler.decompile(encodedSource, flags, properties);
    }
    
    @Override
    public int getLength() {
        final int paramCount = this.getParamCount();
        if (this.getLanguageVersion() != 120) {
            return paramCount;
        }
        final Context cx = Context.getContext();
        final NativeCall activation = ScriptRuntime.findFunctionActivation(cx, this);
        if (activation == null) {
            return paramCount;
        }
        return activation.originalArgs.length;
    }
    
    @Override
    public int getArity() {
        return this.getParamCount();
    }
    
    @Deprecated
    public String jsGet_name() {
        return this.getFunctionName();
    }
    
    public String getEncodedSource() {
        return null;
    }
    
    public DebuggableScript getDebuggableView() {
        return null;
    }
    
    public Object resumeGenerator(final Context cx, final Scriptable scope, final int operation, final Object state, final Object value) {
        throw new EvaluatorException("resumeGenerator() not implemented");
    }
    
    protected abstract int getLanguageVersion();
    
    protected abstract int getParamCount();
    
    protected abstract int getParamAndVarCount();
    
    protected abstract String getParamOrVarName(final int p0);
    
    protected boolean getParamOrVarConst(final int index) {
        return false;
    }
}
