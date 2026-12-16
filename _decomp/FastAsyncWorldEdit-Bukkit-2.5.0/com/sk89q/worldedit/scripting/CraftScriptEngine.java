// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.scripting;

import java.util.Map;

public interface CraftScriptEngine
{
    void setTimeLimit(final int milliseconds);
    
    int getTimeLimit();
    
    Object evaluate(final String script, final String filename, final Map<String, Object> args) throws Throwable;
}
