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

public interface CTValAx extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctvalaxd06etype");
    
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
    
    CTCrossBetween getCrossBetween();
    
    boolean isSetCrossBetween();
    
    void setCrossBetween(final CTCrossBetween p0);
    
    CTCrossBetween addNewCrossBetween();
    
    void unsetCrossBetween();
    
    CTAxisUnit getMajorUnit();
    
    boolean isSetMajorUnit();
    
    void setMajorUnit(final CTAxisUnit p0);
    
    CTAxisUnit addNewMajorUnit();
    
    void unsetMajorUnit();
    
    CTAxisUnit getMinorUnit();
    
    boolean isSetMinorUnit();
    
    void setMinorUnit(final CTAxisUnit p0);
    
    CTAxisUnit addNewMinorUnit();
    
    void unsetMinorUnit();
    
    CTDispUnits getDispUnits();
    
    boolean isSetDispUnits();
    
    void setDispUnits(final CTDispUnits p0);
    
    CTDispUnits addNewDispUnits();
    
    void unsetDispUnits();
    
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
        
        public static CTValAx newInstance() {
            return (CTValAx)getTypeLoader().newInstance(CTValAx.type, null);
        }
        
        public static CTValAx newInstance(final XmlOptions options) {
            return (CTValAx)getTypeLoader().newInstance(CTValAx.type, options);
        }
        
        public static CTValAx parse(final String xmlAsString) throws XmlException {
            return (CTValAx)getTypeLoader().parse(xmlAsString, CTValAx.type, null);
        }
        
        public static CTValAx parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTValAx)getTypeLoader().parse(xmlAsString, CTValAx.type, options);
        }
        
        public static CTValAx parse(final File file) throws XmlException, IOException {
            return (CTValAx)getTypeLoader().parse(file, CTValAx.type, null);
        }
        
        public static CTValAx parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTValAx)getTypeLoader().parse(file, CTValAx.type, options);
        }
        
        public static CTValAx parse(final URL u) throws XmlException, IOException {
            return (CTValAx)getTypeLoader().parse(u, CTValAx.type, null);
        }
        
        public static CTValAx parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTValAx)getTypeLoader().parse(u, CTValAx.type, options);
        }
        
        public static CTValAx parse(final InputStream is) throws XmlException, IOException {
            return (CTValAx)getTypeLoader().parse(is, CTValAx.type, null);
        }
        
        public static CTValAx parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTValAx)getTypeLoader().parse(is, CTValAx.type, options);
        }
        
        public static CTValAx parse(final Reader r) throws XmlException, IOException {
            return (CTValAx)getTypeLoader().parse(r, CTValAx.type, null);
        }
        
        public static CTValAx parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTValAx)getTypeLoader().parse(r, CTValAx.type, options);
        }
        
        public static CTValAx parse(final XMLStreamReader sr) throws XmlException {
            return (CTValAx)getTypeLoader().parse(sr, CTValAx.type, null);
        }
        
        public static CTValAx parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTValAx)getTypeLoader().parse(sr, CTValAx.type, options);
        }
        
        public static CTValAx parse(final Node node) throws XmlException {
            return (CTValAx)getTypeLoader().parse(node, CTValAx.type, null);
        }
        
        public static CTValAx parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTValAx)getTypeLoader().parse(node, CTValAx.type, options);
        }
        
        private Factory() {
        }
    }
}
