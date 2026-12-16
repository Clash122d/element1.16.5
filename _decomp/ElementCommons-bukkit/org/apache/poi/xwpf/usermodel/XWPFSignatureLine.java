// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xwpf.usermodel;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.common.usermodel.PictureType;
import com.microsoft.schemas.vml.CTImageData;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPicture;
import org.apache.xmlbeans.XmlException;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.xmlbeans.XmlObject;
import org.apache.poi.ooxml.util.XPathHelper;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.office.CTSignatureLine;
import org.apache.poi.poifs.crypt.dsig.SignatureLine;

public class XWPFSignatureLine extends SignatureLine
{
    static final String NS_OOXML_WP_MAIN = "http://schemas.openxmlformats.org/wordprocessingml/2006/main";
    private static final String MS_VML_URN = "urn:schemas-microsoft-com:vml";
    private CTSignatureLine line;
    
    public void parse(final XWPFDocument doc) throws XmlException {
        this.line = XPathHelper.selectProperty(doc.getDocument(), CTSignatureLine.class, null, new QName[][] { { new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "body") }, { new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "p") }, { new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "r") }, { new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pict") }, { new QName("urn:schemas-microsoft-com:vml", "shape") }, { XWPFSignatureLine.QNAME_SIGNATURE_LINE } });
        if (this.line != null) {
            this.setSignatureShape(this.line);
            this.parse();
        }
    }
    
    public void add(final XWPFParagraph paragraph) {
        final XWPFRun r = paragraph.createRun();
        final CTPicture pict = r.getCTR().addNewPict();
        this.add(pict, (image, type) -> paragraph.getDocument().addPictureData(image, mapType(type)));
    }
    
    @Override
    protected void setRelationId(final CTImageData imageData, final String relId) {
        imageData.setId2(relId);
    }
    
    private static int mapType(final PictureType type) throws InvalidFormatException {
        switch (type) {
            case BMP: {
                return 11;
            }
            case DIB: {
                return 7;
            }
            case EMF: {
                return 2;
            }
            case EPS: {
                return 10;
            }
            case GIF: {
                return 8;
            }
            case JPEG: {
                return 5;
            }
            case PICT: {
                return 4;
            }
            case PNG: {
                return 6;
            }
            case TIFF: {
                return 9;
            }
            case WMF: {
                return 3;
            }
            case WPG: {
                return 12;
            }
            default: {
                throw new InvalidFormatException("Unsupported picture format " + type);
            }
        }
    }
}
