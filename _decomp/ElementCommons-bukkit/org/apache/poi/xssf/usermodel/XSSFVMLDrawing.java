// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.usermodel;

import com.microsoft.schemas.office.excel.CTClientData;
import com.microsoft.schemas.vml.CTShadow;
import java.math.BigInteger;
import com.microsoft.schemas.office.excel.STObjectType;
import com.microsoft.schemas.office.office.STInsetMode;
import com.microsoft.schemas.vml.CTPath;
import com.microsoft.schemas.office.office.CTIdMap;
import com.microsoft.schemas.office.office.CTShapeLayout;
import com.microsoft.schemas.office.office.STConnectType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import com.microsoft.schemas.vml.STStrokeJoinStyle;
import com.microsoft.schemas.vml.CTGroup;
import com.microsoft.schemas.vml.STExt;
import com.microsoft.schemas.office.office.ShapelayoutDocument;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlCursor;
import com.microsoft.schemas.vml.CTShape;
import com.microsoft.schemas.vml.CTShapetype;
import org.apache.poi.util.ReplacingInputStream;
import java.util.Collections;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.ooxml.POIXMLTypeLoader;
import java.io.InputStream;
import org.apache.xmlbeans.XmlException;
import java.io.IOException;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.schemas.vmldrawing.XmlDocument;
import java.util.regex.Pattern;
import javax.xml.namespace.QName;
import org.apache.poi.ooxml.POIXMLDocumentPart;

public final class XSSFVMLDrawing extends POIXMLDocumentPart
{
    private static final String COMMENT_SHAPE_TYPE_ID = "_x0000_t202";
    public static final QName QNAME_VMLDRAWING;
    private static final Pattern ptrn_shapeId;
    private XmlDocument root;
    private String _shapeTypeId;
    private int _shapeId;
    
    protected XSSFVMLDrawing() {
        this._shapeId = 1024;
        this.newDrawing();
    }
    
    protected XSSFVMLDrawing(final PackagePart part) throws IOException, XmlException {
        super(part);
        this._shapeId = 1024;
        this.read(this.getPackagePart().getInputStream());
    }
    
    public XmlDocument getDocument() {
        return this.root;
    }
    
    protected void read(final InputStream is) throws IOException, XmlException {
        final XmlOptions xopt = new XmlOptions(POIXMLTypeLoader.DEFAULT_XML_OPTIONS);
        xopt.setLoadSubstituteNamespaces(Collections.singletonMap("", XSSFVMLDrawing.QNAME_VMLDRAWING.getNamespaceURI()));
        xopt.setDocumentType(XmlDocument.type);
        this.root = XmlDocument.Factory.parse(new ReplacingInputStream(new ReplacingInputStream(is, "<br>", "<br/>"), " xmlns=\"http://schemas.openxmlformats.org/spreadsheetml/2006/main\"", ""), xopt);
        final XmlCursor cur = this.root.getXml().newCursor();
        try {
            for (boolean found = cur.toFirstChild(); found; found = cur.toNextSibling()) {
                final XmlObject xo = cur.getObject();
                if (xo instanceof CTShapetype) {
                    this._shapeTypeId = ((CTShapetype)xo).getId();
                }
                else if (xo instanceof CTShape) {
                    final CTShape shape = (CTShape)xo;
                    final String id = shape.getId();
                    if (id != null) {
                        final Matcher m = XSSFVMLDrawing.ptrn_shapeId.matcher(id);
                        if (m.find()) {
                            this._shapeId = Math.max(this._shapeId, Integer.parseInt(m.group(1)));
                        }
                    }
                }
            }
        }
        finally {
            cur.dispose();
        }
    }
    
    protected List<XmlObject> getItems() {
        final List<XmlObject> items = new ArrayList<XmlObject>();
        final XmlCursor cur = this.root.getXml().newCursor();
        try {
            for (boolean found = cur.toFirstChild(); found; found = cur.toNextSibling()) {
                items.add(cur.getObject());
            }
        }
        finally {
            cur.dispose();
        }
        return items;
    }
    
    protected void write(final OutputStream out) throws IOException {
        final XmlOptions xopt = new XmlOptions(POIXMLTypeLoader.DEFAULT_XML_OPTIONS);
        xopt.setSaveImplicitNamespaces(Collections.singletonMap("", XSSFVMLDrawing.QNAME_VMLDRAWING.getNamespaceURI()));
        this.root.save(out, xopt);
    }
    
    @Override
    protected void commit() throws IOException {
        final PackagePart part = this.getPackagePart();
        try (final OutputStream out = part.getOutputStream()) {
            this.write(out);
        }
    }
    
    private void newDrawing() {
        this.root = XmlDocument.Factory.newInstance();
        final XmlCursor xml = this.root.addNewXml().newCursor();
        final ShapelayoutDocument layDoc = ShapelayoutDocument.Factory.newInstance();
        final CTShapeLayout layout = layDoc.addNewShapelayout();
        layout.setExt(STExt.EDIT);
        final CTIdMap idmap = layout.addNewIdmap();
        idmap.setExt(STExt.EDIT);
        idmap.setData("1");
        xml.toEndToken();
        final XmlCursor layCur = layDoc.newCursor();
        layCur.copyXmlContents(xml);
        layCur.dispose();
        final CTGroup grp = CTGroup.Factory.newInstance();
        final CTShapetype shapetype = grp.addNewShapetype();
        shapetype.setId(this._shapeTypeId = "_x0000_t202");
        shapetype.setCoordsize("21600,21600");
        shapetype.setSpt(202.0f);
        shapetype.setPath2("m,l,21600r21600,l21600,xe");
        shapetype.addNewStroke().setJoinstyle(STStrokeJoinStyle.MITER);
        final CTPath path = shapetype.addNewPath();
        path.setGradientshapeok(STTrueFalse.T);
        path.setConnecttype(STConnectType.RECT);
        xml.toEndToken();
        final XmlCursor grpCur = grp.newCursor();
        grpCur.copyXmlContents(xml);
        grpCur.dispose();
    }
    
    protected CTShape newCommentShape() {
        final CTGroup grp = CTGroup.Factory.newInstance();
        CTShape shape = grp.addNewShape();
        shape.setId("_x0000_s" + ++this._shapeId);
        shape.setType("#" + this._shapeTypeId);
        shape.setStyle("position:absolute; visibility:hidden");
        shape.setFillcolor("#ffffe1");
        shape.setInsetmode(STInsetMode.AUTO);
        shape.addNewFill().setColor("#ffffe1");
        final CTShadow shadow = shape.addNewShadow();
        shadow.setOn(STTrueFalse.T);
        shadow.setColor("black");
        shadow.setObscured(STTrueFalse.T);
        shape.addNewPath().setConnecttype(STConnectType.NONE);
        shape.addNewTextbox().setStyle("mso-direction-alt:auto");
        final CTClientData cldata = shape.addNewClientData();
        cldata.setObjectType(STObjectType.NOTE);
        cldata.addNewMoveWithCells();
        cldata.addNewSizeWithCells();
        cldata.addNewAnchor().setStringValue("1, 15, 0, 2, 3, 15, 3, 16");
        cldata.addNewAutoFill().setStringValue("False");
        cldata.addNewRow().setBigIntegerValue(BigInteger.valueOf(0L));
        cldata.addNewColumn().setBigIntegerValue(BigInteger.valueOf(0L));
        final XmlCursor xml = this.root.getXml().newCursor();
        xml.toEndToken();
        final XmlCursor grpCur = grp.newCursor();
        grpCur.copyXmlContents(xml);
        xml.toPrevSibling();
        shape = (CTShape)xml.getObject();
        grpCur.dispose();
        xml.dispose();
        return shape;
    }
    
    public CTShape findCommentShape(final int row, final int col) {
        final XmlCursor cur = this.root.getXml().newCursor();
        for (boolean found = cur.toFirstChild(); found; found = cur.toNextSibling()) {
            final XmlObject itm = cur.getObject();
            if (this.matchCommentShape(itm, row, col)) {
                return (CTShape)itm;
            }
        }
        return null;
    }
    
    private boolean matchCommentShape(final XmlObject itm, final int row, final int col) {
        if (!(itm instanceof CTShape)) {
            return false;
        }
        final CTShape sh = (CTShape)itm;
        if (sh.sizeOfClientDataArray() == 0) {
            return false;
        }
        final CTClientData cldata = sh.getClientDataArray(0);
        if (cldata.getObjectType() != STObjectType.NOTE) {
            return false;
        }
        final int crow = cldata.getRowArray(0).intValue();
        final int ccol = cldata.getColumnArray(0).intValue();
        return crow == row && ccol == col;
    }
    
    protected boolean removeCommentShape(final int row, final int col) {
        final XmlCursor cur = this.root.getXml().newCursor();
        for (boolean found = cur.toFirstChild(); found; found = cur.toNextSibling()) {
            final XmlObject itm = cur.getObject();
            if (this.matchCommentShape(itm, row, col)) {
                cur.removeXml();
                return true;
            }
        }
        return false;
    }
    
    static {
        QNAME_VMLDRAWING = new QName("urn:schemas-poi-apache-org:vmldrawing", "xml");
        ptrn_shapeId = Pattern.compile("_x0000_s(\\d+)");
    }
}
