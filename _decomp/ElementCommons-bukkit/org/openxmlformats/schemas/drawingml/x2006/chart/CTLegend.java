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
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLegend extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlegenda54ftype");
    
    CTLegendPos getLegendPos();
    
    boolean isSetLegendPos();
    
    void setLegendPos(final CTLegendPos p0);
    
    CTLegendPos addNewLegendPos();
    
    void unsetLegendPos();
    
    List<CTLegendEntry> getLegendEntryList();
    
    CTLegendEntry[] getLegendEntryArray();
    
    CTLegendEntry getLegendEntryArray(final int p0);
    
    int sizeOfLegendEntryArray();
    
    void setLegendEntryArray(final CTLegendEntry[] p0);
    
    void setLegendEntryArray(final int p0, final CTLegendEntry p1);
    
    CTLegendEntry insertNewLegendEntry(final int p0);
    
    CTLegendEntry addNewLegendEntry();
    
    void removeLegendEntry(final int p0);
    
    CTLayout getLayout();
    
    boolean isSetLayout();
    
    void setLayout(final CTLayout p0);
    
    CTLayout addNewLayout();
    
    void unsetLayout();
    
    CTBoolean getOverlay();
    
    boolean isSetOverlay();
    
    void setOverlay(final CTBoolean p0);
    
    CTBoolean addNewOverlay();
    
    void unsetOverlay();
    
    CTShapeProperties getSpPr();
    
    boolean isSetSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    void unsetSpPr();
    
    CTTextBody getTxPr();
    
    boolean isSetTxPr();
    
    void setTxPr(final CTTextBody p0);
    
    CTTextBody addNewTxPr();
    
    void unsetTxPr();
    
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
        
        public static CTLegend newInstance() {
            return (CTLegend)getTypeLoader().newInstance(CTLegend.type, null);
        }
        
        public static CTLegend newInstance(final XmlOptions options) {
            return (CTLegend)getTypeLoader().newInstance(CTLegend.type, options);
        }
        
        public static CTLegend parse(final String xmlAsString) throws XmlException {
            return (CTLegend)getTypeLoader().parse(xmlAsString, CTLegend.type, null);
        }
        
        public static CTLegend parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLegend)getTypeLoader().parse(xmlAsString, CTLegend.type, options);
        }
        
        public static CTLegend parse(final File file) throws XmlException, IOException {
            return (CTLegend)getTypeLoader().parse(file, CTLegend.type, null);
        }
        
        public static CTLegend parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLegend)getTypeLoader().parse(file, CTLegend.type, options);
        }
        
        public static CTLegend parse(final URL u) throws XmlException, IOException {
            return (CTLegend)getTypeLoader().parse(u, CTLegend.type, null);
        }
        
        public static CTLegend parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLegend)getTypeLoader().parse(u, CTLegend.type, options);
        }
        
        public static CTLegend parse(final InputStream is) throws XmlException, IOException {
            return (CTLegend)getTypeLoader().parse(is, CTLegend.type, null);
        }
        
        public static CTLegend parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLegend)getTypeLoader().parse(is, CTLegend.type, options);
        }
        
        public static CTLegend parse(final Reader r) throws XmlException, IOException {
            return (CTLegend)getTypeLoader().parse(r, CTLegend.type, null);
        }
        
        public static CTLegend parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLegend)getTypeLoader().parse(r, CTLegend.type, options);
        }
        
        public static CTLegend parse(final XMLStreamReader sr) throws XmlException {
            return (CTLegend)getTypeLoader().parse(sr, CTLegend.type, null);
        }
        
        public static CTLegend parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLegend)getTypeLoader().parse(sr, CTLegend.type, options);
        }
        
        public static CTLegend parse(final Node node) throws XmlException {
            return (CTLegend)getTypeLoader().parse(node, CTLegend.type, null);
        }
        
        public static CTLegend parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLegend)getTypeLoader().parse(node, CTLegend.type, options);
        }
        
        private Factory() {
        }
    }
}
