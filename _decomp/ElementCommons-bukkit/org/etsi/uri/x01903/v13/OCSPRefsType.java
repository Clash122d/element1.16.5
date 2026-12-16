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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface OCSPRefsType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ocsprefstypef13ftype");
    
    List<OCSPRefType> getOCSPRefList();
    
    OCSPRefType[] getOCSPRefArray();
    
    OCSPRefType getOCSPRefArray(final int p0);
    
    int sizeOfOCSPRefArray();
    
    void setOCSPRefArray(final OCSPRefType[] p0);
    
    void setOCSPRefArray(final int p0, final OCSPRefType p1);
    
    OCSPRefType insertNewOCSPRef(final int p0);
    
    OCSPRefType addNewOCSPRef();
    
    void removeOCSPRef(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static OCSPRefsType newInstance() {
            return (OCSPRefsType)getTypeLoader().newInstance(OCSPRefsType.type, null);
        }
        
        public static OCSPRefsType newInstance(final XmlOptions options) {
            return (OCSPRefsType)getTypeLoader().newInstance(OCSPRefsType.type, options);
        }
        
        public static OCSPRefsType parse(final String xmlAsString) throws XmlException {
            return (OCSPRefsType)getTypeLoader().parse(xmlAsString, OCSPRefsType.type, null);
        }
        
        public static OCSPRefsType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (OCSPRefsType)getTypeLoader().parse(xmlAsString, OCSPRefsType.type, options);
        }
        
        public static OCSPRefsType parse(final File file) throws XmlException, IOException {
            return (OCSPRefsType)getTypeLoader().parse(file, OCSPRefsType.type, null);
        }
        
        public static OCSPRefsType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (OCSPRefsType)getTypeLoader().parse(file, OCSPRefsType.type, options);
        }
        
        public static OCSPRefsType parse(final URL u) throws XmlException, IOException {
            return (OCSPRefsType)getTypeLoader().parse(u, OCSPRefsType.type, null);
        }
        
        public static OCSPRefsType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (OCSPRefsType)getTypeLoader().parse(u, OCSPRefsType.type, options);
        }
        
        public static OCSPRefsType parse(final InputStream is) throws XmlException, IOException {
            return (OCSPRefsType)getTypeLoader().parse(is, OCSPRefsType.type, null);
        }
        
        public static OCSPRefsType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (OCSPRefsType)getTypeLoader().parse(is, OCSPRefsType.type, options);
        }
        
        public static OCSPRefsType parse(final Reader r) throws XmlException, IOException {
            return (OCSPRefsType)getTypeLoader().parse(r, OCSPRefsType.type, null);
        }
        
        public static OCSPRefsType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (OCSPRefsType)getTypeLoader().parse(r, OCSPRefsType.type, options);
        }
        
        public static OCSPRefsType parse(final XMLStreamReader sr) throws XmlException {
            return (OCSPRefsType)getTypeLoader().parse(sr, OCSPRefsType.type, null);
        }
        
        public static OCSPRefsType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (OCSPRefsType)getTypeLoader().parse(sr, OCSPRefsType.type, options);
        }
        
        public static OCSPRefsType parse(final Node node) throws XmlException {
            return (OCSPRefsType)getTypeLoader().parse(node, OCSPRefsType.type, null);
        }
        
        public static OCSPRefsType parse(final Node node, final XmlOptions options) throws XmlException {
            return (OCSPRefsType)getTypeLoader().parse(node, OCSPRefsType.type, options);
        }
        
        private Factory() {
        }
    }
}
