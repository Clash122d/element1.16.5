// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13;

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
import org.apache.xmlbeans.XmlID;
import org.w3.x2000.x09.xmldsig.CanonicalizationMethodType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface GenericTimeStampType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("generictimestamptypecdadtype");
    
    List<IncludeType> getIncludeList();
    
    IncludeType[] getIncludeArray();
    
    IncludeType getIncludeArray(final int p0);
    
    int sizeOfIncludeArray();
    
    void setIncludeArray(final IncludeType[] p0);
    
    void setIncludeArray(final int p0, final IncludeType p1);
    
    IncludeType insertNewInclude(final int p0);
    
    IncludeType addNewInclude();
    
    void removeInclude(final int p0);
    
    List<ReferenceInfoType> getReferenceInfoList();
    
    ReferenceInfoType[] getReferenceInfoArray();
    
    ReferenceInfoType getReferenceInfoArray(final int p0);
    
    int sizeOfReferenceInfoArray();
    
    void setReferenceInfoArray(final ReferenceInfoType[] p0);
    
    void setReferenceInfoArray(final int p0, final ReferenceInfoType p1);
    
    ReferenceInfoType insertNewReferenceInfo(final int p0);
    
    ReferenceInfoType addNewReferenceInfo();
    
    void removeReferenceInfo(final int p0);
    
    CanonicalizationMethodType getCanonicalizationMethod();
    
    boolean isSetCanonicalizationMethod();
    
    void setCanonicalizationMethod(final CanonicalizationMethodType p0);
    
    CanonicalizationMethodType addNewCanonicalizationMethod();
    
    void unsetCanonicalizationMethod();
    
    List<EncapsulatedPKIDataType> getEncapsulatedTimeStampList();
    
    EncapsulatedPKIDataType[] getEncapsulatedTimeStampArray();
    
    EncapsulatedPKIDataType getEncapsulatedTimeStampArray(final int p0);
    
    int sizeOfEncapsulatedTimeStampArray();
    
    void setEncapsulatedTimeStampArray(final EncapsulatedPKIDataType[] p0);
    
    void setEncapsulatedTimeStampArray(final int p0, final EncapsulatedPKIDataType p1);
    
    EncapsulatedPKIDataType insertNewEncapsulatedTimeStamp(final int p0);
    
    EncapsulatedPKIDataType addNewEncapsulatedTimeStamp();
    
    void removeEncapsulatedTimeStamp(final int p0);
    
    List<AnyType> getXMLTimeStampList();
    
    AnyType[] getXMLTimeStampArray();
    
    AnyType getXMLTimeStampArray(final int p0);
    
    int sizeOfXMLTimeStampArray();
    
    void setXMLTimeStampArray(final AnyType[] p0);
    
    void setXMLTimeStampArray(final int p0, final AnyType p1);
    
    AnyType insertNewXMLTimeStamp(final int p0);
    
    AnyType addNewXMLTimeStamp();
    
    void removeXMLTimeStamp(final int p0);
    
    String getId();
    
    XmlID xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlID p0);
    
    void unsetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static GenericTimeStampType parse(final String xmlAsString) throws XmlException {
            return (GenericTimeStampType)getTypeLoader().parse(xmlAsString, GenericTimeStampType.type, null);
        }
        
        public static GenericTimeStampType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (GenericTimeStampType)getTypeLoader().parse(xmlAsString, GenericTimeStampType.type, options);
        }
        
        public static GenericTimeStampType parse(final File file) throws XmlException, IOException {
            return (GenericTimeStampType)getTypeLoader().parse(file, GenericTimeStampType.type, null);
        }
        
        public static GenericTimeStampType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (GenericTimeStampType)getTypeLoader().parse(file, GenericTimeStampType.type, options);
        }
        
        public static GenericTimeStampType parse(final URL u) throws XmlException, IOException {
            return (GenericTimeStampType)getTypeLoader().parse(u, GenericTimeStampType.type, null);
        }
        
        public static GenericTimeStampType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (GenericTimeStampType)getTypeLoader().parse(u, GenericTimeStampType.type, options);
        }
        
        public static GenericTimeStampType parse(final InputStream is) throws XmlException, IOException {
            return (GenericTimeStampType)getTypeLoader().parse(is, GenericTimeStampType.type, null);
        }
        
        public static GenericTimeStampType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (GenericTimeStampType)getTypeLoader().parse(is, GenericTimeStampType.type, options);
        }
        
        public static GenericTimeStampType parse(final Reader r) throws XmlException, IOException {
            return (GenericTimeStampType)getTypeLoader().parse(r, GenericTimeStampType.type, null);
        }
        
        public static GenericTimeStampType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (GenericTimeStampType)getTypeLoader().parse(r, GenericTimeStampType.type, options);
        }
        
        public static GenericTimeStampType parse(final XMLStreamReader sr) throws XmlException {
            return (GenericTimeStampType)getTypeLoader().parse(sr, GenericTimeStampType.type, null);
        }
        
        public static GenericTimeStampType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (GenericTimeStampType)getTypeLoader().parse(sr, GenericTimeStampType.type, options);
        }
        
        public static GenericTimeStampType parse(final Node node) throws XmlException {
            return (GenericTimeStampType)getTypeLoader().parse(node, GenericTimeStampType.type, null);
        }
        
        public static GenericTimeStampType parse(final Node node, final XmlOptions options) throws XmlException {
            return (GenericTimeStampType)getTypeLoader().parse(node, GenericTimeStampType.type, options);
        }
        
        private Factory() {
        }
    }
}
