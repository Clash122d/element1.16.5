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
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDLbls extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdlblsb585type");
    
    List<CTDLbl> getDLblList();
    
    CTDLbl[] getDLblArray();
    
    CTDLbl getDLblArray(final int p0);
    
    int sizeOfDLblArray();
    
    void setDLblArray(final CTDLbl[] p0);
    
    void setDLblArray(final int p0, final CTDLbl p1);
    
    CTDLbl insertNewDLbl(final int p0);
    
    CTDLbl addNewDLbl();
    
    void removeDLbl(final int p0);
    
    CTBoolean getDelete();
    
    boolean isSetDelete();
    
    void setDelete(final CTBoolean p0);
    
    CTBoolean addNewDelete();
    
    void unsetDelete();
    
    CTNumFmt getNumFmt();
    
    boolean isSetNumFmt();
    
    void setNumFmt(final CTNumFmt p0);
    
    CTNumFmt addNewNumFmt();
    
    void unsetNumFmt();
    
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
    
    CTDLblPos getDLblPos();
    
    boolean isSetDLblPos();
    
    void setDLblPos(final CTDLblPos p0);
    
    CTDLblPos addNewDLblPos();
    
    void unsetDLblPos();
    
    CTBoolean getShowLegendKey();
    
    boolean isSetShowLegendKey();
    
    void setShowLegendKey(final CTBoolean p0);
    
    CTBoolean addNewShowLegendKey();
    
    void unsetShowLegendKey();
    
    CTBoolean getShowVal();
    
    boolean isSetShowVal();
    
    void setShowVal(final CTBoolean p0);
    
    CTBoolean addNewShowVal();
    
    void unsetShowVal();
    
    CTBoolean getShowCatName();
    
    boolean isSetShowCatName();
    
    void setShowCatName(final CTBoolean p0);
    
    CTBoolean addNewShowCatName();
    
    void unsetShowCatName();
    
    CTBoolean getShowSerName();
    
    boolean isSetShowSerName();
    
    void setShowSerName(final CTBoolean p0);
    
    CTBoolean addNewShowSerName();
    
    void unsetShowSerName();
    
    CTBoolean getShowPercent();
    
    boolean isSetShowPercent();
    
    void setShowPercent(final CTBoolean p0);
    
    CTBoolean addNewShowPercent();
    
    void unsetShowPercent();
    
    CTBoolean getShowBubbleSize();
    
    boolean isSetShowBubbleSize();
    
    void setShowBubbleSize(final CTBoolean p0);
    
    CTBoolean addNewShowBubbleSize();
    
    void unsetShowBubbleSize();
    
    String getSeparator();
    
    XmlString xgetSeparator();
    
    boolean isSetSeparator();
    
    void setSeparator(final String p0);
    
    void xsetSeparator(final XmlString p0);
    
    void unsetSeparator();
    
    CTBoolean getShowLeaderLines();
    
    boolean isSetShowLeaderLines();
    
    void setShowLeaderLines(final CTBoolean p0);
    
    CTBoolean addNewShowLeaderLines();
    
    void unsetShowLeaderLines();
    
    CTChartLines getLeaderLines();
    
    boolean isSetLeaderLines();
    
    void setLeaderLines(final CTChartLines p0);
    
    CTChartLines addNewLeaderLines();
    
    void unsetLeaderLines();
    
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
        
        public static CTDLbls newInstance() {
            return (CTDLbls)getTypeLoader().newInstance(CTDLbls.type, null);
        }
        
        public static CTDLbls newInstance(final XmlOptions options) {
            return (CTDLbls)getTypeLoader().newInstance(CTDLbls.type, options);
        }
        
        public static CTDLbls parse(final String xmlAsString) throws XmlException {
            return (CTDLbls)getTypeLoader().parse(xmlAsString, CTDLbls.type, null);
        }
        
        public static CTDLbls parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDLbls)getTypeLoader().parse(xmlAsString, CTDLbls.type, options);
        }
        
        public static CTDLbls parse(final File file) throws XmlException, IOException {
            return (CTDLbls)getTypeLoader().parse(file, CTDLbls.type, null);
        }
        
        public static CTDLbls parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDLbls)getTypeLoader().parse(file, CTDLbls.type, options);
        }
        
        public static CTDLbls parse(final URL u) throws XmlException, IOException {
            return (CTDLbls)getTypeLoader().parse(u, CTDLbls.type, null);
        }
        
        public static CTDLbls parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDLbls)getTypeLoader().parse(u, CTDLbls.type, options);
        }
        
        public static CTDLbls parse(final InputStream is) throws XmlException, IOException {
            return (CTDLbls)getTypeLoader().parse(is, CTDLbls.type, null);
        }
        
        public static CTDLbls parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDLbls)getTypeLoader().parse(is, CTDLbls.type, options);
        }
        
        public static CTDLbls parse(final Reader r) throws XmlException, IOException {
            return (CTDLbls)getTypeLoader().parse(r, CTDLbls.type, null);
        }
        
        public static CTDLbls parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDLbls)getTypeLoader().parse(r, CTDLbls.type, options);
        }
        
        public static CTDLbls parse(final XMLStreamReader sr) throws XmlException {
            return (CTDLbls)getTypeLoader().parse(sr, CTDLbls.type, null);
        }
        
        public static CTDLbls parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDLbls)getTypeLoader().parse(sr, CTDLbls.type, options);
        }
        
        public static CTDLbls parse(final Node node) throws XmlException {
            return (CTDLbls)getTypeLoader().parse(node, CTDLbls.type, null);
        }
        
        public static CTDLbls parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDLbls)getTypeLoader().parse(node, CTDLbls.type, options);
        }
        
        private Factory() {
        }
    }
}
