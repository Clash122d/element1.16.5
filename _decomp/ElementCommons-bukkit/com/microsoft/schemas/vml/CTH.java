// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalseBlank;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTH extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cth4cbctype");
    
    String getPosition();
    
    XmlString xgetPosition();
    
    boolean isSetPosition();
    
    void setPosition(final String p0);
    
    void xsetPosition(final XmlString p0);
    
    void unsetPosition();
    
    String getPolar();
    
    XmlString xgetPolar();
    
    boolean isSetPolar();
    
    void setPolar(final String p0);
    
    void xsetPolar(final XmlString p0);
    
    void unsetPolar();
    
    String getMap();
    
    XmlString xgetMap();
    
    boolean isSetMap();
    
    void setMap(final String p0);
    
    void xsetMap(final XmlString p0);
    
    void unsetMap();
    
    STTrueFalse.Enum getInvx();
    
    STTrueFalse xgetInvx();
    
    boolean isSetInvx();
    
    void setInvx(final STTrueFalse.Enum p0);
    
    void xsetInvx(final STTrueFalse p0);
    
    void unsetInvx();
    
    STTrueFalse.Enum getInvy();
    
    STTrueFalse xgetInvy();
    
    boolean isSetInvy();
    
    void setInvy(final STTrueFalse.Enum p0);
    
    void xsetInvy(final STTrueFalse p0);
    
    void unsetInvy();
    
    STTrueFalseBlank.Enum getSwitch();
    
    STTrueFalseBlank xgetSwitch();
    
    boolean isSetSwitch();
    
    void setSwitch(final STTrueFalseBlank.Enum p0);
    
    void xsetSwitch(final STTrueFalseBlank p0);
    
    void unsetSwitch();
    
    String getXrange();
    
    XmlString xgetXrange();
    
    boolean isSetXrange();
    
    void setXrange(final String p0);
    
    void xsetXrange(final XmlString p0);
    
    void unsetXrange();
    
    String getYrange();
    
    XmlString xgetYrange();
    
    boolean isSetYrange();
    
    void setYrange(final String p0);
    
    void xsetYrange(final XmlString p0);
    
    void unsetYrange();
    
    String getRadiusrange();
    
    XmlString xgetRadiusrange();
    
    boolean isSetRadiusrange();
    
    void setRadiusrange(final String p0);
    
    void xsetRadiusrange(final XmlString p0);
    
    void unsetRadiusrange();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTH newInstance() {
            return (CTH)getTypeLoader().newInstance(CTH.type, null);
        }
        
        public static CTH newInstance(final XmlOptions options) {
            return (CTH)getTypeLoader().newInstance(CTH.type, options);
        }
        
        public static CTH parse(final String xmlAsString) throws XmlException {
            return (CTH)getTypeLoader().parse(xmlAsString, CTH.type, null);
        }
        
        public static CTH parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTH)getTypeLoader().parse(xmlAsString, CTH.type, options);
        }
        
        public static CTH parse(final File file) throws XmlException, IOException {
            return (CTH)getTypeLoader().parse(file, CTH.type, null);
        }
        
        public static CTH parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTH)getTypeLoader().parse(file, CTH.type, options);
        }
        
        public static CTH parse(final URL u) throws XmlException, IOException {
            return (CTH)getTypeLoader().parse(u, CTH.type, null);
        }
        
        public static CTH parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTH)getTypeLoader().parse(u, CTH.type, options);
        }
        
        public static CTH parse(final InputStream is) throws XmlException, IOException {
            return (CTH)getTypeLoader().parse(is, CTH.type, null);
        }
        
        public static CTH parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTH)getTypeLoader().parse(is, CTH.type, options);
        }
        
        public static CTH parse(final Reader r) throws XmlException, IOException {
            return (CTH)getTypeLoader().parse(r, CTH.type, null);
        }
        
        public static CTH parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTH)getTypeLoader().parse(r, CTH.type, options);
        }
        
        public static CTH parse(final XMLStreamReader sr) throws XmlException {
            return (CTH)getTypeLoader().parse(sr, CTH.type, null);
        }
        
        public static CTH parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTH)getTypeLoader().parse(sr, CTH.type, options);
        }
        
        public static CTH parse(final Node node) throws XmlException {
            return (CTH)getTypeLoader().parse(node, CTH.type, null);
        }
        
        public static CTH parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTH)getTypeLoader().parse(node, CTH.type, options);
        }
        
        private Factory() {
        }
    }
}
