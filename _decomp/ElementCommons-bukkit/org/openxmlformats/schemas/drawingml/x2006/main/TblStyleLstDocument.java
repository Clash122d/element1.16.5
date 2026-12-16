// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface TblStyleLstDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("tblstylelst4997doctype");
    
    CTTableStyleList getTblStyleLst();
    
    void setTblStyleLst(final CTTableStyleList p0);
    
    CTTableStyleList addNewTblStyleLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static TblStyleLstDocument newInstance() {
            return (TblStyleLstDocument)getTypeLoader().newInstance(TblStyleLstDocument.type, null);
        }
        
        public static TblStyleLstDocument newInstance(final XmlOptions options) {
            return (TblStyleLstDocument)getTypeLoader().newInstance(TblStyleLstDocument.type, options);
        }
        
        public static TblStyleLstDocument parse(final String xmlAsString) throws XmlException {
            return (TblStyleLstDocument)getTypeLoader().parse(xmlAsString, TblStyleLstDocument.type, null);
        }
        
        public static TblStyleLstDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TblStyleLstDocument)getTypeLoader().parse(xmlAsString, TblStyleLstDocument.type, options);
        }
        
        public static TblStyleLstDocument parse(final File file) throws XmlException, IOException {
            return (TblStyleLstDocument)getTypeLoader().parse(file, TblStyleLstDocument.type, null);
        }
        
        public static TblStyleLstDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TblStyleLstDocument)getTypeLoader().parse(file, TblStyleLstDocument.type, options);
        }
        
        public static TblStyleLstDocument parse(final URL u) throws XmlException, IOException {
            return (TblStyleLstDocument)getTypeLoader().parse(u, TblStyleLstDocument.type, null);
        }
        
        public static TblStyleLstDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TblStyleLstDocument)getTypeLoader().parse(u, TblStyleLstDocument.type, options);
        }
        
        public static TblStyleLstDocument parse(final InputStream is) throws XmlException, IOException {
            return (TblStyleLstDocument)getTypeLoader().parse(is, TblStyleLstDocument.type, null);
        }
        
        public static TblStyleLstDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TblStyleLstDocument)getTypeLoader().parse(is, TblStyleLstDocument.type, options);
        }
        
        public static TblStyleLstDocument parse(final Reader r) throws XmlException, IOException {
            return (TblStyleLstDocument)getTypeLoader().parse(r, TblStyleLstDocument.type, null);
        }
        
        public static TblStyleLstDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TblStyleLstDocument)getTypeLoader().parse(r, TblStyleLstDocument.type, options);
        }
        
        public static TblStyleLstDocument parse(final XMLStreamReader sr) throws XmlException {
            return (TblStyleLstDocument)getTypeLoader().parse(sr, TblStyleLstDocument.type, null);
        }
        
        public static TblStyleLstDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TblStyleLstDocument)getTypeLoader().parse(sr, TblStyleLstDocument.type, options);
        }
        
        public static TblStyleLstDocument parse(final Node node) throws XmlException {
            return (TblStyleLstDocument)getTypeLoader().parse(node, TblStyleLstDocument.type, null);
        }
        
        public static TblStyleLstDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (TblStyleLstDocument)getTypeLoader().parse(node, TblStyleLstDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
