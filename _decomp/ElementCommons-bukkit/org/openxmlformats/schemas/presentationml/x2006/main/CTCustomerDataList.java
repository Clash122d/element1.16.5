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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCustomerDataList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcustomerdatalist8b7ftype");
    
    List<CTCustomerData> getCustDataList();
    
    CTCustomerData[] getCustDataArray();
    
    CTCustomerData getCustDataArray(final int p0);
    
    int sizeOfCustDataArray();
    
    void setCustDataArray(final CTCustomerData[] p0);
    
    void setCustDataArray(final int p0, final CTCustomerData p1);
    
    CTCustomerData insertNewCustData(final int p0);
    
    CTCustomerData addNewCustData();
    
    void removeCustData(final int p0);
    
    CTTagsData getTags();
    
    boolean isSetTags();
    
    void setTags(final CTTagsData p0);
    
    CTTagsData addNewTags();
    
    void unsetTags();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCustomerDataList newInstance() {
            return (CTCustomerDataList)getTypeLoader().newInstance(CTCustomerDataList.type, null);
        }
        
        public static CTCustomerDataList newInstance(final XmlOptions options) {
            return (CTCustomerDataList)getTypeLoader().newInstance(CTCustomerDataList.type, options);
        }
        
        public static CTCustomerDataList parse(final String xmlAsString) throws XmlException {
            return (CTCustomerDataList)getTypeLoader().parse(xmlAsString, CTCustomerDataList.type, null);
        }
        
        public static CTCustomerDataList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCustomerDataList)getTypeLoader().parse(xmlAsString, CTCustomerDataList.type, options);
        }
        
        public static CTCustomerDataList parse(final File file) throws XmlException, IOException {
            return (CTCustomerDataList)getTypeLoader().parse(file, CTCustomerDataList.type, null);
        }
        
        public static CTCustomerDataList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCustomerDataList)getTypeLoader().parse(file, CTCustomerDataList.type, options);
        }
        
        public static CTCustomerDataList parse(final URL u) throws XmlException, IOException {
            return (CTCustomerDataList)getTypeLoader().parse(u, CTCustomerDataList.type, null);
        }
        
        public static CTCustomerDataList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCustomerDataList)getTypeLoader().parse(u, CTCustomerDataList.type, options);
        }
        
        public static CTCustomerDataList parse(final InputStream is) throws XmlException, IOException {
            return (CTCustomerDataList)getTypeLoader().parse(is, CTCustomerDataList.type, null);
        }
        
        public static CTCustomerDataList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCustomerDataList)getTypeLoader().parse(is, CTCustomerDataList.type, options);
        }
        
        public static CTCustomerDataList parse(final Reader r) throws XmlException, IOException {
            return (CTCustomerDataList)getTypeLoader().parse(r, CTCustomerDataList.type, null);
        }
        
        public static CTCustomerDataList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCustomerDataList)getTypeLoader().parse(r, CTCustomerDataList.type, options);
        }
        
        public static CTCustomerDataList parse(final XMLStreamReader sr) throws XmlException {
            return (CTCustomerDataList)getTypeLoader().parse(sr, CTCustomerDataList.type, null);
        }
        
        public static CTCustomerDataList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCustomerDataList)getTypeLoader().parse(sr, CTCustomerDataList.type, options);
        }
        
        public static CTCustomerDataList parse(final Node node) throws XmlException {
            return (CTCustomerDataList)getTypeLoader().parse(node, CTCustomerDataList.type, null);
        }
        
        public static CTCustomerDataList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCustomerDataList)getTypeLoader().parse(node, CTCustomerDataList.type, options);
        }
        
        private Factory() {
        }
    }
}
