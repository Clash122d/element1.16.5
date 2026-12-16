// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.HashSet;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import java.awt.geom.GeneralPath;
import java.awt.geom.Rectangle2D;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.PDResources;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.Collections;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.util.Matrix;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import java.util.Set;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.fdf.FDFCatalog;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.fdf.FDFDictionary;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.util.Map;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDDocument;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public final class PDAcroForm implements COSObjectable
{
    private static final Log LOG;
    private static final int FLAG_SIGNATURES_EXIST = 1;
    private static final int FLAG_APPEND_ONLY = 2;
    private final PDDocument document;
    private final COSDictionary dictionary;
    private Map<String, PDField> fieldCache;
    private ScriptingHandler scriptingHandler;
    
    public PDAcroForm(final PDDocument doc) {
        this.document = doc;
        (this.dictionary = new COSDictionary()).setItem(COSName.FIELDS, new COSArray());
    }
    
    public PDAcroForm(final PDDocument doc, final COSDictionary form) {
        this.document = doc;
        this.dictionary = form;
    }
    
    PDDocument getDocument() {
        return this.document;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.dictionary;
    }
    
    public void importFDF(final FDFDocument fdf) throws IOException {
        final List<FDFField> fields = fdf.getCatalog().getFDF().getFields();
        if (fields != null) {
            for (final FDFField fdfField : fields) {
                final FDFField field = fdfField;
                final PDField docField = this.getField(fdfField.getPartialFieldName());
                if (docField != null) {
                    docField.importFDF(fdfField);
                }
            }
        }
    }
    
    public FDFDocument exportFDF() throws IOException {
        final FDFDocument fdf = new FDFDocument();
        final FDFCatalog catalog = fdf.getCatalog();
        final FDFDictionary fdfDict = new FDFDictionary();
        catalog.setFDF(fdfDict);
        final List<FDFField> fdfFields = new ArrayList<FDFField>();
        final List<PDField> fields = this.getFields();
        for (final PDField field : fields) {
            fdfFields.add(field.exportFDF());
        }
        fdfDict.setID(this.document.getDocument().getDocumentID());
        if (!fdfFields.isEmpty()) {
            fdfDict.setFields(fdfFields);
        }
        return fdf;
    }
    
    public void flatten() throws IOException {
        if (this.xfaIsDynamic()) {
            PDAcroForm.LOG.warn("Flatten for a dynamix XFA form is not supported");
            return;
        }
        final List<PDField> fields = new ArrayList<PDField>();
        for (final PDField field : this.getFieldTree()) {
            fields.add(field);
        }
        this.flatten(fields, false);
    }
    
    public void flatten(final List<PDField> fields, final boolean refreshAppearances) throws IOException {
        if (fields.isEmpty()) {
            return;
        }
        if (!refreshAppearances && this.getNeedAppearances()) {
            PDAcroForm.LOG.warn("acroForm.getNeedAppearances() returns true, visual field appearances may not have been set");
            PDAcroForm.LOG.warn("call acroForm.refreshAppearances() or use the flatten() method with refreshAppearances parameter");
        }
        if (this.xfaIsDynamic()) {
            PDAcroForm.LOG.warn("Flatten for a dynamix XFA form is not supported");
            return;
        }
        if (refreshAppearances) {
            this.refreshAppearances(fields);
        }
        final Map<COSDictionary, Set<COSDictionary>> pagesWidgetsMap = this.buildPagesWidgetsMap(fields);
        for (final PDPage page : this.document.getPages()) {
            final Set<COSDictionary> widgetsForPageMap = pagesWidgetsMap.get(page.getCOSObject());
            boolean isContentStreamWrapped = false;
            final List<PDAnnotation> annotations = new ArrayList<PDAnnotation>();
            for (final PDAnnotation annotation : page.getAnnotations()) {
                if (widgetsForPageMap == null || !widgetsForPageMap.contains(annotation.getCOSObject())) {
                    annotations.add(annotation);
                }
                else {
                    if (!this.isVisibleAnnotation(annotation)) {
                        continue;
                    }
                    final PDPageContentStream contentStream = new PDPageContentStream(this.document, page, PDPageContentStream.AppendMode.APPEND, true, !isContentStreamWrapped);
                    isContentStreamWrapped = true;
                    final PDAppearanceStream appearanceStream = annotation.getNormalAppearanceStream();
                    final PDFormXObject fieldObject = new PDFormXObject(appearanceStream.getCOSObject());
                    contentStream.saveGraphicsState();
                    final Matrix transformationMatrix = this.resolveTransformationMatrix(annotation, appearanceStream);
                    contentStream.transform(transformationMatrix);
                    contentStream.drawForm(fieldObject);
                    contentStream.restoreGraphicsState();
                    contentStream.close();
                }
            }
            page.setAnnotations(annotations);
        }
        this.removeFields(fields);
        this.dictionary.removeItem(COSName.XFA);
    }
    
    private boolean isVisibleAnnotation(final PDAnnotation annotation) {
        if (annotation.isInvisible() || annotation.isHidden()) {
            return false;
        }
        final PDAppearanceStream normalAppearanceStream = annotation.getNormalAppearanceStream();
        if (normalAppearanceStream == null) {
            return false;
        }
        final PDRectangle bbox = normalAppearanceStream.getBBox();
        return bbox != null && bbox.getWidth() > 0.0f && bbox.getHeight() > 0.0f;
    }
    
    public void refreshAppearances() throws IOException {
        for (final PDField field : this.getFieldTree()) {
            if (field instanceof PDTerminalField) {
                ((PDTerminalField)field).constructAppearances();
            }
        }
    }
    
    public void refreshAppearances(final List<PDField> fields) throws IOException {
        for (final PDField field : fields) {
            if (field instanceof PDTerminalField) {
                ((PDTerminalField)field).constructAppearances();
            }
        }
    }
    
    public List<PDField> getFields() {
        final COSArray cosFields = this.dictionary.getCOSArray(COSName.FIELDS);
        if (cosFields == null) {
            return Collections.emptyList();
        }
        final List<PDField> pdFields = new ArrayList<PDField>();
        for (int i = 0; i < cosFields.size(); ++i) {
            final COSDictionary element = (COSDictionary)cosFields.getObject(i);
            if (element != null) {
                final PDField field = PDField.fromDictionary(this, element, null);
                if (field != null) {
                    pdFields.add(field);
                }
            }
        }
        return new COSArrayList<PDField>(pdFields, cosFields);
    }
    
    public void setFields(final List<PDField> fields) {
        this.dictionary.setItem(COSName.FIELDS, COSArrayList.converterToCOSArray(fields));
    }
    
    public Iterator<PDField> getFieldIterator() {
        return new PDFieldTree(this).iterator();
    }
    
    public PDFieldTree getFieldTree() {
        return new PDFieldTree(this);
    }
    
    public void setCacheFields(final boolean cache) {
        if (cache) {
            this.fieldCache = new HashMap<String, PDField>();
            for (final PDField field : this.getFieldTree()) {
                this.fieldCache.put(field.getFullyQualifiedName(), field);
            }
        }
        else {
            this.fieldCache = null;
        }
    }
    
    public boolean isCachingFields() {
        return this.fieldCache != null;
    }
    
    public PDField getField(final String fullyQualifiedName) {
        if (this.fieldCache != null) {
            return this.fieldCache.get(fullyQualifiedName);
        }
        for (final PDField field : this.getFieldTree()) {
            if (field.getFullyQualifiedName().equals(fullyQualifiedName)) {
                return field;
            }
        }
        return null;
    }
    
    public String getDefaultAppearance() {
        return this.dictionary.getString(COSName.DA, "");
    }
    
    public void setDefaultAppearance(final String daValue) {
        this.dictionary.setString(COSName.DA, daValue);
    }
    
    public boolean getNeedAppearances() {
        return this.dictionary.getBoolean(COSName.NEED_APPEARANCES, false);
    }
    
    public void setNeedAppearances(final Boolean value) {
        this.dictionary.setBoolean(COSName.NEED_APPEARANCES, value);
    }
    
    public PDResources getDefaultResources() {
        PDResources retval = null;
        final COSBase base = this.dictionary.getDictionaryObject(COSName.DR);
        if (base instanceof COSDictionary) {
            retval = new PDResources((COSDictionary)base, this.document.getResourceCache());
        }
        return retval;
    }
    
    public void setDefaultResources(final PDResources dr) {
        this.dictionary.setItem(COSName.DR, dr);
    }
    
    public boolean hasXFA() {
        return this.dictionary.containsKey(COSName.XFA);
    }
    
    public boolean xfaIsDynamic() {
        return this.hasXFA() && this.getFields().isEmpty();
    }
    
    public PDXFAResource getXFA() {
        PDXFAResource xfa = null;
        final COSBase base = this.dictionary.getDictionaryObject(COSName.XFA);
        if (base != null) {
            xfa = new PDXFAResource(base);
        }
        return xfa;
    }
    
    public void setXFA(final PDXFAResource xfa) {
        this.dictionary.setItem(COSName.XFA, xfa);
    }
    
    public int getQ() {
        int retval = 0;
        final COSNumber number = (COSNumber)this.dictionary.getDictionaryObject(COSName.Q);
        if (number != null) {
            retval = number.intValue();
        }
        return retval;
    }
    
    public void setQ(final int q) {
        this.dictionary.setInt(COSName.Q, q);
    }
    
    public boolean isSignaturesExist() {
        return this.dictionary.getFlag(COSName.SIG_FLAGS, 1);
    }
    
    public void setSignaturesExist(final boolean signaturesExist) {
        this.dictionary.setFlag(COSName.SIG_FLAGS, 1, signaturesExist);
    }
    
    public boolean isAppendOnly() {
        return this.dictionary.getFlag(COSName.SIG_FLAGS, 2);
    }
    
    public void setAppendOnly(final boolean appendOnly) {
        this.dictionary.setFlag(COSName.SIG_FLAGS, 2, appendOnly);
    }
    
    public ScriptingHandler getScriptingHandler() {
        return this.scriptingHandler;
    }
    
    public void setScriptingHandler(final ScriptingHandler scriptingHandler) {
        this.scriptingHandler = scriptingHandler;
    }
    
    private Matrix resolveTransformationMatrix(final PDAnnotation annotation, final PDAppearanceStream appearanceStream) {
        final Rectangle2D transformedAppearanceBox = this.getTransformedAppearanceBBox(appearanceStream);
        final PDRectangle annotationRect = annotation.getRectangle();
        final Matrix transformationMatrix = new Matrix();
        transformationMatrix.translate((float)(annotationRect.getLowerLeftX() - transformedAppearanceBox.getX()), (float)(annotationRect.getLowerLeftY() - transformedAppearanceBox.getY()));
        transformationMatrix.scale((float)(annotationRect.getWidth() / transformedAppearanceBox.getWidth()), (float)(annotationRect.getHeight() / transformedAppearanceBox.getHeight()));
        return transformationMatrix;
    }
    
    private Rectangle2D getTransformedAppearanceBBox(final PDAppearanceStream appearanceStream) {
        final Matrix appearanceStreamMatrix = appearanceStream.getMatrix();
        final PDRectangle appearanceStreamBBox = appearanceStream.getBBox();
        final GeneralPath transformedAppearanceBox = appearanceStreamBBox.transform(appearanceStreamMatrix);
        return transformedAppearanceBox.getBounds2D();
    }
    
    private Map<COSDictionary, Set<COSDictionary>> buildPagesWidgetsMap(final List<PDField> fields) throws IOException {
        final Map<COSDictionary, Set<COSDictionary>> pagesAnnotationsMap = new HashMap<COSDictionary, Set<COSDictionary>>();
        boolean hasMissingPageRef = false;
        for (final PDField field : fields) {
            final List<PDAnnotationWidget> widgets = field.getWidgets();
            for (final PDAnnotationWidget widget : widgets) {
                final PDPage page = widget.getPage();
                if (page != null) {
                    this.fillPagesAnnotationMap(pagesAnnotationsMap, page, widget);
                }
                else {
                    hasMissingPageRef = true;
                }
            }
        }
        if (!hasMissingPageRef) {
            return pagesAnnotationsMap;
        }
        PDAcroForm.LOG.warn("There has been a widget with a missing page reference, will check all page annotations");
        for (final PDPage page2 : this.document.getPages()) {
            for (final PDAnnotation annotation : page2.getAnnotations()) {
                if (annotation instanceof PDAnnotationWidget) {
                    this.fillPagesAnnotationMap(pagesAnnotationsMap, page2, (PDAnnotationWidget)annotation);
                }
            }
        }
        return pagesAnnotationsMap;
    }
    
    private void fillPagesAnnotationMap(final Map<COSDictionary, Set<COSDictionary>> pagesAnnotationsMap, final PDPage page, final PDAnnotationWidget widget) {
        if (pagesAnnotationsMap.get(page.getCOSObject()) == null) {
            final Set<COSDictionary> widgetsForPage = new HashSet<COSDictionary>();
            widgetsForPage.add(widget.getCOSObject());
            pagesAnnotationsMap.put(page.getCOSObject(), widgetsForPage);
        }
        else {
            final Set<COSDictionary> widgetsForPage = pagesAnnotationsMap.get(page.getCOSObject());
            widgetsForPage.add(widget.getCOSObject());
        }
    }
    
    private void removeFields(final List<PDField> fields) {
        for (final PDField field : fields) {
            COSArray array;
            if (field.getParent() == null) {
                array = (COSArray)this.dictionary.getDictionaryObject(COSName.FIELDS);
            }
            else {
                array = (COSArray)field.getParent().getCOSObject().getDictionaryObject(COSName.KIDS);
            }
            array.removeObject(field.getCOSObject());
        }
    }
    
    static {
        LOG = LogFactory.getLog(PDAcroForm.class);
    }
}
