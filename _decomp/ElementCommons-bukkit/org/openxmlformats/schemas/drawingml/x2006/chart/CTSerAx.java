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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSerAx extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctserax2c0ftype");
    
    CTUnsignedInt getAxId();
    
    void setAxId(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewAxId();
    
    CTScaling getScaling();
    
    void setScaling(final CTScaling p0);
    
    CTScaling addNewScaling();
    
    CTBoolean getDelete();
    
    boolean isSetDelete();
    
    void setDelete(final CTBoolean p0);
    
    CTBoolean addNewDelete();
    
    void unsetDelete();
    
    CTAxPos getAxPos();
    
    void setAxPos(final CTAxPos p0);
    
    CTAxPos addNewAxPos();
    
    CTChartLines getMajorGridlines();
    
    boolean isSetMajorGridlines();
    
    void setMajorGridlines(final CTChartLines p0);
    
    CTChartLines addNewMajorGridlines();
    
    void unsetMajorGridlines();
    
    CTChartLines getMinorGridlines();
    
    boolean isSetMinorGridlines();
    
    void setMinorGridlines(final CTChartLines p0);
    
    CTChartLines addNewMinorGridlines();
    
    void unsetMinorGridlines();
    
    CTTitle getTitle();
    
    boolean isSetTitle();
    
    void setTitle(final CTTitle p0);
    
    CTTitle addNewTitle();
    
    void unsetTitle();
    
    CTNumFmt getNumFmt();
    
    boolean isSetNumFmt();
    
    void setNumFmt(final CTNumFmt p0);
    
    CTNumFmt addNewNumFmt();
    
    void unsetNumFmt();
    
    CTTickMark getMajorTickMark();
    
    boolean isSetMajorTickMark();
    
    void setMajorTickMark(final CTTickMark p0);
    
    CTTickMark addNewMajorTickMark();
    
    void unsetMajorTickMark();
    
    CTTickMark getMinorTickMark();
    
    boolean isSetMinorTickMark();
    
    void setMinorTickMark(final CTTickMark p0);
    
    CTTickMark addNewMinorTickMark();
    
    void unsetMinorTickMark();
    
    CTTickLblPos getTickLblPos();
    
    boolean isSetTickLblPos();
    
    void setTickLblPos(final CTTickLblPos p0);
    
    CTTickLblPos addNewTickLblPos();
    
    void unsetTickLblPos();
    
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
    
    CTUnsignedInt getCrossAx();
    
    void setCrossAx(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewCrossAx();
    
    CTCrosses getCrosses();
    
    boolean isSetCrosses();
    
    void setCrosses(final CTCrosses p0);
    
    CTCrosses addNewCrosses();
    
    void unsetCrosses();
    
    CTDouble getCrossesAt();
    
    boolean isSetCrossesAt();
    
    void setCrossesAt(final CTDouble p0);
    
    CTDouble addNewCrossesAt();
    
    void unsetCrossesAt();
    
    CTSkip getTickLblSkip();
    
    boolean isSetTickLblSkip();
    
    void setTickLblSkip(final CTSkip p0);
    
    CTSkip addNewTickLblSkip();
    
    void unsetTickLblSkip();
    
    CTSkip getTickMarkSkip();
    
    boolean isSetTickMarkSkip();
    
    void setTickMarkSkip(final CTSkip p0);
    
    CTSkip addNewTickMarkSkip();
    
    void unsetTickMarkSkip();
    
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
        
        public static CTSerAx newInstance() {
            return (CTSerAx)getTypeLoader().newInstance(CTSerAx.type, null);
        }
        
        public static CTSerAx newInstance(final XmlOptions options) {
            return (CTSerAx)getTypeLoader().newInstance(CTSerAx.type, options);
        }
        
        public static CTSerAx parse(final String xmlAsString) throws XmlException {
            return (CTSerAx)getTypeLoader().parse(xmlAsString, CTSerAx.type, null);
        }
        
        public static CTSerAx parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSerAx)getTypeLoader().parse(xmlAsString, CTSerAx.type, options);
        }
        
        public static CTSerAx parse(final File file) throws XmlException, IOException {
            return (CTSerAx)getTypeLoader().parse(file, CTSerAx.type, null);
        }
        
        public static CTSerAx parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSerAx)getTypeLoader().parse(file, CTSerAx.type, options);
        }
        
        public static CTSerAx parse(final URL u) throws XmlException, IOException {
            return (CTSerAx)getTypeLoader().parse(u, CTSerAx.type, null);
        }
        
        public static CTSerAx parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSerAx)getTypeLoader().parse(u, CTSerAx.type, options);
        }
        
        public static CTSerAx parse(final InputStream is) throws XmlException, IOException {
            return (CTSerAx)getTypeLoader().parse(is, CTSerAx.type, null);
        }
        
        public static CTSerAx parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSerAx)getTypeLoader().parse(is, CTSerAx.type, options);
        }
        
        public static CTSerAx parse(final Reader r) throws XmlException, IOException {
            return (CTSerAx)getTypeLoader().parse(r, CTSerAx.type, null);
        }
        
        public static CTSerAx parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSerAx)getTypeLoader().parse(r, CTSerAx.type, options);
        }
        
        public static CTSerAx parse(final XMLStreamReader sr) throws XmlException {
            return (CTSerAx)getTypeLoader().parse(sr, CTSerAx.type, null);
        }
        
        public static CTSerAx parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSerAx)getTypeLoader().parse(sr, CTSerAx.type, options);
        }
        
        public static CTSerAx parse(final Node node) throws XmlException {
            return (CTSerAx)getTypeLoader().parse(node, CTSerAx.type, null);
        }
        
        public static CTSerAx parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSerAx)getTypeLoader().parse(node, CTSerAx.type, options);
        }
        
        private Factory() {
        }
    }
}
