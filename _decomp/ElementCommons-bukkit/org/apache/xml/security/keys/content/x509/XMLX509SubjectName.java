// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.keys.content.x509;

import org.apache.xml.security.utils.RFC2253Parser;
import java.security.cert.X509Certificate;
import org.w3c.dom.Document;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.SignatureElementProxy;

public class XMLX509SubjectName extends SignatureElementProxy implements XMLX509DataContent
{
    public XMLX509SubjectName(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public XMLX509SubjectName(final Document doc, final String X509SubjectNameString) {
        super(doc);
        this.addText(X509SubjectNameString);
    }
    
    public XMLX509SubjectName(final Document doc, final X509Certificate x509certificate) {
        this(doc, x509certificate.getSubjectX500Principal().getName());
    }
    
    public String getSubjectName() {
        return RFC2253Parser.normalize(this.getTextFromTextChild());
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof XMLX509SubjectName)) {
            return false;
        }
        final XMLX509SubjectName other = (XMLX509SubjectName)obj;
        final String otherSubject = other.getSubjectName();
        final String thisSubject = this.getSubjectName();
        return thisSubject.equals(otherSubject);
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.getSubjectName().hashCode();
        return result;
    }
    
    @Override
    public String getBaseLocalName() {
        return "X509SubjectName";
    }
}
