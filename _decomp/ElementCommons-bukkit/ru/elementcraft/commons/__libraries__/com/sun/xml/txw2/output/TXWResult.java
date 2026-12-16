// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.output;

import ru.elementcraft.commons.__libraries__.com.sun.xml.txw2.TypedXmlWriter;
import javax.xml.transform.Result;

public class TXWResult implements Result
{
    private String systemId;
    private TypedXmlWriter writer;
    
    public TXWResult(final TypedXmlWriter writer) {
        this.writer = writer;
    }
    
    public TypedXmlWriter getWriter() {
        return this.writer;
    }
    
    public void setWriter(final TypedXmlWriter writer) {
        this.writer = writer;
    }
    
    @Override
    public String getSystemId() {
        return this.systemId;
    }
    
    @Override
    public void setSystemId(final String systemId) {
        this.systemId = systemId;
    }
}
