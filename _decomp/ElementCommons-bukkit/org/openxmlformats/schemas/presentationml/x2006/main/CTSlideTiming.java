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

public interface CTSlideTiming extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslidetiming4214type");
    
    CTTimeNodeList getTnLst();
    
    boolean isSetTnLst();
    
    void setTnLst(final CTTimeNodeList p0);
    
    CTTimeNodeList addNewTnLst();
    
    void unsetTnLst();
    
    CTBuildList getBldLst();
    
    boolean isSetBldLst();
    
    void setBldLst(final CTBuildList p0);
    
    CTBuildList addNewBldLst();
    
    void unsetBldLst();
    
    CTExtensionListModify getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionListModify p0);
    
    CTExtensionListModify addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlideTiming newInstance() {
            return (CTSlideTiming)getTypeLoader().newInstance(CTSlideTiming.type, null);
        }
        
        public static CTSlideTiming newInstance(final XmlOptions options) {
            return (CTSlideTiming)getTypeLoader().newInstance(CTSlideTiming.type, options);
        }
        
        public static CTSlideTiming parse(final String xmlAsString) throws XmlException {
            return (CTSlideTiming)getTypeLoader().parse(xmlAsString, CTSlideTiming.type, null);
        }
        
        public static CTSlideTiming parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlideTiming)getTypeLoader().parse(xmlAsString, CTSlideTiming.type, options);
        }
        
        public static CTSlideTiming parse(final File file) throws XmlException, IOException {
            return (CTSlideTiming)getTypeLoader().parse(file, CTSlideTiming.type, null);
        }
        
        public static CTSlideTiming parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideTiming)getTypeLoader().parse(file, CTSlideTiming.type, options);
        }
        
        public static CTSlideTiming parse(final URL u) throws XmlException, IOException {
            return (CTSlideTiming)getTypeLoader().parse(u, CTSlideTiming.type, null);
        }
        
        public static CTSlideTiming parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideTiming)getTypeLoader().parse(u, CTSlideTiming.type, options);
        }
        
        public static CTSlideTiming parse(final InputStream is) throws XmlException, IOException {
            return (CTSlideTiming)getTypeLoader().parse(is, CTSlideTiming.type, null);
        }
        
        public static CTSlideTiming parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideTiming)getTypeLoader().parse(is, CTSlideTiming.type, options);
        }
        
        public static CTSlideTiming parse(final Reader r) throws XmlException, IOException {
            return (CTSlideTiming)getTypeLoader().parse(r, CTSlideTiming.type, null);
        }
        
        public static CTSlideTiming parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideTiming)getTypeLoader().parse(r, CTSlideTiming.type, options);
        }
        
        public static CTSlideTiming parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlideTiming)getTypeLoader().parse(sr, CTSlideTiming.type, null);
        }
        
        public static CTSlideTiming parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlideTiming)getTypeLoader().parse(sr, CTSlideTiming.type, options);
        }
        
        public static CTSlideTiming parse(final Node node) throws XmlException {
            return (CTSlideTiming)getTypeLoader().parse(node, CTSlideTiming.type, null);
        }
        
        public static CTSlideTiming parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlideTiming)getTypeLoader().parse(node, CTSlideTiming.type, options);
        }
        
        private Factory() {
        }
    }
}
