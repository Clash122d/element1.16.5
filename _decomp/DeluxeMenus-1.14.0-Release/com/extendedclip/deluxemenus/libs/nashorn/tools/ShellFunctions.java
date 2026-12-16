// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.tools;

import java.lang.invoke.MethodHandles;
import com.extendedclip.deluxemenus.libs.nashorn.internal.lookup.Lookup;
import com.extendedclip.deluxemenus.libs.nashorn.internal.objects.Global;
import java.io.IOException;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptingFunctions;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.JSType;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.ScriptRuntime;
import java.lang.invoke.MethodHandle;

public final class ShellFunctions
{
    public static final MethodHandle INPUT;
    public static final MethodHandle EVALINPUT;
    
    private ShellFunctions() {
    }
    
    public static Object input(final Object self, final Object endMarker, final Object prompt) throws IOException {
        final String endMarkerStr = (endMarker != ScriptRuntime.UNDEFINED) ? JSType.toString(endMarker) : "";
        final String promptStr = (prompt != ScriptRuntime.UNDEFINED) ? JSType.toString(prompt) : ">> ";
        final StringBuilder buf = new StringBuilder();
        while (true) {
            final String line = ScriptingFunctions.readLine(promptStr);
            if (line == null || line.equals(endMarkerStr)) {
                break;
            }
            buf.append(line);
            buf.append('\n');
        }
        return buf.toString();
    }
    
    public static Object evalinput(final Object self, final Object endMarker, final Object prompt) throws IOException {
        return Global.eval(self, input(self, endMarker, prompt));
    }
    
    private static MethodHandle findOwnMH(final String name, final Class<?> rtype, final Class<?>... types) {
        return Lookup.MH.findStatic(MethodHandles.lookup(), ShellFunctions.class, name, Lookup.MH.type(rtype, types));
    }
    
    static {
        INPUT = findOwnMH("input", Object.class, Object.class, Object.class, Object.class);
        EVALINPUT = findOwnMH("evalinput", Object.class, Object.class, Object.class, Object.class);
    }
}
