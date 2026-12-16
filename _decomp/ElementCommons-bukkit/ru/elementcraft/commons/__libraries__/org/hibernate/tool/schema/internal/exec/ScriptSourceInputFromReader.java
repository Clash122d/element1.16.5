// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import java.net.URL;
import java.io.Reader;

public class ScriptSourceInputFromReader extends AbstractScriptSourceInput
{
    private final Reader reader;
    
    public ScriptSourceInputFromReader(final Reader reader) {
        this.reader = reader;
    }
    
    @Override
    public String getScriptDescription() {
        return "[injected ScriptSourceInputFromReader script]";
    }
    
    @Override
    protected Reader prepareReader() {
        return this.reader;
    }
    
    @Override
    protected void releaseReader(final Reader reader) {
    }
    
    @Override
    public boolean containsScript(final URL url) {
        return false;
    }
    
    @Override
    public String toString() {
        return "ScriptSourceInputFromReader()";
    }
}
