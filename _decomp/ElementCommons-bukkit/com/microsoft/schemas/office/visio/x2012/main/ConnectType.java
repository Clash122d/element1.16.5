// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ConnectType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("connecttypeea41type");
    
    long getFromSheet();
    
    XmlUnsignedInt xgetFromSheet();
    
    void setFromSheet(final long p0);
    
    void xsetFromSheet(final XmlUnsignedInt p0);
    
    String getFromCell();
    
    XmlString xgetFromCell();
    
    boolean isSetFromCell();
    
    void setFromCell(final String p0);
    
    void xsetFromCell(final XmlString p0);
    
    void unsetFromCell();
    
    int getFromPart();
    
    XmlInt xgetFromPart();
    
    boolean isSetFromPart();
    
    void setFromPart(final int p0);
    
    void xsetFromPart(final XmlInt p0);
    
    void unsetFromPart();
    
    long getToSheet();
    
    XmlUnsignedInt xgetToSheet();
    
    void setToSheet(final long p0);
    
    void xsetToSheet(final XmlUnsignedInt p0);
    
    String getToCell();
    
    XmlString xgetToCell();
    
    boolean isSetToCell();
    
    void setToCell(final String p0);
    
    void xsetToCell(final XmlString p0);
    
    void unsetToCell();
    
    int getToPart();
    
    XmlInt xgetToPart();
    
    boolean isSetToPart();
    
    void setToPart(final int p0);
    
    void xsetToPart(final XmlInt p0);
    
    void unsetToPart();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ConnectType newInstance() {
            return (ConnectType)getTypeLoader().newInstance(ConnectType.type, null);
        }
        
        public static ConnectType newInstance(final XmlOptions options) {
            return (ConnectType)getTypeLoader().newInstance(ConnectType.type, options);
        }
        
        public static ConnectType parse(final String xmlAsString) throws XmlException {
            return (ConnectType)getTypeLoader().parse(xmlAsString, ConnectType.type, null);
        }
        
        public static ConnectType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ConnectType)getTypeLoader().parse(xmlAsString, ConnectType.type, options);
        }
        
        public static ConnectType parse(final File file) throws XmlException, IOException {
            return (ConnectType)getTypeLoader().parse(file, ConnectType.type, null);
        }
        
        public static ConnectType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ConnectType)getTypeLoader().parse(file, ConnectType.type, options);
        }
        
        public static ConnectType parse(final URL u) throws XmlException, IOException {
            return (ConnectType)getTypeLoader().parse(u, ConnectType.type, null);
        }
        
        public static ConnectType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ConnectType)getTypeLoader().parse(u, ConnectType.type, options);
        }
        
        public static ConnectType parse(final InputStream is) throws XmlException, IOException {
            return (ConnectType)getTypeLoader().parse(is, ConnectType.type, null);
        }
        
        public static ConnectType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ConnectType)getTypeLoader().parse(is, ConnectType.type, options);
        }
        
        public static ConnectType parse(final Reader r) throws XmlException, IOException {
            return (ConnectType)getTypeLoader().parse(r, ConnectType.type, null);
        }
        
        public static ConnectType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ConnectType)getTypeLoader().parse(r, ConnectType.type, options);
        }
        
        public static ConnectType parse(final XMLStreamReader sr) throws XmlException {
            return (ConnectType)getTypeLoader().parse(sr, ConnectType.type, null);
        }
        
        public static ConnectType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ConnectType)getTypeLoader().parse(sr, ConnectType.type, options);
        }
        
        public static ConnectType parse(final Node node) throws XmlException {
            return (ConnectType)getTypeLoader().parse(node, ConnectType.type, null);
        }
        
        public static ConnectType parse(final Node node, final XmlOptions options) throws XmlException {
            return (ConnectType)getTypeLoader().parse(node, ConnectType.type, options);
        }
        
        private Factory() {
        }
    }
}
