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
import com.microsoft.schemas.office.office.STConnectType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPath extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpath5963type");
    
    String getId();
    
    XmlString xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlString p0);
    
    void unsetId();
    
    String getV();
    
    XmlString xgetV();
    
    boolean isSetV();
    
    void setV(final String p0);
    
    void xsetV(final XmlString p0);
    
    void unsetV();
    
    String getLimo();
    
    XmlString xgetLimo();
    
    boolean isSetLimo();
    
    void setLimo(final String p0);
    
    void xsetLimo(final XmlString p0);
    
    void unsetLimo();
    
    String getTextboxrect();
    
    XmlString xgetTextboxrect();
    
    boolean isSetTextboxrect();
    
    void setTextboxrect(final String p0);
    
    void xsetTextboxrect(final XmlString p0);
    
    void unsetTextboxrect();
    
    STTrueFalse.Enum getFillok();
    
    STTrueFalse xgetFillok();
    
    boolean isSetFillok();
    
    void setFillok(final STTrueFalse.Enum p0);
    
    void xsetFillok(final STTrueFalse p0);
    
    void unsetFillok();
    
    STTrueFalse.Enum getStrokeok();
    
    STTrueFalse xgetStrokeok();
    
    boolean isSetStrokeok();
    
    void setStrokeok(final STTrueFalse.Enum p0);
    
    void xsetStrokeok(final STTrueFalse p0);
    
    void unsetStrokeok();
    
    STTrueFalse.Enum getShadowok();
    
    STTrueFalse xgetShadowok();
    
    boolean isSetShadowok();
    
    void setShadowok(final STTrueFalse.Enum p0);
    
    void xsetShadowok(final STTrueFalse p0);
    
    void unsetShadowok();
    
    STTrueFalse.Enum getArrowok();
    
    STTrueFalse xgetArrowok();
    
    boolean isSetArrowok();
    
    void setArrowok(final STTrueFalse.Enum p0);
    
    void xsetArrowok(final STTrueFalse p0);
    
    void unsetArrowok();
    
    STTrueFalse.Enum getGradientshapeok();
    
    STTrueFalse xgetGradientshapeok();
    
    boolean isSetGradientshapeok();
    
    void setGradientshapeok(final STTrueFalse.Enum p0);
    
    void xsetGradientshapeok(final STTrueFalse p0);
    
    void unsetGradientshapeok();
    
    STTrueFalse.Enum getTextpathok();
    
    STTrueFalse xgetTextpathok();
    
    boolean isSetTextpathok();
    
    void setTextpathok(final STTrueFalse.Enum p0);
    
    void xsetTextpathok(final STTrueFalse p0);
    
    void unsetTextpathok();
    
    STTrueFalse.Enum getInsetpenok();
    
    STTrueFalse xgetInsetpenok();
    
    boolean isSetInsetpenok();
    
    void setInsetpenok(final STTrueFalse.Enum p0);
    
    void xsetInsetpenok(final STTrueFalse p0);
    
    void unsetInsetpenok();
    
    STConnectType.Enum getConnecttype();
    
    STConnectType xgetConnecttype();
    
    boolean isSetConnecttype();
    
    void setConnecttype(final STConnectType.Enum p0);
    
    void xsetConnecttype(final STConnectType p0);
    
    void unsetConnecttype();
    
    String getConnectlocs();
    
    XmlString xgetConnectlocs();
    
    boolean isSetConnectlocs();
    
    void setConnectlocs(final String p0);
    
    void xsetConnectlocs(final XmlString p0);
    
    void unsetConnectlocs();
    
    String getConnectangles();
    
    XmlString xgetConnectangles();
    
    boolean isSetConnectangles();
    
    void setConnectangles(final String p0);
    
    void xsetConnectangles(final XmlString p0);
    
    void unsetConnectangles();
    
    STTrueFalse.Enum getExtrusionok();
    
    STTrueFalse xgetExtrusionok();
    
    boolean isSetExtrusionok();
    
    void setExtrusionok(final STTrueFalse.Enum p0);
    
    void xsetExtrusionok(final STTrueFalse p0);
    
    void unsetExtrusionok();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPath newInstance() {
            return (CTPath)getTypeLoader().newInstance(CTPath.type, null);
        }
        
        public static CTPath newInstance(final XmlOptions options) {
            return (CTPath)getTypeLoader().newInstance(CTPath.type, options);
        }
        
        public static CTPath parse(final String xmlAsString) throws XmlException {
            return (CTPath)getTypeLoader().parse(xmlAsString, CTPath.type, null);
        }
        
        public static CTPath parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPath)getTypeLoader().parse(xmlAsString, CTPath.type, options);
        }
        
        public static CTPath parse(final File file) throws XmlException, IOException {
            return (CTPath)getTypeLoader().parse(file, CTPath.type, null);
        }
        
        public static CTPath parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPath)getTypeLoader().parse(file, CTPath.type, options);
        }
        
        public static CTPath parse(final URL u) throws XmlException, IOException {
            return (CTPath)getTypeLoader().parse(u, CTPath.type, null);
        }
        
        public static CTPath parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPath)getTypeLoader().parse(u, CTPath.type, options);
        }
        
        public static CTPath parse(final InputStream is) throws XmlException, IOException {
            return (CTPath)getTypeLoader().parse(is, CTPath.type, null);
        }
        
        public static CTPath parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPath)getTypeLoader().parse(is, CTPath.type, options);
        }
        
        public static CTPath parse(final Reader r) throws XmlException, IOException {
            return (CTPath)getTypeLoader().parse(r, CTPath.type, null);
        }
        
        public static CTPath parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPath)getTypeLoader().parse(r, CTPath.type, options);
        }
        
        public static CTPath parse(final XMLStreamReader sr) throws XmlException {
            return (CTPath)getTypeLoader().parse(sr, CTPath.type, null);
        }
        
        public static CTPath parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPath)getTypeLoader().parse(sr, CTPath.type, options);
        }
        
        public static CTPath parse(final Node node) throws XmlException {
            return (CTPath)getTypeLoader().parse(node, CTPath.type, null);
        }
        
        public static CTPath parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPath)getTypeLoader().parse(node, CTPath.type, options);
        }
        
        private Factory() {
        }
    }
}
