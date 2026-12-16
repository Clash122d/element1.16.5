// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.net.URISyntaxException;
import java.io.File;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import java.io.Writer;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.ScriptTargetOutput;

public class ScriptTargetOutputToUrl extends AbstractScriptTargetOutput implements ScriptTargetOutput
{
    private static final Logger log;
    private final URL url;
    private final String charsetName;
    private final boolean append;
    private Writer writer;
    
    public ScriptTargetOutputToUrl(final URL url, final String charsetName, final boolean append) {
        this.url = url;
        this.charsetName = charsetName;
        this.append = append;
    }
    
    public ScriptTargetOutputToUrl(final URL url, final String charsetName) {
        this(url, charsetName, true);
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
        this.writer = toWriter(this.url, this.charsetName, this.append);
    }
    
    @Override
    public void release() {
        try {
            this.writer().close();
        }
        catch (final IOException e) {
            throw new SchemaManagementException("Unable to close file writer : " + e);
        }
    }
    
    private static Writer toWriter(final URL url, final String charsetName, final boolean append) {
        ScriptTargetOutputToUrl.log.debug("Attempting to resolve writer for URL : " + url);
        try {
            return ScriptTargetOutputToFile.toFileWriter(new File(url.toURI()), charsetName, append);
        }
        catch (final URISyntaxException e) {
            throw new SchemaManagementException(String.format("Could not convert specified URL[%s] to a File reference", url), e);
        }
    }
    
    static {
        log = CoreLogging.logger(ScriptTargetOutputToUrl.class);
    }
}
