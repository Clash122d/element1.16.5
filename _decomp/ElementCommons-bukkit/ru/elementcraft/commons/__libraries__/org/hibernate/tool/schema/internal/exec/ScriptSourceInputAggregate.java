// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.SchemaCreatorImpl;
import java.util.Arrays;
import java.net.URL;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.io.Reader;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptSourceInput;

public class ScriptSourceInputAggregate implements ScriptSourceInput
{
    private static final CoreMessageLogger log;
    private final AbstractScriptSourceInput[] inputs;
    
    public ScriptSourceInputAggregate(final AbstractScriptSourceInput[] inputs) {
        this.inputs = inputs;
    }
    
    @Override
    public List<String> extract(final Function<Reader, List<String>> extractor) {
        final List<String>[] lists = new List[this.inputs.length];
        int size = 0;
        for (int i = 0; i < this.inputs.length; ++i) {
            final AbstractScriptSourceInput scriptSourceInput = this.inputs[i];
            if (scriptSourceInput.exists()) {
                final Reader reader = scriptSourceInput.prepareReader();
                try {
                    ScriptSourceInputAggregate.log.executingScript(scriptSourceInput.getScriptDescription());
                    lists[i] = extractor.apply(reader);
                    size += lists[i].size();
                }
                finally {
                    scriptSourceInput.releaseReader(reader);
                }
            }
        }
        final List<String> list = new ArrayList<String>(size);
        for (final List<String> strings : lists) {
            list.addAll(strings);
        }
        return list;
    }
    
    @Override
    public boolean containsScript(final URL url) {
        for (int i = 0; i < this.inputs.length; ++i) {
            if (this.inputs[i].containsScript(url)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        return "ScriptSourceInputAggregate(" + Arrays.toString(this.inputs);
    }
    
    static {
        log = CoreLogging.messageLogger(SchemaCreatorImpl.class);
    }
}
