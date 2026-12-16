// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.TreeMap;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.util.Map;
import org.apache.xml.security.stax.ext.DocumentContext;

public class DocumentContextImpl implements DocumentContext, Cloneable
{
    private String encoding;
    private String baseURI;
    private final Map<Integer, XMLSecurityConstants.ContentType> contentTypeMap;
    private final Map<Object, Integer> processorToIndexMap;
    
    public DocumentContextImpl() {
        this.contentTypeMap = new TreeMap<Integer, XMLSecurityConstants.ContentType>();
        this.processorToIndexMap = new HashMap<Object, Integer>();
    }
    
    @Override
    public String getEncoding() {
        return this.encoding;
    }
    
    public void setEncoding(final String encoding) {
        this.encoding = encoding;
    }
    
    @Override
    public String getBaseURI() {
        return this.baseURI;
    }
    
    public void setBaseURI(final String baseURI) {
        this.baseURI = baseURI;
    }
    
    @Override
    public synchronized void setIsInEncryptedContent(final int index, final Object key) {
        this.contentTypeMap.put(index, XMLSecurityConstants.ContentType.ENCRYPTION);
        this.processorToIndexMap.put(key, index);
    }
    
    @Override
    public synchronized void unsetIsInEncryptedContent(final Object key) {
        final Integer index = this.processorToIndexMap.remove(key);
        this.contentTypeMap.remove(index);
    }
    
    @Override
    public boolean isInEncryptedContent() {
        return this.contentTypeMap.containsValue(XMLSecurityConstants.ContentType.ENCRYPTION);
    }
    
    @Override
    public synchronized void setIsInSignedContent(final int index, final Object key) {
        this.contentTypeMap.put(index, XMLSecurityConstants.ContentType.SIGNATURE);
        this.processorToIndexMap.put(key, index);
    }
    
    @Override
    public synchronized void unsetIsInSignedContent(final Object key) {
        final Integer index = this.processorToIndexMap.remove(key);
        this.contentTypeMap.remove(index);
    }
    
    @Override
    public boolean isInSignedContent() {
        return this.contentTypeMap.containsValue(XMLSecurityConstants.ContentType.SIGNATURE);
    }
    
    @Override
    public List<XMLSecurityConstants.ContentType> getProtectionOrder() {
        return new ArrayList<XMLSecurityConstants.ContentType>(this.contentTypeMap.values());
    }
    
    @Override
    public Map<Integer, XMLSecurityConstants.ContentType> getContentTypeMap() {
        return Collections.unmodifiableMap((Map<? extends Integer, ? extends XMLSecurityConstants.ContentType>)this.contentTypeMap);
    }
    
    protected void setContentTypeMap(final Map<Integer, XMLSecurityConstants.ContentType> contentTypeMap) {
        this.contentTypeMap.putAll(contentTypeMap);
    }
    
    public DocumentContextImpl clone() throws CloneNotSupportedException {
        final DocumentContextImpl documentContext = (DocumentContextImpl)super.clone();
        documentContext.setEncoding(this.encoding);
        documentContext.setBaseURI(this.baseURI);
        documentContext.setContentTypeMap(this.getContentTypeMap());
        return documentContext;
    }
}
