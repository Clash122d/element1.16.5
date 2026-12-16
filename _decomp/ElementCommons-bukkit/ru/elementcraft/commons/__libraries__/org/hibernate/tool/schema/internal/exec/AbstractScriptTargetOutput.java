// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.CommandAcceptanceException;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptTargetOutput;

public abstract class AbstractScriptTargetOutput implements ScriptTargetOutput
{
    protected abstract Writer writer();
    
    @Override
    public void prepare() {
    }
    
    @Override
    public void accept(final String command) {
        try {
            this.writer().write(command);
            this.writer().write(System.lineSeparator());
            this.writer().flush();
        }
        catch (final IOException e) {
            throw new CommandAcceptanceException("Could not write \"" + command + "\" to target script file", (Throwable)e);
        }
    }
    
    @Override
    public void release() {
    }
}
