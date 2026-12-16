// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STAlgType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STAlgClass;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STCryptProv;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlBase64Binary;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTDocProtect extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctdocprotectc611type");
    
    STDocProtect.Enum getEdit();
    
    STDocProtect xgetEdit();
    
    boolean isSetEdit();
    
    void setEdit(final STDocProtect.Enum p0);
    
    void xsetEdit(final STDocProtect p0);
    
    void unsetEdit();
    
    Object getFormatting();
    
    STOnOff xgetFormatting();
    
    boolean isSetFormatting();
    
    void setFormatting(final Object p0);
    
    void xsetFormatting(final STOnOff p0);
    
    void unsetFormatting();
    
    Object getEnforcement();
    
    STOnOff xgetEnforcement();
    
    boolean isSetEnforcement();
    
    void setEnforcement(final Object p0);
    
    void xsetEnforcement(final STOnOff p0);
    
    void unsetEnforcement();
    
    String getAlgorithmName();
    
    STString xgetAlgorithmName();
    
    boolean isSetAlgorithmName();
    
    void setAlgorithmName(final String p0);
    
    void xsetAlgorithmName(final STString p0);
    
    void unsetAlgorithmName();
    
    byte[] getHashValue();
    
    XmlBase64Binary xgetHashValue();
    
    boolean isSetHashValue();
    
    void setHashValue(final byte[] p0);
    
    void xsetHashValue(final XmlBase64Binary p0);
    
    void unsetHashValue();
    
    byte[] getSaltValue();
    
    XmlBase64Binary xgetSaltValue();
    
    boolean isSetSaltValue();
    
    void setSaltValue(final byte[] p0);
    
    void xsetSaltValue(final XmlBase64Binary p0);
    
    void unsetSaltValue();
    
    BigInteger getSpinCount();
    
    STDecimalNumber xgetSpinCount();
    
    boolean isSetSpinCount();
    
    void setSpinCount(final BigInteger p0);
    
    void xsetSpinCount(final STDecimalNumber p0);
    
    void unsetSpinCount();
    
    STCryptProv.Enum getCryptProviderType();
    
    STCryptProv xgetCryptProviderType();
    
    boolean isSetCryptProviderType();
    
    void setCryptProviderType(final STCryptProv.Enum p0);
    
    void xsetCryptProviderType(final STCryptProv p0);
    
    void unsetCryptProviderType();
    
    STAlgClass.Enum getCryptAlgorithmClass();
    
    STAlgClass xgetCryptAlgorithmClass();
    
    boolean isSetCryptAlgorithmClass();
    
    void setCryptAlgorithmClass(final STAlgClass.Enum p0);
    
    void xsetCryptAlgorithmClass(final STAlgClass p0);
    
    void unsetCryptAlgorithmClass();
    
    STAlgType.Enum getCryptAlgorithmType();
    
    STAlgType xgetCryptAlgorithmType();
    
    boolean isSetCryptAlgorithmType();
    
    void setCryptAlgorithmType(final STAlgType.Enum p0);
    
    void xsetCryptAlgorithmType(final STAlgType p0);
    
    void unsetCryptAlgorithmType();
    
    BigInteger getCryptAlgorithmSid();
    
    STDecimalNumber xgetCryptAlgorithmSid();
    
    boolean isSetCryptAlgorithmSid();
    
    void setCryptAlgorithmSid(final BigInteger p0);
    
    void xsetCryptAlgorithmSid(final STDecimalNumber p0);
    
    void unsetCryptAlgorithmSid();
    
    BigInteger getCryptSpinCount();
    
    STDecimalNumber xgetCryptSpinCount();
    
    boolean isSetCryptSpinCount();
    
    void setCryptSpinCount(final BigInteger p0);
    
    void xsetCryptSpinCount(final STDecimalNumber p0);
    
    void unsetCryptSpinCount();
    
    String getCryptProvider();
    
    STString xgetCryptProvider();
    
    boolean isSetCryptProvider();
    
    void setCryptProvider(final String p0);
    
    void xsetCryptProvider(final STString p0);
    
    void unsetCryptProvider();
    
    byte[] getAlgIdExt();
    
    STLongHexNumber xgetAlgIdExt();
    
    boolean isSetAlgIdExt();
    
    void setAlgIdExt(final byte[] p0);
    
    void xsetAlgIdExt(final STLongHexNumber p0);
    
    void unsetAlgIdExt();
    
    String getAlgIdExtSource();
    
    STString xgetAlgIdExtSource();
    
    boolean isSetAlgIdExtSource();
    
    void setAlgIdExtSource(final String p0);
    
    void xsetAlgIdExtSource(final STString p0);
    
    void unsetAlgIdExtSource();
    
    byte[] getCryptProviderTypeExt();
    
    STLongHexNumber xgetCryptProviderTypeExt();
    
    boolean isSetCryptProviderTypeExt();
    
    void setCryptProviderTypeExt(final byte[] p0);
    
    void xsetCryptProviderTypeExt(final STLongHexNumber p0);
    
    void unsetCryptProviderTypeExt();
    
    String getCryptProviderTypeExtSource();
    
    STString xgetCryptProviderTypeExtSource();
    
    boolean isSetCryptProviderTypeExtSource();
    
    void setCryptProviderTypeExtSource(final String p0);
    
    void xsetCryptProviderTypeExtSource(final STString p0);
    
    void unsetCryptProviderTypeExtSource();
    
    byte[] getHash();
    
    XmlBase64Binary xgetHash();
    
    boolean isSetHash();
    
    void setHash(final byte[] p0);
    
    void xsetHash(final XmlBase64Binary p0);
    
    void unsetHash();
    
    byte[] getSalt();
    
    XmlBase64Binary xgetSalt();
    
    boolean isSetSalt();
    
    void setSalt(final byte[] p0);
    
    void xsetSalt(final XmlBase64Binary p0);
    
    void unsetSalt();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTDocProtect newInstance() {
            return (CTDocProtect)getTypeLoader().newInstance(CTDocProtect.type, null);
        }
        
        public static CTDocProtect newInstance(final XmlOptions options) {
            return (CTDocProtect)getTypeLoader().newInstance(CTDocProtect.type, options);
        }
        
        public static CTDocProtect parse(final String xmlAsString) throws XmlException {
            return (CTDocProtect)getTypeLoader().parse(xmlAsString, CTDocProtect.type, null);
        }
        
        public static CTDocProtect parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTDocProtect)getTypeLoader().parse(xmlAsString, CTDocProtect.type, options);
        }
        
        public static CTDocProtect parse(final File file) throws XmlException, IOException {
            return (CTDocProtect)getTypeLoader().parse(file, CTDocProtect.type, null);
        }
        
        public static CTDocProtect parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTDocProtect)getTypeLoader().parse(file, CTDocProtect.type, options);
        }
        
        public static CTDocProtect parse(final URL u) throws XmlException, IOException {
            return (CTDocProtect)getTypeLoader().parse(u, CTDocProtect.type, null);
        }
        
        public static CTDocProtect parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTDocProtect)getTypeLoader().parse(u, CTDocProtect.type, options);
        }
        
        public static CTDocProtect parse(final InputStream is) throws XmlException, IOException {
            return (CTDocProtect)getTypeLoader().parse(is, CTDocProtect.type, null);
        }
        
        public static CTDocProtect parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTDocProtect)getTypeLoader().parse(is, CTDocProtect.type, options);
        }
        
        public static CTDocProtect parse(final Reader r) throws XmlException, IOException {
            return (CTDocProtect)getTypeLoader().parse(r, CTDocProtect.type, null);
        }
        
        public static CTDocProtect parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTDocProtect)getTypeLoader().parse(r, CTDocProtect.type, options);
        }
        
        public static CTDocProtect parse(final XMLStreamReader sr) throws XmlException {
            return (CTDocProtect)getTypeLoader().parse(sr, CTDocProtect.type, null);
        }
        
        public static CTDocProtect parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTDocProtect)getTypeLoader().parse(sr, CTDocProtect.type, options);
        }
        
        public static CTDocProtect parse(final Node node) throws XmlException {
            return (CTDocProtect)getTypeLoader().parse(node, CTDocProtect.type, null);
        }
        
        public static CTDocProtect parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTDocProtect)getTypeLoader().parse(node, CTDocProtect.type, options);
        }
        
        private Factory() {
        }
    }
}
