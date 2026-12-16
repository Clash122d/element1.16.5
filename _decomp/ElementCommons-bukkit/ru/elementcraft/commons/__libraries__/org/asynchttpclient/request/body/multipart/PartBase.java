// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart;

import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Param;
import java.util.List;
import java.nio.charset.Charset;

public abstract class PartBase implements Part
{
    private final String name;
    private final String contentType;
    private final Charset charset;
    private final String transferEncoding;
    private final String contentId;
    private String dispositionType;
    private List<Param> customHeaders;
    
    public PartBase(final String name, final String contentType, final Charset charset, final String contentId, final String transferEncoding) {
        this.name = name;
        this.contentType = contentType;
        this.charset = charset;
        this.contentId = contentId;
        this.transferEncoding = transferEncoding;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String getContentType() {
        return this.contentType;
    }
    
    @Override
    public Charset getCharset() {
        return this.charset;
    }
    
    @Override
    public String getTransferEncoding() {
        return this.transferEncoding;
    }
    
    @Override
    public String getContentId() {
        return this.contentId;
    }
    
    @Override
    public String getDispositionType() {
        return this.dispositionType;
    }
    
    public void setDispositionType(final String dispositionType) {
        this.dispositionType = dispositionType;
    }
    
    @Override
    public List<Param> getCustomHeaders() {
        return this.customHeaders;
    }
    
    public void setCustomHeaders(final List<Param> customHeaders) {
        this.customHeaders = customHeaders;
    }
    
    public void addCustomHeader(final String name, final String value) {
        if (this.customHeaders == null) {
            this.customHeaders = new ArrayList<Param>(2);
        }
        this.customHeaders.add(new Param(name, value));
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " name=" + this.getName() + " contentType=" + this.getContentType() + " charset=" + this.getCharset() + " transferEncoding=" + this.getTransferEncoding() + " contentId=" + this.getContentId() + " dispositionType=" + this.getDispositionType();
    }
}
