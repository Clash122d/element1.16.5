// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.build.AllowSysOut;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import java.io.Writer;

public class ScriptTargetOutputToStdout extends AbstractScriptTargetOutput
{
    private Writer writer;
    
    @Override
    protected Writer writer() {
        if (this.writer == null) {
            throw new SchemaManagementException("Illegal state : writer null - not prepared");
        }
        return this.writer;
    }
    
    @AllowSysOut
    @Override
    public void prepare() {
        super.prepare();
        this.writer = new OutputStreamWriter(System.out);
    }
    
    @Override
    public void accept(final String command) {
        super.accept(command);
    }
    
    @Override
    public void release() {
        if (this.writer != null) {
            try {
                this.writer.close();
            }
            catch (final IOException e) {
                throw new SchemaManagementException("Unable to close file writer : " + e.toString());
            }
            finally {
                this.writer = null;
            }
        }
    }
}
