// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.net.URL;
import java.io.Reader;

public class ScriptSourceInputNonExistentImpl extends AbstractScriptSourceInput
{
    public static final ScriptSourceInputNonExistentImpl INSTANCE;
    
    @Override
    public String getScriptDescription() {
        return "[injected ScriptSourceInputNonExistentImpl script]";
    }
    
    @Override
    protected Reader prepareReader() {
        return null;
    }
    
    @Override
    protected void releaseReader(final Reader reader) {
    }
    
    @Override
    public boolean containsScript(final URL url) {
        return false;
    }
    
    @Override
    public List<String> extract(final Function<Reader, List<String>> extractor) {
        return Collections.emptyList();
    }
    
    @Override
    public boolean exists() {
        return false;
    }
    
    static {
        INSTANCE = new ScriptSourceInputNonExistentImpl();
    }
}
