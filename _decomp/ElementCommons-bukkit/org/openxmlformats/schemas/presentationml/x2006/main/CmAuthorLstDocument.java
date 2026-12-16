// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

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
import org.apache.xmlbeans.XmlObject;

public interface CmAuthorLstDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cmauthorlst86abdoctype");
    
    CTCommentAuthorList getCmAuthorLst();
    
    void setCmAuthorLst(final CTCommentAuthorList p0);
    
    CTCommentAuthorList addNewCmAuthorLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CmAuthorLstDocument newInstance() {
            return (CmAuthorLstDocument)getTypeLoader().newInstance(CmAuthorLstDocument.type, null);
        }
        
        public static CmAuthorLstDocument newInstance(final XmlOptions options) {
            return (CmAuthorLstDocument)getTypeLoader().newInstance(CmAuthorLstDocument.type, options);
        }
        
        public static CmAuthorLstDocument parse(final String xmlAsString) throws XmlException {
            return (CmAuthorLstDocument)getTypeLoader().parse(xmlAsString, CmAuthorLstDocument.type, null);
        }
        
        public static CmAuthorLstDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CmAuthorLstDocument)getTypeLoader().parse(xmlAsString, CmAuthorLstDocument.type, options);
        }
        
        public static CmAuthorLstDocument parse(final File file) throws XmlException, IOException {
            return (CmAuthorLstDocument)getTypeLoader().parse(file, CmAuthorLstDocument.type, null);
        }
        
        public static CmAuthorLstDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CmAuthorLstDocument)getTypeLoader().parse(file, CmAuthorLstDocument.type, options);
        }
        
        public static CmAuthorLstDocument parse(final URL u) throws XmlException, IOException {
            return (CmAuthorLstDocument)getTypeLoader().parse(u, CmAuthorLstDocument.type, null);
        }
        
        public static CmAuthorLstDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CmAuthorLstDocument)getTypeLoader().parse(u, CmAuthorLstDocument.type, options);
        }
        
        public static CmAuthorLstDocument parse(final InputStream is) throws XmlException, IOException {
            return (CmAuthorLstDocument)getTypeLoader().parse(is, CmAuthorLstDocument.type, null);
        }
        
        public static CmAuthorLstDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CmAuthorLstDocument)getTypeLoader().parse(is, CmAuthorLstDocument.type, options);
        }
        
        public static CmAuthorLstDocument parse(final Reader r) throws XmlException, IOException {
            return (CmAuthorLstDocument)getTypeLoader().parse(r, CmAuthorLstDocument.type, null);
        }
        
        public static CmAuthorLstDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CmAuthorLstDocument)getTypeLoader().parse(r, CmAuthorLstDocument.type, options);
        }
        
        public static CmAuthorLstDocument parse(final XMLStreamReader sr) throws XmlException {
            return (CmAuthorLstDocument)getTypeLoader().parse(sr, CmAuthorLstDocument.type, null);
        }
        
        public static CmAuthorLstDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CmAuthorLstDocument)getTypeLoader().parse(sr, CmAuthorLstDocument.type, options);
        }
        
        public static CmAuthorLstDocument parse(final Node node) throws XmlException {
            return (CmAuthorLstDocument)getTypeLoader().parse(node, CmAuthorLstDocument.type, null);
        }
        
        public static CmAuthorLstDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (CmAuthorLstDocument)getTypeLoader().parse(node, CmAuthorLstDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
