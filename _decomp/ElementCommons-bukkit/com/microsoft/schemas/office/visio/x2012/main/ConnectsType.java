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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ConnectsType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("connectstype8750type");
    
    List<ConnectType> getConnectList();
    
    ConnectType[] getConnectArray();
    
    ConnectType getConnectArray(final int p0);
    
    int sizeOfConnectArray();
    
    void setConnectArray(final ConnectType[] p0);
    
    void setConnectArray(final int p0, final ConnectType p1);
    
    ConnectType insertNewConnect(final int p0);
    
    ConnectType addNewConnect();
    
    void removeConnect(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ConnectsType newInstance() {
            return (ConnectsType)getTypeLoader().newInstance(ConnectsType.type, null);
        }
        
        public static ConnectsType newInstance(final XmlOptions options) {
            return (ConnectsType)getTypeLoader().newInstance(ConnectsType.type, options);
        }
        
        public static ConnectsType parse(final String xmlAsString) throws XmlException {
            return (ConnectsType)getTypeLoader().parse(xmlAsString, ConnectsType.type, null);
        }
        
        public static ConnectsType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ConnectsType)getTypeLoader().parse(xmlAsString, ConnectsType.type, options);
        }
        
        public static ConnectsType parse(final File file) throws XmlException, IOException {
            return (ConnectsType)getTypeLoader().parse(file, ConnectsType.type, null);
        }
        
        public static ConnectsType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ConnectsType)getTypeLoader().parse(file, ConnectsType.type, options);
        }
        
        public static ConnectsType parse(final URL u) throws XmlException, IOException {
            return (ConnectsType)getTypeLoader().parse(u, ConnectsType.type, null);
        }
        
        public static ConnectsType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ConnectsType)getTypeLoader().parse(u, ConnectsType.type, options);
        }
        
        public static ConnectsType parse(final InputStream is) throws XmlException, IOException {
            return (ConnectsType)getTypeLoader().parse(is, ConnectsType.type, null);
        }
        
        public static ConnectsType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ConnectsType)getTypeLoader().parse(is, ConnectsType.type, options);
        }
        
        public static ConnectsType parse(final Reader r) throws XmlException, IOException {
            return (ConnectsType)getTypeLoader().parse(r, ConnectsType.type, null);
        }
        
        public static ConnectsType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ConnectsType)getTypeLoader().parse(r, ConnectsType.type, options);
        }
        
        public static ConnectsType parse(final XMLStreamReader sr) throws XmlException {
            return (ConnectsType)getTypeLoader().parse(sr, ConnectsType.type, null);
        }
        
        public static ConnectsType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ConnectsType)getTypeLoader().parse(sr, ConnectsType.type, options);
        }
        
        public static ConnectsType parse(final Node node) throws XmlException {
            return (ConnectsType)getTypeLoader().parse(node, ConnectsType.type, null);
        }
        
        public static ConnectsType parse(final Node node, final XmlOptions options) throws XmlException {
            return (ConnectsType)getTypeLoader().parse(node, ConnectsType.type, options);
        }
        
        private Factory() {
        }
    }
}
