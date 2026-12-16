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

public interface CTRubyPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrubyprb2actype");
    
    CTRubyAlign getRubyAlign();
    
    void setRubyAlign(final CTRubyAlign p0);
    
    CTRubyAlign addNewRubyAlign();
    
    CTHpsMeasure getHps();
    
    void setHps(final CTHpsMeasure p0);
    
    CTHpsMeasure addNewHps();
    
    CTHpsMeasure getHpsRaise();
    
    void setHpsRaise(final CTHpsMeasure p0);
    
    CTHpsMeasure addNewHpsRaise();
    
    CTHpsMeasure getHpsBaseText();
    
    void setHpsBaseText(final CTHpsMeasure p0);
    
    CTHpsMeasure addNewHpsBaseText();
    
    CTLang getLid();
    
    void setLid(final CTLang p0);
    
    CTLang addNewLid();
    
    CTOnOff getDirty();
    
    boolean isSetDirty();
    
    void setDirty(final CTOnOff p0);
    
    CTOnOff addNewDirty();
    
    void unsetDirty();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRubyPr newInstance() {
            return (CTRubyPr)getTypeLoader().newInstance(CTRubyPr.type, null);
        }
        
        public static CTRubyPr newInstance(final XmlOptions options) {
            return (CTRubyPr)getTypeLoader().newInstance(CTRubyPr.type, options);
        }
        
        public static CTRubyPr parse(final String xmlAsString) throws XmlException {
            return (CTRubyPr)getTypeLoader().parse(xmlAsString, CTRubyPr.type, null);
        }
        
        public static CTRubyPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRubyPr)getTypeLoader().parse(xmlAsString, CTRubyPr.type, options);
        }
        
        public static CTRubyPr parse(final File file) throws XmlException, IOException {
            return (CTRubyPr)getTypeLoader().parse(file, CTRubyPr.type, null);
        }
        
        public static CTRubyPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRubyPr)getTypeLoader().parse(file, CTRubyPr.type, options);
        }
        
        public static CTRubyPr parse(final URL u) throws XmlException, IOException {
            return (CTRubyPr)getTypeLoader().parse(u, CTRubyPr.type, null);
        }
        
        public static CTRubyPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRubyPr)getTypeLoader().parse(u, CTRubyPr.type, options);
        }
        
        public static CTRubyPr parse(final InputStream is) throws XmlException, IOException {
            return (CTRubyPr)getTypeLoader().parse(is, CTRubyPr.type, null);
        }
        
        public static CTRubyPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRubyPr)getTypeLoader().parse(is, CTRubyPr.type, options);
        }
        
        public static CTRubyPr parse(final Reader r) throws XmlException, IOException {
            return (CTRubyPr)getTypeLoader().parse(r, CTRubyPr.type, null);
        }
        
        public static CTRubyPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRubyPr)getTypeLoader().parse(r, CTRubyPr.type, options);
        }
        
        public static CTRubyPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTRubyPr)getTypeLoader().parse(sr, CTRubyPr.type, null);
        }
        
        public static CTRubyPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRubyPr)getTypeLoader().parse(sr, CTRubyPr.type, options);
        }
        
        public static CTRubyPr parse(final Node node) throws XmlException {
            return (CTRubyPr)getTypeLoader().parse(node, CTRubyPr.type, null);
        }
        
        public static CTRubyPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRubyPr)getTypeLoader().parse(node, CTRubyPr.type, options);
        }
        
        private Factory() {
        }
    }
}
