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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBackgroundFillStyleList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbackgroundfillstylelist13cftype");
    
    List<CTNoFillProperties> getNoFillList();
    
    CTNoFillProperties[] getNoFillArray();
    
    CTNoFillProperties getNoFillArray(final int p0);
    
    int sizeOfNoFillArray();
    
    void setNoFillArray(final CTNoFillProperties[] p0);
    
    void setNoFillArray(final int p0, final CTNoFillProperties p1);
    
    CTNoFillProperties insertNewNoFill(final int p0);
    
    CTNoFillProperties addNewNoFill();
    
    void removeNoFill(final int p0);
    
    List<CTSolidColorFillProperties> getSolidFillList();
    
    CTSolidColorFillProperties[] getSolidFillArray();
    
    CTSolidColorFillProperties getSolidFillArray(final int p0);
    
    int sizeOfSolidFillArray();
    
    void setSolidFillArray(final CTSolidColorFillProperties[] p0);
    
    void setSolidFillArray(final int p0, final CTSolidColorFillProperties p1);
    
    CTSolidColorFillProperties insertNewSolidFill(final int p0);
    
    CTSolidColorFillProperties addNewSolidFill();
    
    void removeSolidFill(final int p0);
    
    List<CTGradientFillProperties> getGradFillList();
    
    CTGradientFillProperties[] getGradFillArray();
    
    CTGradientFillProperties getGradFillArray(final int p0);
    
    int sizeOfGradFillArray();
    
    void setGradFillArray(final CTGradientFillProperties[] p0);
    
    void setGradFillArray(final int p0, final CTGradientFillProperties p1);
    
    CTGradientFillProperties insertNewGradFill(final int p0);
    
    CTGradientFillProperties addNewGradFill();
    
    void removeGradFill(final int p0);
    
    List<CTBlipFillProperties> getBlipFillList();
    
    CTBlipFillProperties[] getBlipFillArray();
    
    CTBlipFillProperties getBlipFillArray(final int p0);
    
    int sizeOfBlipFillArray();
    
    void setBlipFillArray(final CTBlipFillProperties[] p0);
    
    void setBlipFillArray(final int p0, final CTBlipFillProperties p1);
    
    CTBlipFillProperties insertNewBlipFill(final int p0);
    
    CTBlipFillProperties addNewBlipFill();
    
    void removeBlipFill(final int p0);
    
    List<CTPatternFillProperties> getPattFillList();
    
    CTPatternFillProperties[] getPattFillArray();
    
    CTPatternFillProperties getPattFillArray(final int p0);
    
    int sizeOfPattFillArray();
    
    void setPattFillArray(final CTPatternFillProperties[] p0);
    
    void setPattFillArray(final int p0, final CTPatternFillProperties p1);
    
    CTPatternFillProperties insertNewPattFill(final int p0);
    
    CTPatternFillProperties addNewPattFill();
    
    void removePattFill(final int p0);
    
    List<CTGroupFillProperties> getGrpFillList();
    
    CTGroupFillProperties[] getGrpFillArray();
    
    CTGroupFillProperties getGrpFillArray(final int p0);
    
    int sizeOfGrpFillArray();
    
    void setGrpFillArray(final CTGroupFillProperties[] p0);
    
    void setGrpFillArray(final int p0, final CTGroupFillProperties p1);
    
    CTGroupFillProperties insertNewGrpFill(final int p0);
    
    CTGroupFillProperties addNewGrpFill();
    
    void removeGrpFill(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBackgroundFillStyleList newInstance() {
            return (CTBackgroundFillStyleList)getTypeLoader().newInstance(CTBackgroundFillStyleList.type, null);
        }
        
        public static CTBackgroundFillStyleList newInstance(final XmlOptions options) {
            return (CTBackgroundFillStyleList)getTypeLoader().newInstance(CTBackgroundFillStyleList.type, options);
        }
        
        public static CTBackgroundFillStyleList parse(final String xmlAsString) throws XmlException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(xmlAsString, CTBackgroundFillStyleList.type, null);
        }
        
        public static CTBackgroundFillStyleList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(xmlAsString, CTBackgroundFillStyleList.type, options);
        }
        
        public static CTBackgroundFillStyleList parse(final File file) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(file, CTBackgroundFillStyleList.type, null);
        }
        
        public static CTBackgroundFillStyleList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(file, CTBackgroundFillStyleList.type, options);
        }
        
        public static CTBackgroundFillStyleList parse(final URL u) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(u, CTBackgroundFillStyleList.type, null);
        }
        
        public static CTBackgroundFillStyleList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(u, CTBackgroundFillStyleList.type, options);
        }
        
        public static CTBackgroundFillStyleList parse(final InputStream is) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(is, CTBackgroundFillStyleList.type, null);
        }
        
        public static CTBackgroundFillStyleList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(is, CTBackgroundFillStyleList.type, options);
        }
        
        public static CTBackgroundFillStyleList parse(final Reader r) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(r, CTBackgroundFillStyleList.type, null);
        }
        
        public static CTBackgroundFillStyleList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(r, CTBackgroundFillStyleList.type, options);
        }
        
        public static CTBackgroundFillStyleList parse(final XMLStreamReader sr) throws XmlException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(sr, CTBackgroundFillStyleList.type, null);
        }
        
        public static CTBackgroundFillStyleList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(sr, CTBackgroundFillStyleList.type, options);
        }
        
        public static CTBackgroundFillStyleList parse(final Node node) throws XmlException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(node, CTBackgroundFillStyleList.type, null);
        }
        
        public static CTBackgroundFillStyleList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBackgroundFillStyleList)getTypeLoader().parse(node, CTBackgroundFillStyleList.type, options);
        }
        
        private Factory() {
        }
    }
}
