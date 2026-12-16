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

public interface CTAlphaModulateFixedEffect extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctalphamodulatefixedeffect9769type");
    
    Object getAmt();
    
    STPositivePercentage xgetAmt();
    
    boolean isSetAmt();
    
    void setAmt(final Object p0);
    
    void xsetAmt(final STPositivePercentage p0);
    
    void unsetAmt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAlphaModulateFixedEffect newInstance() {
            return (CTAlphaModulateFixedEffect)getTypeLoader().newInstance(CTAlphaModulateFixedEffect.type, null);
        }
        
        public static CTAlphaModulateFixedEffect newInstance(final XmlOptions options) {
            return (CTAlphaModulateFixedEffect)getTypeLoader().newInstance(CTAlphaModulateFixedEffect.type, options);
        }
        
        public static CTAlphaModulateFixedEffect parse(final String xmlAsString) throws XmlException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(xmlAsString, CTAlphaModulateFixedEffect.type, null);
        }
        
        public static CTAlphaModulateFixedEffect parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(xmlAsString, CTAlphaModulateFixedEffect.type, options);
        }
        
        public static CTAlphaModulateFixedEffect parse(final File file) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(file, CTAlphaModulateFixedEffect.type, null);
        }
        
        public static CTAlphaModulateFixedEffect parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(file, CTAlphaModulateFixedEffect.type, options);
        }
        
        public static CTAlphaModulateFixedEffect parse(final URL u) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(u, CTAlphaModulateFixedEffect.type, null);
        }
        
        public static CTAlphaModulateFixedEffect parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(u, CTAlphaModulateFixedEffect.type, options);
        }
        
        public static CTAlphaModulateFixedEffect parse(final InputStream is) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(is, CTAlphaModulateFixedEffect.type, null);
        }
        
        public static CTAlphaModulateFixedEffect parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(is, CTAlphaModulateFixedEffect.type, options);
        }
        
        public static CTAlphaModulateFixedEffect parse(final Reader r) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(r, CTAlphaModulateFixedEffect.type, null);
        }
        
        public static CTAlphaModulateFixedEffect parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(r, CTAlphaModulateFixedEffect.type, options);
        }
        
        public static CTAlphaModulateFixedEffect parse(final XMLStreamReader sr) throws XmlException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(sr, CTAlphaModulateFixedEffect.type, null);
        }
        
        public static CTAlphaModulateFixedEffect parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(sr, CTAlphaModulateFixedEffect.type, options);
        }
        
        public static CTAlphaModulateFixedEffect parse(final Node node) throws XmlException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(node, CTAlphaModulateFixedEffect.type, null);
        }
        
        public static CTAlphaModulateFixedEffect parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAlphaModulateFixedEffect)getTypeLoader().parse(node, CTAlphaModulateFixedEffect.type, options);
        }
        
        private Factory() {
        }
    }
}
