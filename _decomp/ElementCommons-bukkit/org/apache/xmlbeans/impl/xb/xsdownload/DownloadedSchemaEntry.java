// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdownload;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLTOOLS.TypeSystemHolder;
import org.apache.xmlbeans.XmlAnyURI;
import java.util.List;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface DownloadedSchemaEntry extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("downloadedschemaentry1c75type");
    
    String getFilename();
    
    XmlToken xgetFilename();
    
    void setFilename(final String p0);
    
    void xsetFilename(final XmlToken p0);
    
    String getSha1();
    
    XmlToken xgetSha1();
    
    void setSha1(final String p0);
    
    void xsetSha1(final XmlToken p0);
    
    List<String> getSchemaLocationList();
    
    String[] getSchemaLocationArray();
    
    String getSchemaLocationArray(final int p0);
    
    List<XmlAnyURI> xgetSchemaLocationList();
    
    XmlAnyURI[] xgetSchemaLocationArray();
    
    XmlAnyURI xgetSchemaLocationArray(final int p0);
    
    int sizeOfSchemaLocationArray();
    
    void setSchemaLocationArray(final String[] p0);
    
    void setSchemaLocationArray(final int p0, final String p1);
    
    void xsetSchemaLocationArray(final XmlAnyURI[] p0);
    
    void xsetSchemaLocationArray(final int p0, final XmlAnyURI p1);
    
    void insertSchemaLocation(final int p0, final String p1);
    
    void addSchemaLocation(final String p0);
    
    XmlAnyURI insertNewSchemaLocation(final int p0);
    
    XmlAnyURI addNewSchemaLocation();
    
    void removeSchemaLocation(final int p0);
    
    String getNamespace();
    
    XmlAnyURI xgetNamespace();
    
    boolean isSetNamespace();
    
    void setNamespace(final String p0);
    
    void xsetNamespace(final XmlAnyURI p0);
    
    void unsetNamespace();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static DownloadedSchemaEntry newInstance() {
            return (DownloadedSchemaEntry)getTypeLoader().newInstance(DownloadedSchemaEntry.type, null);
        }
        
        public static DownloadedSchemaEntry newInstance(final XmlOptions options) {
            return (DownloadedSchemaEntry)getTypeLoader().newInstance(DownloadedSchemaEntry.type, options);
        }
        
        public static DownloadedSchemaEntry parse(final String xmlAsString) throws XmlException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(xmlAsString, DownloadedSchemaEntry.type, null);
        }
        
        public static DownloadedSchemaEntry parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(xmlAsString, DownloadedSchemaEntry.type, options);
        }
        
        public static DownloadedSchemaEntry parse(final File file) throws XmlException, IOException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(file, DownloadedSchemaEntry.type, null);
        }
        
        public static DownloadedSchemaEntry parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(file, DownloadedSchemaEntry.type, options);
        }
        
        public static DownloadedSchemaEntry parse(final URL u) throws XmlException, IOException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(u, DownloadedSchemaEntry.type, null);
        }
        
        public static DownloadedSchemaEntry parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(u, DownloadedSchemaEntry.type, options);
        }
        
        public static DownloadedSchemaEntry parse(final InputStream is) throws XmlException, IOException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(is, DownloadedSchemaEntry.type, null);
        }
        
        public static DownloadedSchemaEntry parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(is, DownloadedSchemaEntry.type, options);
        }
        
        public static DownloadedSchemaEntry parse(final Reader r) throws XmlException, IOException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(r, DownloadedSchemaEntry.type, null);
        }
        
        public static DownloadedSchemaEntry parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(r, DownloadedSchemaEntry.type, options);
        }
        
        public static DownloadedSchemaEntry parse(final XMLStreamReader sr) throws XmlException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(sr, DownloadedSchemaEntry.type, null);
        }
        
        public static DownloadedSchemaEntry parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(sr, DownloadedSchemaEntry.type, options);
        }
        
        public static DownloadedSchemaEntry parse(final Node node) throws XmlException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(node, DownloadedSchemaEntry.type, null);
        }
        
        public static DownloadedSchemaEntry parse(final Node node, final XmlOptions options) throws XmlException {
            return (DownloadedSchemaEntry)getTypeLoader().parse(node, DownloadedSchemaEntry.type, options);
        }
        
        private Factory() {
        }
    }
}
