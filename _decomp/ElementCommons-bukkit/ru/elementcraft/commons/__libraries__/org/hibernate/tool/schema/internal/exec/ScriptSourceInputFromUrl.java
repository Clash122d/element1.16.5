// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.exec;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SchemaManagementException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class ScriptSourceInputFromUrl extends AbstractScriptSourceInput
{
    private static final Logger log;
    private final URL url;
    private final String charsetName;
    
    public ScriptSourceInputFromUrl(final URL url, final String charsetName) {
        this.url = url;
        this.charsetName = charsetName;
    }
    
    @Override
    public String getScriptDescription() {
        return this.url.toExternalForm();
    }
    
    @Override
    protected Reader prepareReader() {
        try {
            return (this.charsetName != null) ? new InputStreamReader(this.url.openStream(), this.charsetName) : new InputStreamReader(this.url.openStream());
        }
        catch (final IOException e) {
            throw new SchemaManagementException("Unable to open specified script source url [" + this.url + "] for reading (" + this.charsetName);
        }
    }
    
    @Override
    protected void releaseReader(final Reader reader) {
        try {
            reader.close();
        }
        catch (final IOException e) {
            ScriptSourceInputFromUrl.log.warn("Unable to close file reader for generation script source");
        }
    }
    
    @Override
    public boolean containsScript(final URL url) {
        return this.url.equals(url);
    }
    
    @Override
    public String toString() {
        return "ScriptSourceInputFromUrl(" + this.url.toExternalForm();
    }
    
    static {
        log = Logger.getLogger(ScriptSourceInputFromFile.class);
    }
}
