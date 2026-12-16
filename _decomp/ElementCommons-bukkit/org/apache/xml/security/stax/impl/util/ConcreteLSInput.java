// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.util;

import java.io.InputStream;
import java.io.Reader;
import org.w3c.dom.ls.LSInput;

public class ConcreteLSInput implements LSInput
{
    private Reader reader;
    private InputStream inputStream;
    private String stringData;
    private String systemId;
    private String publicId;
    private String baseURI;
    private String encoding;
    private boolean certifiedText;
    
    @Override
    public Reader getCharacterStream() {
        return this.reader;
    }
    
    @Override
    public void setCharacterStream(final Reader characterStream) {
        this.reader = characterStream;
    }
    
    @Override
    public InputStream getByteStream() {
        return this.inputStream;
    }
    
    @Override
    public void setByteStream(final InputStream byteStream) {
        this.inputStream = byteStream;
    }
    
    @Override
    public String getStringData() {
        return this.stringData;
    }
    
    @Override
    public void setStringData(final String stringData) {
        this.stringData = stringData;
    }
    
    @Override
    public String getSystemId() {
        return this.systemId;
    }
    
    @Override
    public void setSystemId(final String systemId) {
        this.systemId = systemId;
    }
    
    @Override
    public String getPublicId() {
        return this.publicId;
    }
    
    @Override
    public void setPublicId(final String publicId) {
        this.publicId = publicId;
    }
    
    @Override
    public String getBaseURI() {
        return this.baseURI;
    }
    
    @Override
    public void setBaseURI(final String baseURI) {
        this.baseURI = baseURI;
    }
    
    @Override
    public String getEncoding() {
        return this.encoding;
    }
    
    @Override
    public void setEncoding(final String encoding) {
        this.encoding = encoding;
    }
    
    @Override
    public boolean getCertifiedText() {
        return this.certifiedText;
    }
    
    @Override
    public void setCertifiedText(final boolean certifiedText) {
        this.certifiedText = certifiedText;
    }
}
