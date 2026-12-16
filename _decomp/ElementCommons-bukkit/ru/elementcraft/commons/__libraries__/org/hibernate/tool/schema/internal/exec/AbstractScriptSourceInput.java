// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import java.util.List;
import java.util.function.Function;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptSourceInput;

public abstract class AbstractScriptSourceInput implements ScriptSourceInput
{
    protected abstract Reader prepareReader();
    
    protected abstract void releaseReader(final Reader p0);
    
    @Override
    public List<String> extract(final Function<Reader, List<String>> extractor) {
        final Reader inputReader = this.prepareReader();
        try {
            return extractor.apply(inputReader);
        }
        finally {
            this.releaseReader(inputReader);
        }
    }
}
