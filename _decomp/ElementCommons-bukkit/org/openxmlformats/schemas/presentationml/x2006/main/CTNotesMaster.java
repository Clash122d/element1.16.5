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
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMapping;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNotesMaster extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnotesmaster69ectype");
    
    CTCommonSlideData getCSld();
    
    void setCSld(final CTCommonSlideData p0);
    
    CTCommonSlideData addNewCSld();
    
    CTColorMapping getClrMap();
    
    void setClrMap(final CTColorMapping p0);
    
    CTColorMapping addNewClrMap();
    
    CTHeaderFooter getHf();
    
    boolean isSetHf();
    
    void setHf(final CTHeaderFooter p0);
    
    CTHeaderFooter addNewHf();
    
    void unsetHf();
    
    CTTextListStyle getNotesStyle();
    
    boolean isSetNotesStyle();
    
    void setNotesStyle(final CTTextListStyle p0);
    
    CTTextListStyle addNewNotesStyle();
    
    void unsetNotesStyle();
    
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
        
        public static CTNotesMaster newInstance() {
            return (CTNotesMaster)getTypeLoader().newInstance(CTNotesMaster.type, null);
        }
        
        public static CTNotesMaster newInstance(final XmlOptions options) {
            return (CTNotesMaster)getTypeLoader().newInstance(CTNotesMaster.type, options);
        }
        
        public static CTNotesMaster parse(final String xmlAsString) throws XmlException {
            return (CTNotesMaster)getTypeLoader().parse(xmlAsString, CTNotesMaster.type, null);
        }
        
        public static CTNotesMaster parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNotesMaster)getTypeLoader().parse(xmlAsString, CTNotesMaster.type, options);
        }
        
        public static CTNotesMaster parse(final File file) throws XmlException, IOException {
            return (CTNotesMaster)getTypeLoader().parse(file, CTNotesMaster.type, null);
        }
        
        public static CTNotesMaster parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMaster)getTypeLoader().parse(file, CTNotesMaster.type, options);
        }
        
        public static CTNotesMaster parse(final URL u) throws XmlException, IOException {
            return (CTNotesMaster)getTypeLoader().parse(u, CTNotesMaster.type, null);
        }
        
        public static CTNotesMaster parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMaster)getTypeLoader().parse(u, CTNotesMaster.type, options);
        }
        
        public static CTNotesMaster parse(final InputStream is) throws XmlException, IOException {
            return (CTNotesMaster)getTypeLoader().parse(is, CTNotesMaster.type, null);
        }
        
        public static CTNotesMaster parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMaster)getTypeLoader().parse(is, CTNotesMaster.type, options);
        }
        
        public static CTNotesMaster parse(final Reader r) throws XmlException, IOException {
            return (CTNotesMaster)getTypeLoader().parse(r, CTNotesMaster.type, null);
        }
        
        public static CTNotesMaster parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNotesMaster)getTypeLoader().parse(r, CTNotesMaster.type, options);
        }
        
        public static CTNotesMaster parse(final XMLStreamReader sr) throws XmlException {
            return (CTNotesMaster)getTypeLoader().parse(sr, CTNotesMaster.type, null);
        }
        
        public static CTNotesMaster parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNotesMaster)getTypeLoader().parse(sr, CTNotesMaster.type, options);
        }
        
        public static CTNotesMaster parse(final Node node) throws XmlException {
            return (CTNotesMaster)getTypeLoader().parse(node, CTNotesMaster.type, null);
        }
        
        public static CTNotesMaster parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNotesMaster)getTypeLoader().parse(node, CTNotesMaster.type, options);
        }
        
        private Factory() {
        }
    }
}
