// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlBoolean;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSharedItems extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctshareditems677atype");
    
    List<CTMissing> getMList();
    
    CTMissing[] getMArray();
    
    CTMissing getMArray(final int p0);
    
    int sizeOfMArray();
    
    void setMArray(final CTMissing[] p0);
    
    void setMArray(final int p0, final CTMissing p1);
    
    CTMissing insertNewM(final int p0);
    
    CTMissing addNewM();
    
    void removeM(final int p0);
    
    List<CTNumber> getNList();
    
    CTNumber[] getNArray();
    
    CTNumber getNArray(final int p0);
    
    int sizeOfNArray();
    
    void setNArray(final CTNumber[] p0);
    
    void setNArray(final int p0, final CTNumber p1);
    
    CTNumber insertNewN(final int p0);
    
    CTNumber addNewN();
    
    void removeN(final int p0);
    
    List<CTBoolean> getBList();
    
    CTBoolean[] getBArray();
    
    CTBoolean getBArray(final int p0);
    
    int sizeOfBArray();
    
    void setBArray(final CTBoolean[] p0);
    
    void setBArray(final int p0, final CTBoolean p1);
    
    CTBoolean insertNewB(final int p0);
    
    CTBoolean addNewB();
    
    void removeB(final int p0);
    
    List<CTError> getEList();
    
    CTError[] getEArray();
    
    CTError getEArray(final int p0);
    
    int sizeOfEArray();
    
    void setEArray(final CTError[] p0);
    
    void setEArray(final int p0, final CTError p1);
    
    CTError insertNewE(final int p0);
    
    CTError addNewE();
    
    void removeE(final int p0);
    
    List<CTString> getSList();
    
    CTString[] getSArray();
    
    CTString getSArray(final int p0);
    
    int sizeOfSArray();
    
    void setSArray(final CTString[] p0);
    
    void setSArray(final int p0, final CTString p1);
    
    CTString insertNewS(final int p0);
    
    CTString addNewS();
    
    void removeS(final int p0);
    
    List<CTDateTime> getDList();
    
    CTDateTime[] getDArray();
    
    CTDateTime getDArray(final int p0);
    
    int sizeOfDArray();
    
    void setDArray(final CTDateTime[] p0);
    
    void setDArray(final int p0, final CTDateTime p1);
    
    CTDateTime insertNewD(final int p0);
    
    CTDateTime addNewD();
    
    void removeD(final int p0);
    
    boolean getContainsSemiMixedTypes();
    
    XmlBoolean xgetContainsSemiMixedTypes();
    
    boolean isSetContainsSemiMixedTypes();
    
    void setContainsSemiMixedTypes(final boolean p0);
    
    void xsetContainsSemiMixedTypes(final XmlBoolean p0);
    
    void unsetContainsSemiMixedTypes();
    
    boolean getContainsNonDate();
    
    XmlBoolean xgetContainsNonDate();
    
    boolean isSetContainsNonDate();
    
    void setContainsNonDate(final boolean p0);
    
    void xsetContainsNonDate(final XmlBoolean p0);
    
    void unsetContainsNonDate();
    
    boolean getContainsDate();
    
    XmlBoolean xgetContainsDate();
    
    boolean isSetContainsDate();
    
    void setContainsDate(final boolean p0);
    
    void xsetContainsDate(final XmlBoolean p0);
    
    void unsetContainsDate();
    
    boolean getContainsString();
    
    XmlBoolean xgetContainsString();
    
    boolean isSetContainsString();
    
    void setContainsString(final boolean p0);
    
    void xsetContainsString(final XmlBoolean p0);
    
    void unsetContainsString();
    
    boolean getContainsBlank();
    
    XmlBoolean xgetContainsBlank();
    
    boolean isSetContainsBlank();
    
    void setContainsBlank(final boolean p0);
    
    void xsetContainsBlank(final XmlBoolean p0);
    
    void unsetContainsBlank();
    
    boolean getContainsMixedTypes();
    
    XmlBoolean xgetContainsMixedTypes();
    
    boolean isSetContainsMixedTypes();
    
    void setContainsMixedTypes(final boolean p0);
    
    void xsetContainsMixedTypes(final XmlBoolean p0);
    
    void unsetContainsMixedTypes();
    
    boolean getContainsNumber();
    
    XmlBoolean xgetContainsNumber();
    
    boolean isSetContainsNumber();
    
    void setContainsNumber(final boolean p0);
    
    void xsetContainsNumber(final XmlBoolean p0);
    
    void unsetContainsNumber();
    
    boolean getContainsInteger();
    
    XmlBoolean xgetContainsInteger();
    
    boolean isSetContainsInteger();
    
    void setContainsInteger(final boolean p0);
    
    void xsetContainsInteger(final XmlBoolean p0);
    
    void unsetContainsInteger();
    
    double getMinValue();
    
    XmlDouble xgetMinValue();
    
    boolean isSetMinValue();
    
    void setMinValue(final double p0);
    
    void xsetMinValue(final XmlDouble p0);
    
    void unsetMinValue();
    
    double getMaxValue();
    
    XmlDouble xgetMaxValue();
    
    boolean isSetMaxValue();
    
    void setMaxValue(final double p0);
    
    void xsetMaxValue(final XmlDouble p0);
    
    void unsetMaxValue();
    
    Calendar getMinDate();
    
    XmlDateTime xgetMinDate();
    
    boolean isSetMinDate();
    
    void setMinDate(final Calendar p0);
    
    void xsetMinDate(final XmlDateTime p0);
    
    void unsetMinDate();
    
    Calendar getMaxDate();
    
    XmlDateTime xgetMaxDate();
    
    boolean isSetMaxDate();
    
    void setMaxDate(final Calendar p0);
    
    void xsetMaxDate(final XmlDateTime p0);
    
    void unsetMaxDate();
    
    long getCount();
    
    XmlUnsignedInt xgetCount();
    
    boolean isSetCount();
    
    void setCount(final long p0);
    
    void xsetCount(final XmlUnsignedInt p0);
    
    void unsetCount();
    
    boolean getLongText();
    
    XmlBoolean xgetLongText();
    
    boolean isSetLongText();
    
    void setLongText(final boolean p0);
    
    void xsetLongText(final XmlBoolean p0);
    
    void unsetLongText();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSharedItems newInstance() {
            return (CTSharedItems)getTypeLoader().newInstance(CTSharedItems.type, null);
        }
        
        public static CTSharedItems newInstance(final XmlOptions options) {
            return (CTSharedItems)getTypeLoader().newInstance(CTSharedItems.type, options);
        }
        
        public static CTSharedItems parse(final String xmlAsString) throws XmlException {
            return (CTSharedItems)getTypeLoader().parse(xmlAsString, CTSharedItems.type, null);
        }
        
        public static CTSharedItems parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSharedItems)getTypeLoader().parse(xmlAsString, CTSharedItems.type, options);
        }
        
        public static CTSharedItems parse(final File file) throws XmlException, IOException {
            return (CTSharedItems)getTypeLoader().parse(file, CTSharedItems.type, null);
        }
        
        public static CTSharedItems parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSharedItems)getTypeLoader().parse(file, CTSharedItems.type, options);
        }
        
        public static CTSharedItems parse(final URL u) throws XmlException, IOException {
            return (CTSharedItems)getTypeLoader().parse(u, CTSharedItems.type, null);
        }
        
        public static CTSharedItems parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSharedItems)getTypeLoader().parse(u, CTSharedItems.type, options);
        }
        
        public static CTSharedItems parse(final InputStream is) throws XmlException, IOException {
            return (CTSharedItems)getTypeLoader().parse(is, CTSharedItems.type, null);
        }
        
        public static CTSharedItems parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSharedItems)getTypeLoader().parse(is, CTSharedItems.type, options);
        }
        
        public static CTSharedItems parse(final Reader r) throws XmlException, IOException {
            return (CTSharedItems)getTypeLoader().parse(r, CTSharedItems.type, null);
        }
        
        public static CTSharedItems parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSharedItems)getTypeLoader().parse(r, CTSharedItems.type, options);
        }
        
        public static CTSharedItems parse(final XMLStreamReader sr) throws XmlException {
            return (CTSharedItems)getTypeLoader().parse(sr, CTSharedItems.type, null);
        }
        
        public static CTSharedItems parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSharedItems)getTypeLoader().parse(sr, CTSharedItems.type, options);
        }
        
        public static CTSharedItems parse(final Node node) throws XmlException {
            return (CTSharedItems)getTypeLoader().parse(node, CTSharedItems.type, null);
        }
        
        public static CTSharedItems parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSharedItems)getTypeLoader().parse(node, CTSharedItems.type, options);
        }
        
        private Factory() {
        }
    }
}
