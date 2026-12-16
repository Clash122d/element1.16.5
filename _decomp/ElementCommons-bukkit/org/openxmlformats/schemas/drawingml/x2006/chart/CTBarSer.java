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
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBarSer extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbarser960ftype");
    
    CTUnsignedInt getIdx();
    
    void setIdx(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewIdx();
    
    CTUnsignedInt getOrder();
    
    void setOrder(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewOrder();
    
    CTSerTx getTx();
    
    boolean isSetTx();
    
    void setTx(final CTSerTx p0);
    
    CTSerTx addNewTx();
    
    void unsetTx();
    
    CTShapeProperties getSpPr();
    
    boolean isSetSpPr();
    
    void setSpPr(final CTShapeProperties p0);
    
    CTShapeProperties addNewSpPr();
    
    void unsetSpPr();
    
    CTBoolean getInvertIfNegative();
    
    boolean isSetInvertIfNegative();
    
    void setInvertIfNegative(final CTBoolean p0);
    
    CTBoolean addNewInvertIfNegative();
    
    void unsetInvertIfNegative();
    
    CTPictureOptions getPictureOptions();
    
    boolean isSetPictureOptions();
    
    void setPictureOptions(final CTPictureOptions p0);
    
    CTPictureOptions addNewPictureOptions();
    
    void unsetPictureOptions();
    
    List<CTDPt> getDPtList();
    
    CTDPt[] getDPtArray();
    
    CTDPt getDPtArray(final int p0);
    
    int sizeOfDPtArray();
    
    void setDPtArray(final CTDPt[] p0);
    
    void setDPtArray(final int p0, final CTDPt p1);
    
    CTDPt insertNewDPt(final int p0);
    
    CTDPt addNewDPt();
    
    void removeDPt(final int p0);
    
    CTDLbls getDLbls();
    
    boolean isSetDLbls();
    
    void setDLbls(final CTDLbls p0);
    
    CTDLbls addNewDLbls();
    
    void unsetDLbls();
    
    List<CTTrendline> getTrendlineList();
    
    CTTrendline[] getTrendlineArray();
    
    CTTrendline getTrendlineArray(final int p0);
    
    int sizeOfTrendlineArray();
    
    void setTrendlineArray(final CTTrendline[] p0);
    
    void setTrendlineArray(final int p0, final CTTrendline p1);
    
    CTTrendline insertNewTrendline(final int p0);
    
    CTTrendline addNewTrendline();
    
    void removeTrendline(final int p0);
    
    CTErrBars getErrBars();
    
    boolean isSetErrBars();
    
    void setErrBars(final CTErrBars p0);
    
    CTErrBars addNewErrBars();
    
    void unsetErrBars();
    
    CTAxDataSource getCat();
    
    boolean isSetCat();
    
    void setCat(final CTAxDataSource p0);
    
    CTAxDataSource addNewCat();
    
    void unsetCat();
    
    CTNumDataSource getVal();
    
    boolean isSetVal();
    
    void setVal(final CTNumDataSource p0);
    
    CTNumDataSource addNewVal();
    
    void unsetVal();
    
    CTShape getShape();
    
    boolean isSetShape();
    
    void setShape(final CTShape p0);
    
    CTShape addNewShape();
    
    void unsetShape();
    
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
        
        public static CTBarSer newInstance() {
            return (CTBarSer)getTypeLoader().newInstance(CTBarSer.type, null);
        }
        
        public static CTBarSer newInstance(final XmlOptions options) {
            return (CTBarSer)getTypeLoader().newInstance(CTBarSer.type, options);
        }
        
        public static CTBarSer parse(final String xmlAsString) throws XmlException {
            return (CTBarSer)getTypeLoader().parse(xmlAsString, CTBarSer.type, null);
        }
        
        public static CTBarSer parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBarSer)getTypeLoader().parse(xmlAsString, CTBarSer.type, options);
        }
        
        public static CTBarSer parse(final File file) throws XmlException, IOException {
            return (CTBarSer)getTypeLoader().parse(file, CTBarSer.type, null);
        }
        
        public static CTBarSer parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBarSer)getTypeLoader().parse(file, CTBarSer.type, options);
        }
        
        public static CTBarSer parse(final URL u) throws XmlException, IOException {
            return (CTBarSer)getTypeLoader().parse(u, CTBarSer.type, null);
        }
        
        public static CTBarSer parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBarSer)getTypeLoader().parse(u, CTBarSer.type, options);
        }
        
        public static CTBarSer parse(final InputStream is) throws XmlException, IOException {
            return (CTBarSer)getTypeLoader().parse(is, CTBarSer.type, null);
        }
        
        public static CTBarSer parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBarSer)getTypeLoader().parse(is, CTBarSer.type, options);
        }
        
        public static CTBarSer parse(final Reader r) throws XmlException, IOException {
            return (CTBarSer)getTypeLoader().parse(r, CTBarSer.type, null);
        }
        
        public static CTBarSer parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBarSer)getTypeLoader().parse(r, CTBarSer.type, options);
        }
        
        public static CTBarSer parse(final XMLStreamReader sr) throws XmlException {
            return (CTBarSer)getTypeLoader().parse(sr, CTBarSer.type, null);
        }
        
        public static CTBarSer parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBarSer)getTypeLoader().parse(sr, CTBarSer.type, options);
        }
        
        public static CTBarSer parse(final Node node) throws XmlException {
            return (CTBarSer)getTypeLoader().parse(node, CTBarSer.type, null);
        }
        
        public static CTBarSer parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBarSer)getTypeLoader().parse(node, CTBarSer.type, options);
        }
        
        private Factory() {
        }
    }
}
