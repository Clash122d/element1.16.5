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
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSlideMasterTextStyles extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctslidemastertextstylesb48dtype");
    
    CTTextListStyle getTitleStyle();
    
    boolean isSetTitleStyle();
    
    void setTitleStyle(final CTTextListStyle p0);
    
    CTTextListStyle addNewTitleStyle();
    
    void unsetTitleStyle();
    
    CTTextListStyle getBodyStyle();
    
    boolean isSetBodyStyle();
    
    void setBodyStyle(final CTTextListStyle p0);
    
    CTTextListStyle addNewBodyStyle();
    
    void unsetBodyStyle();
    
    CTTextListStyle getOtherStyle();
    
    boolean isSetOtherStyle();
    
    void setOtherStyle(final CTTextListStyle p0);
    
    CTTextListStyle addNewOtherStyle();
    
    void unsetOtherStyle();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSlideMasterTextStyles newInstance() {
            return (CTSlideMasterTextStyles)getTypeLoader().newInstance(CTSlideMasterTextStyles.type, null);
        }
        
        public static CTSlideMasterTextStyles newInstance(final XmlOptions options) {
            return (CTSlideMasterTextStyles)getTypeLoader().newInstance(CTSlideMasterTextStyles.type, options);
        }
        
        public static CTSlideMasterTextStyles parse(final String xmlAsString) throws XmlException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(xmlAsString, CTSlideMasterTextStyles.type, null);
        }
        
        public static CTSlideMasterTextStyles parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(xmlAsString, CTSlideMasterTextStyles.type, options);
        }
        
        public static CTSlideMasterTextStyles parse(final File file) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(file, CTSlideMasterTextStyles.type, null);
        }
        
        public static CTSlideMasterTextStyles parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(file, CTSlideMasterTextStyles.type, options);
        }
        
        public static CTSlideMasterTextStyles parse(final URL u) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(u, CTSlideMasterTextStyles.type, null);
        }
        
        public static CTSlideMasterTextStyles parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(u, CTSlideMasterTextStyles.type, options);
        }
        
        public static CTSlideMasterTextStyles parse(final InputStream is) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(is, CTSlideMasterTextStyles.type, null);
        }
        
        public static CTSlideMasterTextStyles parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(is, CTSlideMasterTextStyles.type, options);
        }
        
        public static CTSlideMasterTextStyles parse(final Reader r) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(r, CTSlideMasterTextStyles.type, null);
        }
        
        public static CTSlideMasterTextStyles parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(r, CTSlideMasterTextStyles.type, options);
        }
        
        public static CTSlideMasterTextStyles parse(final XMLStreamReader sr) throws XmlException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(sr, CTSlideMasterTextStyles.type, null);
        }
        
        public static CTSlideMasterTextStyles parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(sr, CTSlideMasterTextStyles.type, options);
        }
        
        public static CTSlideMasterTextStyles parse(final Node node) throws XmlException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(node, CTSlideMasterTextStyles.type, null);
        }
        
        public static CTSlideMasterTextStyles parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSlideMasterTextStyles)getTypeLoader().parse(node, CTSlideMasterTextStyles.type, options);
        }
        
        private Factory() {
        }
    }
}
