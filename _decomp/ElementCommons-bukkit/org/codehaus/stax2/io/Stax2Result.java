// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.io;

import java.io.OutputStream;
import java.io.IOException;
import java.io.Writer;
import javax.xml.transform.Result;

public abstract class Stax2Result implements Result
{
    protected String mSystemId;
    protected String mPublicId;
    protected String mEncoding;
    
    protected Stax2Result() {
    }
    
    @Override
    public String getSystemId() {
        return this.mSystemId;
    }
    
    @Override
    public void setSystemId(final String id) {
        this.mSystemId = id;
    }
    
    public String getPublicId() {
        return this.mPublicId;
    }
    
    public void setPublicId(final String id) {
        this.mPublicId = id;
    }
    
    public String getEncoding() {
        return this.mEncoding;
    }
    
    public void setEncoding(final String enc) {
        this.mEncoding = enc;
    }
    
    public abstract Writer constructWriter() throws IOException;
    
    public abstract OutputStream constructOutputStream() throws IOException;
}
