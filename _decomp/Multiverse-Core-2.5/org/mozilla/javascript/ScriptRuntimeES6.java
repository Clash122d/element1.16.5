// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

public class ScriptRuntimeES6
{
    public static Scriptable requireObjectCoercible(final Context cx, final Scriptable val, final IdFunctionObject idFuncObj) {
        if (val == null || Undefined.isUndefined(val)) {
            throw ScriptRuntime.typeError2("msg.called.null.or.undefined", idFuncObj.getTag(), idFuncObj.getFunctionName());
        }
        return val;
    }
}
