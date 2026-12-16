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

public interface CTScatterSer extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctscatterser2f7atype");
    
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
    
    CTMarker getMarker();
    
    boolean isSetMarker();
    
    void setMarker(final CTMarker p0);
    
    CTMarker addNewMarker();
    
    void unsetMarker();
    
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
    
    List<CTErrBars> getErrBarsList();
    
    CTErrBars[] getErrBarsArray();
    
    CTErrBars getErrBarsArray(final int p0);
    
    int sizeOfErrBarsArray();
    
    void setErrBarsArray(final CTErrBars[] p0);
    
    void setErrBarsArray(final int p0, final CTErrBars p1);
    
    CTErrBars insertNewErrBars(final int p0);
    
    CTErrBars addNewErrBars();
    
    void removeErrBars(final int p0);
    
    CTAxDataSource getXVal();
    
    boolean isSetXVal();
    
    void setXVal(final CTAxDataSource p0);
    
    CTAxDataSource addNewXVal();
    
    void unsetXVal();
    
    CTNumDataSource getYVal();
    
    boolean isSetYVal();
    
    void setYVal(final CTNumDataSource p0);
    
    CTNumDataSource addNewYVal();
    
    void unsetYVal();
    
    CTBoolean getSmooth();
    
    boolean isSetSmooth();
    
    void setSmooth(final CTBoolean p0);
    
    CTBoolean addNewSmooth();
    
    void unsetSmooth();
    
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
        
        public static CTScatterSer newInstance() {
            return (CTScatterSer)getTypeLoader().newInstance(CTScatterSer.type, null);
        }
        
        public static CTScatterSer newInstance(final XmlOptions options) {
            return (CTScatterSer)getTypeLoader().newInstance(CTScatterSer.type, options);
        }
        
        public static CTScatterSer parse(final String xmlAsString) throws XmlException {
            return (CTScatterSer)getTypeLoader().parse(xmlAsString, CTScatterSer.type, null);
        }
        
        public static CTScatterSer parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTScatterSer)getTypeLoader().parse(xmlAsString, CTScatterSer.type, options);
        }
        
        public static CTScatterSer parse(final File file) throws XmlException, IOException {
            return (CTScatterSer)getTypeLoader().parse(file, CTScatterSer.type, null);
        }
        
        public static CTScatterSer parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterSer)getTypeLoader().parse(file, CTScatterSer.type, options);
        }
        
        public static CTScatterSer parse(final URL u) throws XmlException, IOException {
            return (CTScatterSer)getTypeLoader().parse(u, CTScatterSer.type, null);
        }
        
        public static CTScatterSer parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterSer)getTypeLoader().parse(u, CTScatterSer.type, options);
        }
        
        public static CTScatterSer parse(final InputStream is) throws XmlException, IOException {
            return (CTScatterSer)getTypeLoader().parse(is, CTScatterSer.type, null);
        }
        
        public static CTScatterSer parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterSer)getTypeLoader().parse(is, CTScatterSer.type, options);
        }
        
        public static CTScatterSer parse(final Reader r) throws XmlException, IOException {
            return (CTScatterSer)getTypeLoader().parse(r, CTScatterSer.type, null);
        }
        
        public static CTScatterSer parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTScatterSer)getTypeLoader().parse(r, CTScatterSer.type, options);
        }
        
        public static CTScatterSer parse(final XMLStreamReader sr) throws XmlException {
            return (CTScatterSer)getTypeLoader().parse(sr, CTScatterSer.type, null);
        }
        
        public static CTScatterSer parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTScatterSer)getTypeLoader().parse(sr, CTScatterSer.type, options);
        }
        
        public static CTScatterSer parse(final Node node) throws XmlException {
            return (CTScatterSer)getTypeLoader().parse(node, CTScatterSer.type, null);
        }
        
        public static CTScatterSer parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTScatterSer)getTypeLoader().parse(node, CTScatterSer.type, options);
        }
        
        private Factory() {
        }
    }
}
