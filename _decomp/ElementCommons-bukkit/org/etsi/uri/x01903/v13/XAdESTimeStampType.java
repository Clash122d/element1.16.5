// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13;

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
import org.apache.xmlbeans.SchemaType;

public interface XAdESTimeStampType extends GenericTimeStampType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("xadestimestamptypeaedbtype");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static XAdESTimeStampType newInstance() {
            return (XAdESTimeStampType)getTypeLoader().newInstance(XAdESTimeStampType.type, null);
        }
        
        public static XAdESTimeStampType newInstance(final XmlOptions options) {
            return (XAdESTimeStampType)getTypeLoader().newInstance(XAdESTimeStampType.type, options);
        }
        
        public static XAdESTimeStampType parse(final String xmlAsString) throws XmlException {
            return (XAdESTimeStampType)getTypeLoader().parse(xmlAsString, XAdESTimeStampType.type, null);
        }
        
        public static XAdESTimeStampType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (XAdESTimeStampType)getTypeLoader().parse(xmlAsString, XAdESTimeStampType.type, options);
        }
        
        public static XAdESTimeStampType parse(final File file) throws XmlException, IOException {
            return (XAdESTimeStampType)getTypeLoader().parse(file, XAdESTimeStampType.type, null);
        }
        
        public static XAdESTimeStampType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (XAdESTimeStampType)getTypeLoader().parse(file, XAdESTimeStampType.type, options);
        }
        
        public static XAdESTimeStampType parse(final URL u) throws XmlException, IOException {
            return (XAdESTimeStampType)getTypeLoader().parse(u, XAdESTimeStampType.type, null);
        }
        
        public static XAdESTimeStampType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (XAdESTimeStampType)getTypeLoader().parse(u, XAdESTimeStampType.type, options);
        }
        
        public static XAdESTimeStampType parse(final InputStream is) throws XmlException, IOException {
            return (XAdESTimeStampType)getTypeLoader().parse(is, XAdESTimeStampType.type, null);
        }
        
        public static XAdESTimeStampType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (XAdESTimeStampType)getTypeLoader().parse(is, XAdESTimeStampType.type, options);
        }
        
        public static XAdESTimeStampType parse(final Reader r) throws XmlException, IOException {
            return (XAdESTimeStampType)getTypeLoader().parse(r, XAdESTimeStampType.type, null);
        }
        
        public static XAdESTimeStampType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (XAdESTimeStampType)getTypeLoader().parse(r, XAdESTimeStampType.type, options);
        }
        
        public static XAdESTimeStampType parse(final XMLStreamReader sr) throws XmlException {
            return (XAdESTimeStampType)getTypeLoader().parse(sr, XAdESTimeStampType.type, null);
        }
        
        public static XAdESTimeStampType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (XAdESTimeStampType)getTypeLoader().parse(sr, XAdESTimeStampType.type, options);
        }
        
        public static XAdESTimeStampType parse(final Node node) throws XmlException {
            return (XAdESTimeStampType)getTypeLoader().parse(node, XAdESTimeStampType.type, null);
        }
        
        public static XAdESTimeStampType parse(final Node node, final XmlOptions options) throws XmlException {
            return (XAdESTimeStampType)getTypeLoader().parse(node, XAdESTimeStampType.type, options);
        }
        
        private Factory() {
        }
    }
}
