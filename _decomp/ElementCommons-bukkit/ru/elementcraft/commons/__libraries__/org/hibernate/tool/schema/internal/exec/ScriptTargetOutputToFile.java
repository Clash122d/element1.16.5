// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import java.io.Writer;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptTargetOutput;

public class ScriptTargetOutputToFile extends AbstractScriptTargetOutput implements ScriptTargetOutput
{
    private static final Logger log;
    private final File file;
    private final String charsetName;
    private final boolean append;
    private Writer writer;
    
    public ScriptTargetOutputToFile(final File file, final String charsetName, final boolean append) {
        this.file = file;
        this.charsetName = charsetName;
        this.append = append;
    }
    
    public ScriptTargetOutputToFile(final File file, final String charsetName) {
        this(file, charsetName, true);
    }
    
    @Override
    protected Writer writer() {
        if (this.writer == null) {
            throw new SchemaManagementException("Illegal state : writer null - not prepared");
        }
        return this.writer;
    }
    
    @Override
    public void prepare() {
        super.prepare();
        this.writer = toFileWriter(this.file, this.charsetName, this.append);
    }
    
    @Override
    public void release() {
        if (this.writer != null) {
            try {
                this.writer.close();
            }
            catch (final IOException e) {
                throw new SchemaManagementException("Unable to close file writer : " + e);
            }
            finally {
                this.writer = null;
            }
        }
    }
    
    static Writer toFileWriter(final File file, final String charsetName, final boolean append) {
        try {
            if (!file.exists()) {
                ScriptTargetOutputToFile.log.debug("Attempting to create non-existent script target file : " + file.getAbsolutePath());
                if (file.getParentFile() != null) {
                    file.getParentFile().mkdirs();
                }
                file.createNewFile();
            }
        }
        catch (final Exception e) {
            ScriptTargetOutputToFile.log.debug("Exception calling File#createNewFile : " + e);
        }
        try {
            OutputStreamWriter outputStreamWriter;
            if (charsetName != null) {
                final FileOutputStream out;
                outputStreamWriter = new OutputStreamWriter(out, charsetName);
                out = new FileOutputStream(file, append);
            }
            else {
                final FileOutputStream out2;
                outputStreamWriter = new OutputStreamWriter(out2);
                out2 = new FileOutputStream(file, append);
            }
            return outputStreamWriter;
        }
        catch (final IOException e2) {
            throw new SchemaManagementException("Unable to open specified script target file for writing : " + file, (Throwable)e2);
        }
    }
    
    static {
        log = CoreLogging.logger(ScriptTargetOutputToFile.class);
    }
}
