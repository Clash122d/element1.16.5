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

public interface CTVectorLpstr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctvectorlpstr9b1dtype");
    
    CTVector getVector();
    
    void setVector(final CTVector p0);
    
    CTVector addNewVector();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTVectorLpstr newInstance() {
            return (CTVectorLpstr)getTypeLoader().newInstance(CTVectorLpstr.type, null);
        }
        
        public static CTVectorLpstr newInstance(final XmlOptions options) {
            return (CTVectorLpstr)getTypeLoader().newInstance(CTVectorLpstr.type, options);
        }
        
        public static CTVectorLpstr parse(final String xmlAsString) throws XmlException {
            return (CTVectorLpstr)getTypeLoader().parse(xmlAsString, CTVectorLpstr.type, null);
        }
        
        public static CTVectorLpstr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTVectorLpstr)getTypeLoader().parse(xmlAsString, CTVectorLpstr.type, options);
        }
        
        public static CTVectorLpstr parse(final File file) throws XmlException, IOException {
            return (CTVectorLpstr)getTypeLoader().parse(file, CTVectorLpstr.type, null);
        }
        
        public static CTVectorLpstr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTVectorLpstr)getTypeLoader().parse(file, CTVectorLpstr.type, options);
        }
        
        public static CTVectorLpstr parse(final URL u) throws XmlException, IOException {
            return (CTVectorLpstr)getTypeLoader().parse(u, CTVectorLpstr.type, null);
        }
        
        public static CTVectorLpstr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTVectorLpstr)getTypeLoader().parse(u, CTVectorLpstr.type, options);
        }
        
        public static CTVectorLpstr parse(final InputStream is) throws XmlException, IOException {
            return (CTVectorLpstr)getTypeLoader().parse(is, CTVectorLpstr.type, null);
        }
        
        public static CTVectorLpstr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTVectorLpstr)getTypeLoader().parse(is, CTVectorLpstr.type, options);
        }
        
        public static CTVectorLpstr parse(final Reader r) throws XmlException, IOException {
            return (CTVectorLpstr)getTypeLoader().parse(r, CTVectorLpstr.type, null);
        }
        
        public static CTVectorLpstr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTVectorLpstr)getTypeLoader().parse(r, CTVectorLpstr.type, options);
        }
        
        public static CTVectorLpstr parse(final XMLStreamReader sr) throws XmlException {
            return (CTVectorLpstr)getTypeLoader().parse(sr, CTVectorLpstr.type, null);
        }
        
        public static CTVectorLpstr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTVectorLpstr)getTypeLoader().parse(sr, CTVectorLpstr.type, options);
        }
        
        public static CTVectorLpstr parse(final Node node) throws XmlException {
            return (CTVectorLpstr)getTypeLoader().parse(node, CTVectorLpstr.type, null);
        }
        
        public static CTVectorLpstr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTVectorLpstr)getTypeLoader().parse(node, CTVectorLpstr.type, options);
        }
        
        private Factory() {
        }
    }
}
