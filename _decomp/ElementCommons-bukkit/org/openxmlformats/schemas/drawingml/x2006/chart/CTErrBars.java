// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTErrBars extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cterrbarsa201type");
    
    CTErrDir getErrDir();
    
    boolean isSetErrDir();
    
    void setErrDir(final CTErrDir p0);
    
    CTErrDir addNewErrDir();
    
    void unsetErrDir();
    
    CTErrBarType getErrBarType();
    
    void setErrBarType(final CTErrBarType p0);
    
    CTErrBarType addNewErrBarType();
    
    CTErrValType getErrValType();
    
    void setErrValType(final CTErrValType p0);
    
    CTErrValType addNewErrValType();
    
    CTBoolean getNoEndCap();
    
    boolean isSetNoEndCap();
    
    void setNoEndCap(final CTBoolean p0);
    
    CTBoolean addNewNoEndCap();
    
    void unsetNoEndCap();
    
    CTNumDataSource getPlus();
    
    boolean isSetPlus();
    
    void setPlus(final CTNumDataSource p0);
    
    CTNumDataSource addNewPlus();
    
    void unsetPlus();
    
    CTNumDataSource getMinus();
    
    boolean isSetMinus();
    
    void setMinus(final CTNumDataSource p0);
    
    CTNumDataSource addNewMinus();
    
    void unsetMinus();
    
    CTDouble getVal();
    
    boolean isSetVal();
    
    void setVal(final CTDouble p0);
    
    CTDouble addNewVal();
    
    void unsetVal();
    
    CTShapeProperties getSpPr();
    
    boolean isSetSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    void unsetSpPr();
    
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
        
        public static CTErrBars newInstance() {
            return (CTErrBars)getTypeLoader().newInstance(CTErrBars.type, null);
        }
        
        public static CTErrBars newInstance(final XmlOptions options) {
            return (CTErrBars)getTypeLoader().newInstance(CTErrBars.type, options);
        }
        
        public static CTErrBars parse(final String xmlAsString) throws XmlException {
            return (CTErrBars)getTypeLoader().parse(xmlAsString, CTErrBars.type, null);
        }
        
        public static CTErrBars parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTErrBars)getTypeLoader().parse(xmlAsString, CTErrBars.type, options);
        }
        
        public static CTErrBars parse(final File file) throws XmlException, IOException {
            return (CTErrBars)getTypeLoader().parse(file, CTErrBars.type, null);
        }
        
        public static CTErrBars parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTErrBars)getTypeLoader().parse(file, CTErrBars.type, options);
        }
        
        public static CTErrBars parse(final URL u) throws XmlException, IOException {
            return (CTErrBars)getTypeLoader().parse(u, CTErrBars.type, null);
        }
        
        public static CTErrBars parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTErrBars)getTypeLoader().parse(u, CTErrBars.type, options);
        }
        
        public static CTErrBars parse(final InputStream is) throws XmlException, IOException {
            return (CTErrBars)getTypeLoader().parse(is, CTErrBars.type, null);
        }
        
        public static CTErrBars parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTErrBars)getTypeLoader().parse(is, CTErrBars.type, options);
        }
        
        public static CTErrBars parse(final Reader r) throws XmlException, IOException {
            return (CTErrBars)getTypeLoader().parse(r, CTErrBars.type, null);
        }
        
        public static CTErrBars parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTErrBars)getTypeLoader().parse(r, CTErrBars.type, options);
        }
        
        public static CTErrBars parse(final XMLStreamReader sr) throws XmlException {
            return (CTErrBars)getTypeLoader().parse(sr, CTErrBars.type, null);
        }
        
        public static CTErrBars parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTErrBars)getTypeLoader().parse(sr, CTErrBars.type, options);
        }
        
        public static CTErrBars parse(final Node node) throws XmlException {
            return (CTErrBars)getTypeLoader().parse(node, CTErrBars.type, null);
        }
        
        public static CTErrBars parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTErrBars)getTypeLoader().parse(node, CTErrBars.type, options);
        }
        
        private Factory() {
        }
    }
}
