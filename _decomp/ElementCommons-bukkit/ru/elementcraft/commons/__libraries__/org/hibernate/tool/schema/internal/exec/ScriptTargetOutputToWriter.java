// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptTargetOutput;

public class ScriptTargetOutputToWriter extends AbstractScriptTargetOutput implements ScriptTargetOutput
{
    private final Writer writer;
    
    public ScriptTargetOutputToWriter(final Writer writer) {
        if (writer == null) {
            throw new SchemaManagementException("Writer cannot be null");
        }
        this.writer = writer;
    }
    
    @Override
    protected Writer writer() {
        return this.writer;
    }
}
