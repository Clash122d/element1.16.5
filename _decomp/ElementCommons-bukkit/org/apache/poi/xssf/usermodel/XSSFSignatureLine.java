// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.usermodel;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import java.io.OutputStream;
import org.apache.poi.ooxml.POIXMLDocumentPart;
import org.apache.poi.ooxml.POIXMLRelation;
import java.io.IOException;
import org.apache.poi.ooxml.POIXMLException;
import org.apache.poi.ooxml.POIXMLFactory;
import org.apache.poi.common.usermodel.PictureType;
import com.microsoft.schemas.vml.CTImageData;
import com.microsoft.schemas.office.excel.CTClientData;
import com.microsoft.schemas.vml.CTShape;
import org.apache.poi.schemas.vmldrawing.CTXML;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalseBlank;
import com.microsoft.schemas.office.excel.STObjectType;
import org.apache.xmlbeans.XmlException;
import org.apache.poi.xslf.usermodel.XSLFShape;
import org.apache.xmlbeans.XmlObject;
import org.apache.poi.ooxml.util.XPathHelper;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.office.CTSignatureLine;
import org.apache.poi.poifs.crypt.dsig.SignatureLine;

public class XSSFSignatureLine extends SignatureLine
{
    private static final String MS_VML_URN = "urn:schemas-microsoft-com:vml";
    
    public void parse(final XSSFSheet sheet) throws XmlException {
        final XSSFVMLDrawing vml = sheet.getVMLDrawing(false);
        if (vml == null) {
            return;
        }
        final CTSignatureLine line = XPathHelper.selectProperty(vml.getDocument(), CTSignatureLine.class, null, new QName[][] { { XSSFVMLDrawing.QNAME_VMLDRAWING }, { new QName("urn:schemas-microsoft-com:vml", "shape") }, { XSSFSignatureLine.QNAME_SIGNATURE_LINE } });
        if (line != null) {
            this.setSignatureShape(line);
            this.parse();
        }
    }
    
    public void add(final XSSFSheet sheet, final XSSFClientAnchor anchor) {
        final XSSFVMLDrawing vml = sheet.getVMLDrawing(true);
        final CTXML root = vml.getDocument().getXml();
        this.add(root, (image, type) -> this.addPicture(image, type, sheet));
        final CTShape shape = this.getSignatureShape();
        final CTClientData clientData = shape.addNewClientData();
        final String anchorStr = anchor.getCol1() + ", " + anchor.getDx1() + ", " + anchor.getRow1() + ", " + anchor.getDy1() + ", " + anchor.getCol2() + ", " + anchor.getDx2() + ", " + anchor.getRow2() + ", " + anchor.getDy2();
        clientData.addAnchor(anchorStr);
        clientData.setObjectType(STObjectType.PICT);
        clientData.addSizeWithCells(STTrueFalseBlank.X);
        clientData.addCF("pict");
        clientData.addAutoPict(STTrueFalseBlank.X);
    }
    
    @Override
    protected void setRelationId(final CTImageData imageData, final String relId) {
        imageData.setRelid(relId);
    }
    
    private String addPicture(final byte[] image, final PictureType type, final XSSFSheet sheet) throws InvalidFormatException {
        final XSSFWorkbook wb = sheet.getWorkbook();
        final XSSFVMLDrawing vml = sheet.getVMLDrawing(false);
        final POIXMLRelation xtype = mapType(type);
        final int idx = wb.getNextPartNumber(xtype, -1);
        final POIXMLDocumentPart.RelationPart rp = vml.createRelationship(xtype, XSSFFactory.getInstance(), idx, false);
        final POIXMLDocumentPart dp = rp.getDocumentPart();
        try (final OutputStream out = dp.getPackagePart().getOutputStream()) {
            out.write(image);
        }
        catch (final IOException e) {
            throw new POIXMLException(e);
        }
        return rp.getRelationship().getId();
    }
    
    private static POIXMLRelation mapType(final PictureType type) throws InvalidFormatException {
        switch (type) {
            case BMP: {
                return XSSFRelation.IMAGE_BMP;
            }
            case DIB: {
                return XSSFRelation.IMAGE_DIB;
            }
            case EMF: {
                return XSSFRelation.IMAGE_EMF;
            }
            case EPS: {
                return XSSFRelation.IMAGE_EPS;
            }
            case GIF: {
                return XSSFRelation.IMAGE_GIF;
            }
            case JPEG: {
                return XSSFRelation.IMAGE_JPEG;
            }
            case PICT: {
                return XSSFRelation.IMAGE_PICT;
            }
            case PNG: {
                return XSSFRelation.IMAGE_PNG;
            }
            case TIFF: {
                return XSSFRelation.IMAGE_TIFF;
            }
            case WMF: {
                return XSSFRelation.IMAGE_WMF;
            }
            case WPG: {
                return XSSFRelation.IMAGE_WPG;
            }
            default: {
                throw new InvalidFormatException("Unsupported picture format " + type);
            }
        }
    }
}
