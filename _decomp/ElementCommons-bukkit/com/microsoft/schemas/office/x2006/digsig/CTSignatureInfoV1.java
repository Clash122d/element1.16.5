// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.x2006.digsig;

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
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlBase64Binary;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSignatureInfoV1 extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctsignatureinfov13a5ftype");
    
    String getSetupID();
    
    STUniqueIdentifierWithBraces xgetSetupID();
    
    void setSetupID(final String p0);
    
    void xsetSetupID(final STUniqueIdentifierWithBraces p0);
    
    String getSignatureText();
    
    STSignatureText xgetSignatureText();
    
    void setSignatureText(final String p0);
    
    void xsetSignatureText(final STSignatureText p0);
    
    byte[] getSignatureImage();
    
    XmlBase64Binary xgetSignatureImage();
    
    void setSignatureImage(final byte[] p0);
    
    void xsetSignatureImage(final XmlBase64Binary p0);
    
    String getSignatureComments();
    
    STSignatureComments xgetSignatureComments();
    
    void setSignatureComments(final String p0);
    
    void xsetSignatureComments(final STSignatureComments p0);
    
    String getWindowsVersion();
    
    STVersion xgetWindowsVersion();
    
    void setWindowsVersion(final String p0);
    
    void xsetWindowsVersion(final STVersion p0);
    
    String getOfficeVersion();
    
    STVersion xgetOfficeVersion();
    
    void setOfficeVersion(final String p0);
    
    void xsetOfficeVersion(final STVersion p0);
    
    String getApplicationVersion();
    
    STVersion xgetApplicationVersion();
    
    void setApplicationVersion(final String p0);
    
    void xsetApplicationVersion(final STVersion p0);
    
    int getMonitors();
    
    STPositiveInteger xgetMonitors();
    
    void setMonitors(final int p0);
    
    void xsetMonitors(final STPositiveInteger p0);
    
    int getHorizontalResolution();
    
    STPositiveInteger xgetHorizontalResolution();
    
    void setHorizontalResolution(final int p0);
    
    void xsetHorizontalResolution(final STPositiveInteger p0);
    
    int getVerticalResolution();
    
    STPositiveInteger xgetVerticalResolution();
    
    void setVerticalResolution(final int p0);
    
    void xsetVerticalResolution(final STPositiveInteger p0);
    
    int getColorDepth();
    
    STPositiveInteger xgetColorDepth();
    
    void setColorDepth(final int p0);
    
    void xsetColorDepth(final STPositiveInteger p0);
    
    String getSignatureProviderId();
    
    STUniqueIdentifierWithBraces xgetSignatureProviderId();
    
    void setSignatureProviderId(final String p0);
    
    void xsetSignatureProviderId(final STUniqueIdentifierWithBraces p0);
    
    String getSignatureProviderUrl();
    
    STSignatureProviderUrl xgetSignatureProviderUrl();
    
    void setSignatureProviderUrl(final String p0);
    
    void xsetSignatureProviderUrl(final STSignatureProviderUrl p0);
    
    int getSignatureProviderDetails();
    
    XmlInt xgetSignatureProviderDetails();
    
    void setSignatureProviderDetails(final int p0);
    
    void xsetSignatureProviderDetails(final XmlInt p0);
    
    int getSignatureType();
    
    STSignatureType xgetSignatureType();
    
    void setSignatureType(final int p0);
    
    void xsetSignatureType(final STSignatureType p0);
    
    String getDelegateSuggestedSigner();
    
    XmlString xgetDelegateSuggestedSigner();
    
    boolean isSetDelegateSuggestedSigner();
    
    void setDelegateSuggestedSigner(final String p0);
    
    void xsetDelegateSuggestedSigner(final XmlString p0);
    
    void unsetDelegateSuggestedSigner();
    
    String getDelegateSuggestedSigner2();
    
    XmlString xgetDelegateSuggestedSigner2();
    
    boolean isSetDelegateSuggestedSigner2();
    
    void setDelegateSuggestedSigner2(final String p0);
    
    void xsetDelegateSuggestedSigner2(final XmlString p0);
    
    void unsetDelegateSuggestedSigner2();
    
    String getDelegateSuggestedSignerEmail();
    
    XmlString xgetDelegateSuggestedSignerEmail();
    
    boolean isSetDelegateSuggestedSignerEmail();
    
    void setDelegateSuggestedSignerEmail(final String p0);
    
    void xsetDelegateSuggestedSignerEmail(final XmlString p0);
    
    void unsetDelegateSuggestedSignerEmail();
    
    String getManifestHashAlgorithm();
    
    XmlAnyURI xgetManifestHashAlgorithm();
    
    boolean isSetManifestHashAlgorithm();
    
    void setManifestHashAlgorithm(final String p0);
    
    void xsetManifestHashAlgorithm(final XmlAnyURI p0);
    
    void unsetManifestHashAlgorithm();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSignatureInfoV1 newInstance() {
            return (CTSignatureInfoV1)getTypeLoader().newInstance(CTSignatureInfoV1.type, null);
        }
        
        public static CTSignatureInfoV1 newInstance(final XmlOptions options) {
            return (CTSignatureInfoV1)getTypeLoader().newInstance(CTSignatureInfoV1.type, options);
        }
        
        public static CTSignatureInfoV1 parse(final String xmlAsString) throws XmlException {
            return (CTSignatureInfoV1)getTypeLoader().parse(xmlAsString, CTSignatureInfoV1.type, null);
        }
        
        public static CTSignatureInfoV1 parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSignatureInfoV1)getTypeLoader().parse(xmlAsString, CTSignatureInfoV1.type, options);
        }
        
        public static CTSignatureInfoV1 parse(final File file) throws XmlException, IOException {
            return (CTSignatureInfoV1)getTypeLoader().parse(file, CTSignatureInfoV1.type, null);
        }
        
        public static CTSignatureInfoV1 parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureInfoV1)getTypeLoader().parse(file, CTSignatureInfoV1.type, options);
        }
        
        public static CTSignatureInfoV1 parse(final URL u) throws XmlException, IOException {
            return (CTSignatureInfoV1)getTypeLoader().parse(u, CTSignatureInfoV1.type, null);
        }
        
        public static CTSignatureInfoV1 parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureInfoV1)getTypeLoader().parse(u, CTSignatureInfoV1.type, options);
        }
        
        public static CTSignatureInfoV1 parse(final InputStream is) throws XmlException, IOException {
            return (CTSignatureInfoV1)getTypeLoader().parse(is, CTSignatureInfoV1.type, null);
        }
        
        public static CTSignatureInfoV1 parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureInfoV1)getTypeLoader().parse(is, CTSignatureInfoV1.type, options);
        }
        
        public static CTSignatureInfoV1 parse(final Reader r) throws XmlException, IOException {
            return (CTSignatureInfoV1)getTypeLoader().parse(r, CTSignatureInfoV1.type, null);
        }
        
        public static CTSignatureInfoV1 parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSignatureInfoV1)getTypeLoader().parse(r, CTSignatureInfoV1.type, options);
        }
        
        public static CTSignatureInfoV1 parse(final XMLStreamReader sr) throws XmlException {
            return (CTSignatureInfoV1)getTypeLoader().parse(sr, CTSignatureInfoV1.type, null);
        }
        
        public static CTSignatureInfoV1 parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSignatureInfoV1)getTypeLoader().parse(sr, CTSignatureInfoV1.type, options);
        }
        
        public static CTSignatureInfoV1 parse(final Node node) throws XmlException {
            return (CTSignatureInfoV1)getTypeLoader().parse(node, CTSignatureInfoV1.type, null);
        }
        
        public static CTSignatureInfoV1 parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSignatureInfoV1)getTypeLoader().parse(node, CTSignatureInfoV1.type, options);
        }
        
        private Factory() {
        }
    }
}
