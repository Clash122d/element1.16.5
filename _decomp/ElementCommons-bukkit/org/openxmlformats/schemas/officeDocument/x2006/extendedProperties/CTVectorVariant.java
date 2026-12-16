// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties;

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
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTVector;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTVectorVariant extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctvectorvariant9d75type");
    
    CTVector getVector();
    
    void setVector(final CTVector p0);
    
    CTVector addNewVector();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTVectorVariant newInstance() {
            return (CTVectorVariant)getTypeLoader().newInstance(CTVectorVariant.type, null);
        }
        
        public static CTVectorVariant newInstance(final XmlOptions options) {
            return (CTVectorVariant)getTypeLoader().newInstance(CTVectorVariant.type, options);
        }
        
        public static CTVectorVariant parse(final String xmlAsString) throws XmlException {
            return (CTVectorVariant)getTypeLoader().parse(xmlAsString, CTVectorVariant.type, null);
        }
        
        public static CTVectorVariant parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTVectorVariant)getTypeLoader().parse(xmlAsString, CTVectorVariant.type, options);
        }
        
        public static CTVectorVariant parse(final File file) throws XmlException, IOException {
            return (CTVectorVariant)getTypeLoader().parse(file, CTVectorVariant.type, null);
        }
        
        public static CTVectorVariant parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTVectorVariant)getTypeLoader().parse(file, CTVectorVariant.type, options);
        }
        
        public static CTVectorVariant parse(final URL u) throws XmlException, IOException {
            return (CTVectorVariant)getTypeLoader().parse(u, CTVectorVariant.type, null);
        }
        
        public static CTVectorVariant parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTVectorVariant)getTypeLoader().parse(u, CTVectorVariant.type, options);
        }
        
        public static CTVectorVariant parse(final InputStream is) throws XmlException, IOException {
            return (CTVectorVariant)getTypeLoader().parse(is, CTVectorVariant.type, null);
        }
        
        public static CTVectorVariant parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTVectorVariant)getTypeLoader().parse(is, CTVectorVariant.type, options);
        }
        
        public static CTVectorVariant parse(final Reader r) throws XmlException, IOException {
            return (CTVectorVariant)getTypeLoader().parse(r, CTVectorVariant.type, null);
        }
        
        public static CTVectorVariant parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTVectorVariant)getTypeLoader().parse(r, CTVectorVariant.type, options);
        }
        
        public static CTVectorVariant parse(final XMLStreamReader sr) throws XmlException {
            return (CTVectorVariant)getTypeLoader().parse(sr, CTVectorVariant.type, null);
        }
        
        public static CTVectorVariant parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTVectorVariant)getTypeLoader().parse(sr, CTVectorVariant.type, options);
        }
        
        public static CTVectorVariant parse(final Node node) throws XmlException {
            return (CTVectorVariant)getTypeLoader().parse(node, CTVectorVariant.type, null);
        }
        
        public static CTVectorVariant parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTVectorVariant)getTypeLoader().parse(node, CTVectorVariant.type, options);
        }
        
        private Factory() {
        }
    }
}
