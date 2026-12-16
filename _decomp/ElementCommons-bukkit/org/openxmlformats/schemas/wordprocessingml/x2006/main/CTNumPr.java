// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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

public interface CTNumPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnumpr16aatype");
    
    CTDecimalNumber getIlvl();
    
    boolean isSetIlvl();
    
    void setIlvl(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewIlvl();
    
    void unsetIlvl();
    
    CTDecimalNumber getNumId();
    
    boolean isSetNumId();
    
    void setNumId(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewNumId();
    
    void unsetNumId();
    
    CTTrackChangeNumbering getNumberingChange();
    
    boolean isSetNumberingChange();
    
    void setNumberingChange(final CTTrackChangeNumbering p0);
    
    CTTrackChangeNumbering addNewNumberingChange();
    
    void unsetNumberingChange();
    
    CTTrackChange getIns();
    
    boolean isSetIns();
    
    void setIns(final CTTrackChange p0);
    
    CTTrackChange addNewIns();
    
    void unsetIns();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNumPr newInstance() {
            return (CTNumPr)getTypeLoader().newInstance(CTNumPr.type, null);
        }
        
        public static CTNumPr newInstance(final XmlOptions options) {
            return (CTNumPr)getTypeLoader().newInstance(CTNumPr.type, options);
        }
        
        public static CTNumPr parse(final String xmlAsString) throws XmlException {
            return (CTNumPr)getTypeLoader().parse(xmlAsString, CTNumPr.type, null);
        }
        
        public static CTNumPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNumPr)getTypeLoader().parse(xmlAsString, CTNumPr.type, options);
        }
        
        public static CTNumPr parse(final File file) throws XmlException, IOException {
            return (CTNumPr)getTypeLoader().parse(file, CTNumPr.type, null);
        }
        
        public static CTNumPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNumPr)getTypeLoader().parse(file, CTNumPr.type, options);
        }
        
        public static CTNumPr parse(final URL u) throws XmlException, IOException {
            return (CTNumPr)getTypeLoader().parse(u, CTNumPr.type, null);
        }
        
        public static CTNumPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNumPr)getTypeLoader().parse(u, CTNumPr.type, options);
        }
        
        public static CTNumPr parse(final InputStream is) throws XmlException, IOException {
            return (CTNumPr)getTypeLoader().parse(is, CTNumPr.type, null);
        }
        
        public static CTNumPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNumPr)getTypeLoader().parse(is, CTNumPr.type, options);
        }
        
        public static CTNumPr parse(final Reader r) throws XmlException, IOException {
            return (CTNumPr)getTypeLoader().parse(r, CTNumPr.type, null);
        }
        
        public static CTNumPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNumPr)getTypeLoader().parse(r, CTNumPr.type, options);
        }
        
        public static CTNumPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTNumPr)getTypeLoader().parse(sr, CTNumPr.type, null);
        }
        
        public static CTNumPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNumPr)getTypeLoader().parse(sr, CTNumPr.type, options);
        }
        
        public static CTNumPr parse(final Node node) throws XmlException {
            return (CTNumPr)getTypeLoader().parse(node, CTNumPr.type, null);
        }
        
        public static CTNumPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNumPr)getTypeLoader().parse(node, CTNumPr.type, options);
        }
        
        private Factory() {
        }
    }
}
