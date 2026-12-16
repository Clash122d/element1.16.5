// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.scripting;

import java.util.Iterator;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.JavaScriptException;
import com.sk89q.worldedit.WorldEditException;
import org.mozilla.javascript.WrappedException;
import javax.script.ScriptException;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ImporterTopLevel;
import org.mozilla.javascript.ClassShutter;
import java.util.Map;

public class RhinoCraftScriptEngine implements CraftScriptEngine
{
    private int timeLimit;
    
    @Override
    public int getTimeLimit() {
        return this.timeLimit;
    }
    
    @Override
    public void setTimeLimit(final int milliseconds) {
        this.timeLimit = milliseconds;
    }
    
    @Override
    public Object evaluate(final String script, final String filename, final Map<String, Object> args) throws Throwable {
        final RhinoContextFactory factory = new RhinoContextFactory(this.timeLimit);
        final Context cx = factory.enterContext();
        cx.setClassShutter((ClassShutter)new MinecraftHidingClassShutter());
        final ScriptableObject scriptable = (ScriptableObject)new ImporterTopLevel(cx);
        final Scriptable scope = cx.initStandardObjects(scriptable);
        for (final Map.Entry<String, Object> entry : args.entrySet()) {
            ScriptableObject.putProperty(scope, (String)entry.getKey(), Context.javaToJS(entry.getValue(), scope));
        }
        try {
            return cx.evaluateString(scope, script, filename, 1, (Object)null);
        }
        catch (final Error e) {
            throw new ScriptException(e.getMessage());
        }
        catch (final RhinoException e2) {
            if (e2 instanceof WrappedException) {
                final Throwable cause = e2.getCause();
                if (cause instanceof WorldEditException) {
                    throw cause;
                }
            }
            int line = ((line = e2.lineNumber()) == 0) ? -1 : line;
            String msg;
            if (e2 instanceof final JavaScriptException ex) {
                msg = String.valueOf(ex.getValue());
            }
            else {
                msg = e2.getMessage();
            }
            final ScriptException scriptException = new ScriptException(msg, e2.sourceName(), line);
            scriptException.initCause((Throwable)e2);
            throw scriptException;
        }
        finally {
            Context.exit();
        }
    }
}
