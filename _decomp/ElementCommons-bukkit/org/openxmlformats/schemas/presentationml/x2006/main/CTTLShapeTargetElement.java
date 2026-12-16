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
import org.openxmlformats.schemas.drawingml.x2006.main.STDrawingElementId;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAnimationElementChoice;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTLShapeTargetElement extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttlshapetargetelement2763type");
    
    CTEmpty getBg();
    
    boolean isSetBg();
    
    void setBg(final CTEmpty p0);
    
    CTEmpty addNewBg();
    
    void unsetBg();
    
    CTTLSubShapeId getSubSp();
    
    boolean isSetSubSp();
    
    void setSubSp(final CTTLSubShapeId p0);
    
    CTTLSubShapeId addNewSubSp();
    
    void unsetSubSp();
    
    CTTLOleChartTargetElement getOleChartEl();
    
    boolean isSetOleChartEl();
    
    void setOleChartEl(final CTTLOleChartTargetElement p0);
    
    CTTLOleChartTargetElement addNewOleChartEl();
    
    void unsetOleChartEl();
    
    CTTLTextTargetElement getTxEl();
    
    boolean isSetTxEl();
    
    void setTxEl(final CTTLTextTargetElement p0);
    
    CTTLTextTargetElement addNewTxEl();
    
    void unsetTxEl();
    
    CTAnimationElementChoice getGraphicEl();
    
    boolean isSetGraphicEl();
    
    void setGraphicEl(final CTAnimationElementChoice p0);
    
    CTAnimationElementChoice addNewGraphicEl();
    
    void unsetGraphicEl();
    
    long getSpid();
    
    STDrawingElementId xgetSpid();
    
    void setSpid(final long p0);
    
    void xsetSpid(final STDrawingElementId p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTLShapeTargetElement newInstance() {
            return (CTTLShapeTargetElement)getTypeLoader().newInstance(CTTLShapeTargetElement.type, null);
        }
        
        public static CTTLShapeTargetElement newInstance(final XmlOptions options) {
            return (CTTLShapeTargetElement)getTypeLoader().newInstance(CTTLShapeTargetElement.type, options);
        }
        
        public static CTTLShapeTargetElement parse(final String xmlAsString) throws XmlException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(xmlAsString, CTTLShapeTargetElement.type, null);
        }
        
        public static CTTLShapeTargetElement parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(xmlAsString, CTTLShapeTargetElement.type, options);
        }
        
        public static CTTLShapeTargetElement parse(final File file) throws XmlException, IOException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(file, CTTLShapeTargetElement.type, null);
        }
        
        public static CTTLShapeTargetElement parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(file, CTTLShapeTargetElement.type, options);
        }
        
        public static CTTLShapeTargetElement parse(final URL u) throws XmlException, IOException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(u, CTTLShapeTargetElement.type, null);
        }
        
        public static CTTLShapeTargetElement parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(u, CTTLShapeTargetElement.type, options);
        }
        
        public static CTTLShapeTargetElement parse(final InputStream is) throws XmlException, IOException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(is, CTTLShapeTargetElement.type, null);
        }
        
        public static CTTLShapeTargetElement parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(is, CTTLShapeTargetElement.type, options);
        }
        
        public static CTTLShapeTargetElement parse(final Reader r) throws XmlException, IOException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(r, CTTLShapeTargetElement.type, null);
        }
        
        public static CTTLShapeTargetElement parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(r, CTTLShapeTargetElement.type, options);
        }
        
        public static CTTLShapeTargetElement parse(final XMLStreamReader sr) throws XmlException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(sr, CTTLShapeTargetElement.type, null);
        }
        
        public static CTTLShapeTargetElement parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(sr, CTTLShapeTargetElement.type, options);
        }
        
        public static CTTLShapeTargetElement parse(final Node node) throws XmlException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(node, CTTLShapeTargetElement.type, null);
        }
        
        public static CTTLShapeTargetElement parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTLShapeTargetElement)getTypeLoader().parse(node, CTTLShapeTargetElement.type, options);
        }
        
        private Factory() {
        }
    }
}
