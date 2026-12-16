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

public interface CRLRefsType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("crlrefstype2a59type");
    
    List<CRLRefType> getCRLRefList();
    
    CRLRefType[] getCRLRefArray();
    
    CRLRefType getCRLRefArray(final int p0);
    
    int sizeOfCRLRefArray();
    
    void setCRLRefArray(final CRLRefType[] p0);
    
    void setCRLRefArray(final int p0, final CRLRefType p1);
    
    CRLRefType insertNewCRLRef(final int p0);
    
    CRLRefType addNewCRLRef();
    
    void removeCRLRef(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CRLRefsType newInstance() {
            return (CRLRefsType)getTypeLoader().newInstance(CRLRefsType.type, null);
        }
        
        public static CRLRefsType newInstance(final XmlOptions options) {
            return (CRLRefsType)getTypeLoader().newInstance(CRLRefsType.type, options);
        }
        
        public static CRLRefsType parse(final String xmlAsString) throws XmlException {
            return (CRLRefsType)getTypeLoader().parse(xmlAsString, CRLRefsType.type, null);
        }
        
        public static CRLRefsType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CRLRefsType)getTypeLoader().parse(xmlAsString, CRLRefsType.type, options);
        }
        
        public static CRLRefsType parse(final File file) throws XmlException, IOException {
            return (CRLRefsType)getTypeLoader().parse(file, CRLRefsType.type, null);
        }
        
        public static CRLRefsType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CRLRefsType)getTypeLoader().parse(file, CRLRefsType.type, options);
        }
        
        public static CRLRefsType parse(final URL u) throws XmlException, IOException {
            return (CRLRefsType)getTypeLoader().parse(u, CRLRefsType.type, null);
        }
        
        public static CRLRefsType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CRLRefsType)getTypeLoader().parse(u, CRLRefsType.type, options);
        }
        
        public static CRLRefsType parse(final InputStream is) throws XmlException, IOException {
            return (CRLRefsType)getTypeLoader().parse(is, CRLRefsType.type, null);
        }
        
        public static CRLRefsType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CRLRefsType)getTypeLoader().parse(is, CRLRefsType.type, options);
        }
        
        public static CRLRefsType parse(final Reader r) throws XmlException, IOException {
            return (CRLRefsType)getTypeLoader().parse(r, CRLRefsType.type, null);
        }
        
        public static CRLRefsType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CRLRefsType)getTypeLoader().parse(r, CRLRefsType.type, options);
        }
        
        public static CRLRefsType parse(final XMLStreamReader sr) throws XmlException {
            return (CRLRefsType)getTypeLoader().parse(sr, CRLRefsType.type, null);
        }
        
        public static CRLRefsType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CRLRefsType)getTypeLoader().parse(sr, CRLRefsType.type, options);
        }
        
        public static CRLRefsType parse(final Node node) throws XmlException {
            return (CRLRefsType)getTypeLoader().parse(node, CRLRefsType.type, null);
        }
        
        public static CRLRefsType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CRLRefsType)getTypeLoader().parse(node, CRLRefsType.type, options);
        }
        
        private Factory() {
        }
    }
}
