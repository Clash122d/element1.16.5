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

public interface CmLstDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cmlst3880doctype");
    
    CTCommentList getCmLst();
    
    void setCmLst(final CTCommentList p0);
    
    CTCommentList addNewCmLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CmLstDocument newInstance() {
            return (CmLstDocument)getTypeLoader().newInstance(CmLstDocument.type, null);
        }
        
        public static CmLstDocument newInstance(final XmlOptions options) {
            return (CmLstDocument)getTypeLoader().newInstance(CmLstDocument.type, options);
        }
        
        public static CmLstDocument parse(final String xmlAsString) throws XmlException {
            return (CmLstDocument)getTypeLoader().parse(xmlAsString, CmLstDocument.type, null);
        }
        
        public static CmLstDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CmLstDocument)getTypeLoader().parse(xmlAsString, CmLstDocument.type, options);
        }
        
        public static CmLstDocument parse(final File file) throws XmlException, IOException {
            return (CmLstDocument)getTypeLoader().parse(file, CmLstDocument.type, null);
        }
        
        public static CmLstDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CmLstDocument)getTypeLoader().parse(file, CmLstDocument.type, options);
        }
        
        public static CmLstDocument parse(final URL u) throws XmlException, IOException {
            return (CmLstDocument)getTypeLoader().parse(u, CmLstDocument.type, null);
        }
        
        public static CmLstDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CmLstDocument)getTypeLoader().parse(u, CmLstDocument.type, options);
        }
        
        public static CmLstDocument parse(final InputStream is) throws XmlException, IOException {
            return (CmLstDocument)getTypeLoader().parse(is, CmLstDocument.type, null);
        }
        
        public static CmLstDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CmLstDocument)getTypeLoader().parse(is, CmLstDocument.type, options);
        }
        
        public static CmLstDocument parse(final Reader r) throws XmlException, IOException {
            return (CmLstDocument)getTypeLoader().parse(r, CmLstDocument.type, null);
        }
        
        public static CmLstDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CmLstDocument)getTypeLoader().parse(r, CmLstDocument.type, options);
        }
        
        public static CmLstDocument parse(final XMLStreamReader sr) throws XmlException {
            return (CmLstDocument)getTypeLoader().parse(sr, CmLstDocument.type, null);
        }
        
        public static CmLstDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CmLstDocument)getTypeLoader().parse(sr, CmLstDocument.type, options);
        }
        
        public static CmLstDocument parse(final Node node) throws XmlException {
            return (CmLstDocument)getTypeLoader().parse(node, CmLstDocument.type, null);
        }
        
        public static CmLstDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (CmLstDocument)getTypeLoader().parse(node, CmLstDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
