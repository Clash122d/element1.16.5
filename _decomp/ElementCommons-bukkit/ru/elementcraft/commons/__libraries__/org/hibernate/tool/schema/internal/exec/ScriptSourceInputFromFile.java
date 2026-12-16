// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.io.Reader;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class ScriptSourceInputFromFile extends AbstractScriptSourceInput
{
    private static final Logger log;
    private final File file;
    private final String charsetName;
    
    public ScriptSourceInputFromFile(final File file, final String charsetName) {
        this.file = file;
        this.charsetName = charsetName;
    }
    
    @Override
    public String getScriptDescription() {
        return this.file.getAbsolutePath();
    }
    
    @Override
    protected Reader prepareReader() {
        return toReader(this.file, this.charsetName);
    }
    
    private static Reader toReader(final File file, final String charsetName) {
        if (!file.exists()) {
            ScriptSourceInputFromFile.log.warnf("Specified schema generation script file [%s] did not exist for reading", file);
            return new Reader() {
                @Override
                public int read(final char[] cbuf, final int off, final int len) throws IOException {
                    return -1;
                }
                
                @Override
                public void close() throws IOException {
                }
            };
        }
        try {
            InputStreamReader inputStreamReader;
            if (charsetName != null) {
                final FileInputStream in;
                inputStreamReader = new InputStreamReader(in, charsetName);
                in = new FileInputStream(file);
            }
            else {
                final FileInputStream in2;
                inputStreamReader = new InputStreamReader(in2);
                in2 = new FileInputStream(file);
            }
            return inputStreamReader;
        }
        catch (final IOException e) {
            throw new SchemaManagementException("Unable to open specified script target file [" + file + "] for reading", (Throwable)e);
        }
    }
    
    @Override
    protected void releaseReader(final Reader reader) {
        try {
            reader.close();
        }
        catch (final IOException e) {
            ScriptSourceInputFromFile.log.warn("Unable to close file reader for generation script source");
        }
    }
    
    @Override
    public boolean containsScript(final URL url) {
        return this.file.getAbsolutePath().equals(url.getPath());
    }
    
    @Override
    public String toString() {
        return "ScriptSourceInputFromFile(" + this.file.getAbsolutePath();
    }
    
    static {
        log = Logger.getLogger(ScriptSourceInputFromFile.class);
    }
}
