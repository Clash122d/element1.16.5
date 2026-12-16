// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTXmlCellPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctxmlcellprf1datype");
    
    CTXmlPr getXmlPr();
    
    void setXmlPr(final CTXmlPr p0);
    
    CTXmlPr addNewXmlPr();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getId();
    
    XmlUnsignedInt xgetId();
    
    void setId(final long p0);
    
    void xsetId(final XmlUnsignedInt p0);
    
    String getUniqueName();
    
    STXstring xgetUniqueName();
    
    boolean isSetUniqueName();
    
    void setUniqueName(final String p0);
    
    void xsetUniqueName(final STXstring p0);
    
    void unsetUniqueName();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTXmlCellPr newInstance() {
            return (CTXmlCellPr)getTypeLoader().newInstance(CTXmlCellPr.type, null);
        }
        
        public static CTXmlCellPr newInstance(final XmlOptions options) {
            return (CTXmlCellPr)getTypeLoader().newInstance(CTXmlCellPr.type, options);
        }
        
        public static CTXmlCellPr parse(final String xmlAsString) throws XmlException {
            return (CTXmlCellPr)getTypeLoader().parse(xmlAsString, CTXmlCellPr.type, null);
        }
        
        public static CTXmlCellPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTXmlCellPr)getTypeLoader().parse(xmlAsString, CTXmlCellPr.type, options);
        }
        
        public static CTXmlCellPr parse(final File file) throws XmlException, IOException {
            return (CTXmlCellPr)getTypeLoader().parse(file, CTXmlCellPr.type, null);
        }
        
        public static CTXmlCellPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlCellPr)getTypeLoader().parse(file, CTXmlCellPr.type, options);
        }
        
        public static CTXmlCellPr parse(final URL u) throws XmlException, IOException {
            return (CTXmlCellPr)getTypeLoader().parse(u, CTXmlCellPr.type, null);
        }
        
        public static CTXmlCellPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlCellPr)getTypeLoader().parse(u, CTXmlCellPr.type, options);
        }
        
        public static CTXmlCellPr parse(final InputStream is) throws XmlException, IOException {
            return (CTXmlCellPr)getTypeLoader().parse(is, CTXmlCellPr.type, null);
        }
        
        public static CTXmlCellPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlCellPr)getTypeLoader().parse(is, CTXmlCellPr.type, options);
        }
        
        public static CTXmlCellPr parse(final Reader r) throws XmlException, IOException {
            return (CTXmlCellPr)getTypeLoader().parse(r, CTXmlCellPr.type, null);
        }
        
        public static CTXmlCellPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTXmlCellPr)getTypeLoader().parse(r, CTXmlCellPr.type, options);
        }
        
        public static CTXmlCellPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTXmlCellPr)getTypeLoader().parse(sr, CTXmlCellPr.type, null);
        }
        
        public static CTXmlCellPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTXmlCellPr)getTypeLoader().parse(sr, CTXmlCellPr.type, options);
        }
        
        public static CTXmlCellPr parse(final Node node) throws XmlException {
            return (CTXmlCellPr)getTypeLoader().parse(node, CTXmlCellPr.type, null);
        }
        
        public static CTXmlCellPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTXmlCellPr)getTypeLoader().parse(node, CTXmlCellPr.type, options);
        }
        
        private Factory() {
        }
    }
}
