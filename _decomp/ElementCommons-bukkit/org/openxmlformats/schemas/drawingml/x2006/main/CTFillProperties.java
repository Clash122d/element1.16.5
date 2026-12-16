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

public interface CTFillProperties extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctfillproperties2371type");
    
    CTNoFillProperties getNoFill();
    
    boolean isSetNoFill();
    
    void setNoFill(final CTNoFillProperties p0);
    
    CTNoFillProperties addNewNoFill();
    
    void unsetNoFill();
    
    CTSolidColorFillProperties getSolidFill();
    
    boolean isSetSolidFill();
    
    void setSolidFill(final CTSolidColorFillProperties p0);
    
    CTSolidColorFillProperties addNewSolidFill();
    
    void unsetSolidFill();
    
    CTGradientFillProperties getGradFill();
    
    boolean isSetGradFill();
    
    void setGradFill(final CTGradientFillProperties p0);
    
    CTGradientFillProperties addNewGradFill();
    
    void unsetGradFill();
    
    CTBlipFillProperties getBlipFill();
    
    boolean isSetBlipFill();
    
    void setBlipFill(final CTBlipFillProperties p0);
    
    CTBlipFillProperties addNewBlipFill();
    
    void unsetBlipFill();
    
    CTPatternFillProperties getPattFill();
    
    boolean isSetPattFill();
    
    void setPattFill(final CTPatternFillProperties p0);
    
    CTPatternFillProperties addNewPattFill();
    
    void unsetPattFill();
    
    CTGroupFillProperties getGrpFill();
    
    boolean isSetGrpFill();
    
    void setGrpFill(final CTGroupFillProperties p0);
    
    CTGroupFillProperties addNewGrpFill();
    
    void unsetGrpFill();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTFillProperties newInstance() {
            return (CTFillProperties)getTypeLoader().newInstance(CTFillProperties.type, null);
        }
        
        public static CTFillProperties newInstance(final XmlOptions options) {
            return (CTFillProperties)getTypeLoader().newInstance(CTFillProperties.type, options);
        }
        
        public static CTFillProperties parse(final String xmlAsString) throws XmlException {
            return (CTFillProperties)getTypeLoader().parse(xmlAsString, CTFillProperties.type, null);
        }
        
        public static CTFillProperties parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTFillProperties)getTypeLoader().parse(xmlAsString, CTFillProperties.type, options);
        }
        
        public static CTFillProperties parse(final File file) throws XmlException, IOException {
            return (CTFillProperties)getTypeLoader().parse(file, CTFillProperties.type, null);
        }
        
        public static CTFillProperties parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTFillProperties)getTypeLoader().parse(file, CTFillProperties.type, options);
        }
        
        public static CTFillProperties parse(final URL u) throws XmlException, IOException {
            return (CTFillProperties)getTypeLoader().parse(u, CTFillProperties.type, null);
        }
        
        public static CTFillProperties parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTFillProperties)getTypeLoader().parse(u, CTFillProperties.type, options);
        }
        
        public static CTFillProperties parse(final InputStream is) throws XmlException, IOException {
            return (CTFillProperties)getTypeLoader().parse(is, CTFillProperties.type, null);
        }
        
        public static CTFillProperties parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTFillProperties)getTypeLoader().parse(is, CTFillProperties.type, options);
        }
        
        public static CTFillProperties parse(final Reader r) throws XmlException, IOException {
            return (CTFillProperties)getTypeLoader().parse(r, CTFillProperties.type, null);
        }
        
        public static CTFillProperties parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTFillProperties)getTypeLoader().parse(r, CTFillProperties.type, options);
        }
        
        public static CTFillProperties parse(final XMLStreamReader sr) throws XmlException {
            return (CTFillProperties)getTypeLoader().parse(sr, CTFillProperties.type, null);
        }
        
        public static CTFillProperties parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTFillProperties)getTypeLoader().parse(sr, CTFillProperties.type, options);
        }
        
        public static CTFillProperties parse(final Node node) throws XmlException {
            return (CTFillProperties)getTypeLoader().parse(node, CTFillProperties.type, null);
        }
        
        public static CTFillProperties parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTFillProperties)getTypeLoader().parse(node, CTFillProperties.type, options);
        }
        
        private Factory() {
        }
    }
}
