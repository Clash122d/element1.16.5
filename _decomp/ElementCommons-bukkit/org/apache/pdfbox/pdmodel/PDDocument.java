// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import java.awt.image.WritableRaster;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.graphics.color.PDDeviceRGB;
import java.awt.image.Raster;
import java.awt.Point;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandler;
import org.apache.pdfbox.pdmodel.encryption.SecurityHandlerFactory;
import org.apache.pdfbox.pdmodel.encryption.ProtectionPolicy;
import java.util.Arrays;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.ExternalSigningSupport;
import org.apache.pdfbox.pdfwriter.COSWriter;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import org.apache.pdfbox.io.RandomAccessBuffer;
import org.apache.pdfbox.pdfparser.PDFParser;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.io.RandomAccessBufferedFileInputStream;
import java.io.InputStream;
import java.io.File;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSObject;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SignatureOptions;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import java.io.IOException;
import org.apache.pdfbox.io.ScratchFile;
import java.util.HashSet;
import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SigningSupport;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.SignatureInterface;
import org.apache.fontbox.ttf.TrueTypeFont;
import org.apache.pdfbox.pdmodel.font.PDFont;
import java.util.Set;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;
import org.apache.pdfbox.cos.COSDocument;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.io.Closeable;

public class PDDocument implements Closeable
{
    private static final int[] RESERVE_BYTE_RANGE;
    private static final Log LOG;
    private final COSDocument document;
    private PDDocumentInformation documentInformation;
    private PDDocumentCatalog documentCatalog;
    private PDEncryption encryption;
    private boolean allSecurityToBeRemoved;
    private Long documentId;
    private final RandomAccessRead pdfSource;
    private AccessPermission accessPermission;
    private final Set<PDFont> fontsToSubset;
    private final Set<TrueTypeFont> fontsToClose;
    private SignatureInterface signInterface;
    private SigningSupport signingSupport;
    private ResourceCache resourceCache;
    private boolean signatureAdded;
    
    public PDDocument() {
        this(MemoryUsageSetting.setupMainMemoryOnly());
    }
    
    public PDDocument(final MemoryUsageSetting memUsageSetting) {
        this.fontsToSubset = new HashSet<PDFont>();
        this.fontsToClose = new HashSet<TrueTypeFont>();
        this.resourceCache = new DefaultResourceCache();
        this.signatureAdded = false;
        ScratchFile scratchFile = null;
        try {
            scratchFile = new ScratchFile(memUsageSetting);
        }
        catch (final IOException ioe) {
            PDDocument.LOG.warn("Error initializing scratch file: " + ioe.getMessage() + ". Fall back to main memory usage only.");
            try {
                scratchFile = new ScratchFile(MemoryUsageSetting.setupMainMemoryOnly());
            }
            catch (final IOException ex) {}
        }
        this.document = new COSDocument(scratchFile);
        this.pdfSource = null;
        final COSDictionary trailer = new COSDictionary();
        this.document.setTrailer(trailer);
        final COSDictionary rootDictionary = new COSDictionary();
        trailer.setItem(COSName.ROOT, rootDictionary);
        rootDictionary.setItem(COSName.TYPE, COSName.CATALOG);
        rootDictionary.setItem(COSName.VERSION, COSName.getPDFName("1.4"));
        final COSDictionary pages = new COSDictionary();
        rootDictionary.setItem(COSName.PAGES, pages);
        pages.setItem(COSName.TYPE, COSName.PAGES);
        final COSArray kidsArray = new COSArray();
        pages.setItem(COSName.KIDS, kidsArray);
        pages.setItem(COSName.COUNT, COSInteger.ZERO);
    }
    
    public PDDocument(final COSDocument doc) {
        this(doc, null);
    }
    
    public PDDocument(final COSDocument doc, final RandomAccessRead source) {
        this(doc, source, null);
    }
    
    public PDDocument(final COSDocument doc, final RandomAccessRead source, final AccessPermission permission) {
        this.fontsToSubset = new HashSet<PDFont>();
        this.fontsToClose = new HashSet<TrueTypeFont>();
        this.resourceCache = new DefaultResourceCache();
        this.signatureAdded = false;
        this.document = doc;
        this.pdfSource = source;
        this.accessPermission = permission;
    }
    
    public void addPage(final PDPage page) {
        this.getPages().add(page);
    }
    
    public void addSignature(final PDSignature sigObject) throws IOException {
        this.addSignature(sigObject, new SignatureOptions());
    }
    
    public void addSignature(final PDSignature sigObject, final SignatureOptions options) throws IOException {
        this.addSignature(sigObject, null, options);
    }
    
    public void addSignature(final PDSignature sigObject, final SignatureInterface signatureInterface) throws IOException {
        this.addSignature(sigObject, signatureInterface, new SignatureOptions());
    }
    
    public void addSignature(final PDSignature sigObject, final SignatureInterface signatureInterface, final SignatureOptions options) throws IOException {
        if (this.signatureAdded) {
            throw new IllegalStateException("Only one signature may be added in a document");
        }
        this.signatureAdded = true;
        final int preferredSignatureSize = options.getPreferredSignatureSize();
        if (preferredSignatureSize > 0) {
            sigObject.setContents(new byte[preferredSignatureSize]);
        }
        else {
            sigObject.setContents(new byte[9472]);
        }
        sigObject.setByteRange(PDDocument.RESERVE_BYTE_RANGE);
        this.signInterface = signatureInterface;
        final int pageCount = this.getNumberOfPages();
        if (pageCount == 0) {
            throw new IllegalStateException("Cannot sign an empty document");
        }
        final int startIndex = Math.min(Math.max(options.getPage(), 0), pageCount - 1);
        final PDPage page = this.getPage(startIndex);
        final PDDocumentCatalog catalog = this.getDocumentCatalog();
        PDAcroForm acroForm = catalog.getAcroForm();
        catalog.getCOSObject().setNeedToBeUpdated(true);
        if (acroForm == null) {
            acroForm = new PDAcroForm(this);
            catalog.setAcroForm(acroForm);
        }
        else {
            acroForm.getCOSObject().setNeedToBeUpdated(true);
        }
        PDSignatureField signatureField = null;
        if (!(acroForm.getCOSObject().getDictionaryObject(COSName.FIELDS) instanceof COSArray)) {
            acroForm.getCOSObject().setItem(COSName.FIELDS, new COSArray());
        }
        else {
            final COSArray fieldArray = (COSArray)acroForm.getCOSObject().getDictionaryObject(COSName.FIELDS);
            fieldArray.setNeedToBeUpdated(true);
            signatureField = this.findSignatureField(acroForm.getFieldIterator(), sigObject);
        }
        if (signatureField == null) {
            signatureField = new PDSignatureField(acroForm);
            signatureField.setValue(sigObject);
            signatureField.getWidgets().get(0).setPage(page);
        }
        else {
            sigObject.getCOSObject().setNeedToBeUpdated(true);
        }
        signatureField.getWidgets().get(0).setPrinted(true);
        final List<PDField> acroFormFields = acroForm.getFields();
        acroForm.getCOSObject().setDirect(true);
        acroForm.setSignaturesExist(true);
        acroForm.setAppendOnly(true);
        final boolean checkFields = this.checkSignatureField(acroForm.getFieldIterator(), signatureField);
        if (checkFields) {
            signatureField.getCOSObject().setNeedToBeUpdated(true);
        }
        else {
            acroFormFields.add(signatureField);
        }
        final COSDocument visualSignature = options.getVisualSignature();
        if (visualSignature == null) {
            this.prepareNonVisibleSignature(signatureField);
            return;
        }
        this.prepareVisibleSignature(signatureField, acroForm, visualSignature);
        final List<PDAnnotation> annotations = page.getAnnotations();
        page.setAnnotations(annotations);
        if (!(annotations instanceof COSArrayList) || !(acroFormFields instanceof COSArrayList) || !((COSArrayList)annotations).toList().equals(((COSArrayList)acroFormFields).toList()) || !checkFields) {
            final PDAnnotationWidget widget = signatureField.getWidgets().get(0);
            if (this.checkSignatureAnnotation(annotations, widget)) {
                widget.getCOSObject().setNeedToBeUpdated(true);
            }
            else {
                annotations.add(widget);
            }
        }
        page.getCOSObject().setNeedToBeUpdated(true);
    }
    
    private PDSignatureField findSignatureField(final Iterator<PDField> fieldIterator, final PDSignature sigObject) {
        PDSignatureField signatureField = null;
        while (fieldIterator.hasNext()) {
            final PDField pdField = fieldIterator.next();
            if (pdField instanceof PDSignatureField) {
                final PDSignature signature = ((PDSignatureField)pdField).getSignature();
                if (signature == null || !signature.getCOSObject().equals(sigObject.getCOSObject())) {
                    continue;
                }
                signatureField = (PDSignatureField)pdField;
            }
        }
        return signatureField;
    }
    
    private boolean checkSignatureField(final Iterator<PDField> fieldIterator, final PDSignatureField signatureField) {
        while (fieldIterator.hasNext()) {
            final PDField field = fieldIterator.next();
            if (field instanceof PDSignatureField && field.getCOSObject().equals(signatureField.getCOSObject())) {
                return true;
            }
        }
        return false;
    }
    
    private boolean checkSignatureAnnotation(final List<PDAnnotation> annotations, final PDAnnotationWidget widget) {
        for (final PDAnnotation annotation : annotations) {
            if (annotation.getCOSObject().equals(widget.getCOSObject())) {
                return true;
            }
        }
        return false;
    }
    
    private void prepareVisibleSignature(final PDSignatureField signatureField, final PDAcroForm acroForm, final COSDocument visualSignature) {
        boolean annotNotFound = true;
        boolean sigFieldNotFound = true;
        for (final COSObject cosObject : visualSignature.getObjects()) {
            if (!annotNotFound && !sigFieldNotFound) {
                break;
            }
            final COSBase base = cosObject.getObject();
            if (!(base instanceof COSDictionary)) {
                continue;
            }
            final COSDictionary cosBaseDict = (COSDictionary)base;
            final COSBase type = cosBaseDict.getDictionaryObject(COSName.TYPE);
            if (annotNotFound && COSName.ANNOT.equals(type)) {
                this.assignSignatureRectangle(signatureField, cosBaseDict);
                annotNotFound = false;
            }
            final COSBase fieldType = cosBaseDict.getDictionaryObject(COSName.FT);
            final COSBase apDict = cosBaseDict.getDictionaryObject(COSName.AP);
            if (!sigFieldNotFound || !COSName.SIG.equals(fieldType) || !(apDict instanceof COSDictionary)) {
                continue;
            }
            this.assignAppearanceDictionary(signatureField, (COSDictionary)apDict);
            this.assignAcroFormDefaultResource(acroForm, cosBaseDict);
            sigFieldNotFound = false;
        }
        if (annotNotFound || sigFieldNotFound) {
            throw new IllegalArgumentException("Template is missing required objects");
        }
    }
    
    private void assignSignatureRectangle(final PDSignatureField signatureField, final COSDictionary annotDict) {
        final COSArray rectArray = (COSArray)annotDict.getDictionaryObject(COSName.RECT);
        final PDRectangle rect = new PDRectangle(rectArray);
        final PDRectangle existingRectangle = signatureField.getWidgets().get(0).getRectangle();
        if (existingRectangle == null || existingRectangle.getCOSArray().size() != 4) {
            signatureField.getWidgets().get(0).setRectangle(rect);
        }
    }
    
    private void assignAppearanceDictionary(final PDSignatureField signatureField, final COSDictionary apDict) {
        final PDAppearanceDictionary ap = new PDAppearanceDictionary(apDict);
        apDict.setDirect(true);
        signatureField.getWidgets().get(0).setAppearance(ap);
    }
    
    private void assignAcroFormDefaultResource(final PDAcroForm acroForm, final COSDictionary newDict) {
        final COSBase newBase = newDict.getDictionaryObject(COSName.DR);
        if (newBase instanceof COSDictionary) {
            final COSDictionary newDR = (COSDictionary)newBase;
            final PDResources defaultResources = acroForm.getDefaultResources();
            if (defaultResources == null) {
                acroForm.getCOSObject().setItem(COSName.DR, newDR);
                newDR.setDirect(true);
                newDR.setNeedToBeUpdated(true);
            }
            else {
                final COSDictionary oldDR = defaultResources.getCOSObject();
                final COSBase newXObjectBase = newDR.getItem(COSName.XOBJECT);
                final COSBase oldXObjectBase = oldDR.getItem(COSName.XOBJECT);
                if (newXObjectBase instanceof COSDictionary && oldXObjectBase instanceof COSDictionary) {
                    ((COSDictionary)oldXObjectBase).addAll((COSDictionary)newXObjectBase);
                    oldDR.setNeedToBeUpdated(true);
                }
            }
        }
    }
    
    private void prepareNonVisibleSignature(final PDSignatureField signatureField) {
        signatureField.getWidgets().get(0).setRectangle(new PDRectangle());
        final PDAppearanceDictionary appearanceDictionary = new PDAppearanceDictionary();
        final PDAppearanceStream appearanceStream = new PDAppearanceStream(this);
        appearanceStream.setBBox(new PDRectangle());
        appearanceDictionary.setNormalAppearance(appearanceStream);
        signatureField.getWidgets().get(0).setAppearance(appearanceDictionary);
    }
    
    @Deprecated
    public void addSignatureField(final List<PDSignatureField> sigFields, final SignatureInterface signatureInterface, final SignatureOptions options) throws IOException {
        final PDDocumentCatalog catalog = this.getDocumentCatalog();
        catalog.getCOSObject().setNeedToBeUpdated(true);
        PDAcroForm acroForm = catalog.getAcroForm();
        if (acroForm == null) {
            acroForm = new PDAcroForm(this);
            catalog.setAcroForm(acroForm);
        }
        final COSDictionary acroFormDict = acroForm.getCOSObject();
        acroFormDict.setDirect(true);
        acroFormDict.setNeedToBeUpdated(true);
        if (!acroForm.isSignaturesExist()) {
            acroForm.setSignaturesExist(true);
        }
        final List<PDField> acroformFields = acroForm.getFields();
        for (final PDSignatureField sigField : sigFields) {
            sigField.getCOSObject().setNeedToBeUpdated(true);
            final boolean checkSignatureField = this.checkSignatureField(acroForm.getFieldIterator(), sigField);
            if (checkSignatureField) {
                sigField.getCOSObject().setNeedToBeUpdated(true);
            }
            else {
                acroformFields.add(sigField);
            }
            if (sigField.getSignature() != null) {
                sigField.getCOSObject().setNeedToBeUpdated(true);
                if (options == null) {}
                this.addSignature(sigField.getSignature(), signatureInterface, options);
            }
        }
    }
    
    public void removePage(final PDPage page) {
        this.getPages().remove(page);
    }
    
    public void removePage(final int pageNumber) {
        this.getPages().remove(pageNumber);
    }
    
    public PDPage importPage(final PDPage page) throws IOException {
        final PDPage importedPage = new PDPage(new COSDictionary(page.getCOSObject()), this.resourceCache);
        final PDStream dest = new PDStream(this, page.getContents(), COSName.FLATE_DECODE);
        importedPage.setContents(dest);
        this.addPage(importedPage);
        importedPage.setCropBox(page.getCropBox());
        importedPage.setMediaBox(page.getMediaBox());
        importedPage.setRotation(page.getRotation());
        if (page.getResources() != null && !page.getCOSObject().containsKey(COSName.RESOURCES)) {
            PDDocument.LOG.warn("inherited resources of source document are not imported to destination page");
            PDDocument.LOG.warn("call importedPage.setResources(page.getResources()) to do this");
        }
        return importedPage;
    }
    
    public COSDocument getDocument() {
        return this.document;
    }
    
    public PDDocumentInformation getDocumentInformation() {
        if (this.documentInformation == null) {
            final COSDictionary trailer = this.document.getTrailer();
            COSDictionary infoDic = trailer.getCOSDictionary(COSName.INFO);
            if (infoDic == null) {
                infoDic = new COSDictionary();
                trailer.setItem(COSName.INFO, infoDic);
            }
            this.documentInformation = new PDDocumentInformation(infoDic);
        }
        return this.documentInformation;
    }
    
    public void setDocumentInformation(final PDDocumentInformation info) {
        this.documentInformation = info;
        this.document.getTrailer().setItem(COSName.INFO, info.getCOSObject());
    }
    
    public PDDocumentCatalog getDocumentCatalog() {
        if (this.documentCatalog == null) {
            final COSDictionary trailer = this.document.getTrailer();
            final COSBase dictionary = trailer.getDictionaryObject(COSName.ROOT);
            if (dictionary instanceof COSDictionary) {
                this.documentCatalog = new PDDocumentCatalog(this, (COSDictionary)dictionary);
            }
            else {
                this.documentCatalog = new PDDocumentCatalog(this);
            }
        }
        return this.documentCatalog;
    }
    
    public boolean isEncrypted() {
        return this.document.isEncrypted();
    }
    
    public PDEncryption getEncryption() {
        if (this.encryption == null && this.isEncrypted()) {
            this.encryption = new PDEncryption(this.document.getEncryptionDictionary());
        }
        return this.encryption;
    }
    
    public void setEncryptionDictionary(final PDEncryption encryption) throws IOException {
        this.encryption = encryption;
    }
    
    public PDSignature getLastSignatureDictionary() throws IOException {
        final List<PDSignature> signatureDictionaries = this.getSignatureDictionaries();
        final int size = signatureDictionaries.size();
        if (size > 0) {
            return signatureDictionaries.get(size - 1);
        }
        return null;
    }
    
    public List<PDSignatureField> getSignatureFields() throws IOException {
        final List<PDSignatureField> fields = new ArrayList<PDSignatureField>();
        final PDAcroForm acroForm = this.getDocumentCatalog().getAcroForm();
        if (acroForm != null) {
            for (final PDField field : acroForm.getFieldTree()) {
                if (field instanceof PDSignatureField) {
                    fields.add((PDSignatureField)field);
                }
            }
        }
        return fields;
    }
    
    public List<PDSignature> getSignatureDictionaries() throws IOException {
        final List<PDSignature> signatures = new ArrayList<PDSignature>();
        for (final PDSignatureField field : this.getSignatureFields()) {
            final COSBase value = field.getCOSObject().getDictionaryObject(COSName.V);
            if (value != null) {
                signatures.add(new PDSignature((COSDictionary)value));
            }
        }
        return signatures;
    }
    
    public void registerTrueTypeFontForClosing(final TrueTypeFont ttf) {
        this.fontsToClose.add(ttf);
    }
    
    Set<PDFont> getFontsToSubset() {
        return this.fontsToSubset;
    }
    
    public static PDDocument load(final File file) throws IOException {
        return load(file, "", MemoryUsageSetting.setupMainMemoryOnly());
    }
    
    public static PDDocument load(final File file, final MemoryUsageSetting memUsageSetting) throws IOException {
        return load(file, "", null, null, memUsageSetting);
    }
    
    public static PDDocument load(final File file, final String password) throws IOException {
        return load(file, password, null, null, MemoryUsageSetting.setupMainMemoryOnly());
    }
    
    public static PDDocument load(final File file, final String password, final MemoryUsageSetting memUsageSetting) throws IOException {
        return load(file, password, null, null, memUsageSetting);
    }
    
    public static PDDocument load(final File file, final String password, final InputStream keyStore, final String alias) throws IOException {
        return load(file, password, keyStore, alias, MemoryUsageSetting.setupMainMemoryOnly());
    }
    
    public static PDDocument load(final File file, final String password, final InputStream keyStore, final String alias, final MemoryUsageSetting memUsageSetting) throws IOException {
        final RandomAccessBufferedFileInputStream raFile = new RandomAccessBufferedFileInputStream(file);
        try {
            return load(raFile, password, keyStore, alias, memUsageSetting);
        }
        catch (final IOException ioe) {
            IOUtils.closeQuietly(raFile);
            throw ioe;
        }
    }
    
    private static PDDocument load(final RandomAccessBufferedFileInputStream raFile, final String password, final InputStream keyStore, final String alias, final MemoryUsageSetting memUsageSetting) throws IOException {
        final ScratchFile scratchFile = new ScratchFile(memUsageSetting);
        try {
            final PDFParser parser = new PDFParser(raFile, password, keyStore, alias, scratchFile);
            parser.parse();
            return parser.getPDDocument();
        }
        catch (final IOException ioe) {
            IOUtils.closeQuietly(scratchFile);
            throw ioe;
        }
    }
    
    public static PDDocument load(final InputStream input) throws IOException {
        return load(input, "", null, null, MemoryUsageSetting.setupMainMemoryOnly());
    }
    
    public static PDDocument load(final InputStream input, final MemoryUsageSetting memUsageSetting) throws IOException {
        return load(input, "", null, null, memUsageSetting);
    }
    
    public static PDDocument load(final InputStream input, final String password) throws IOException {
        return load(input, password, null, null, MemoryUsageSetting.setupMainMemoryOnly());
    }
    
    public static PDDocument load(final InputStream input, final String password, final InputStream keyStore, final String alias) throws IOException {
        return load(input, password, keyStore, alias, MemoryUsageSetting.setupMainMemoryOnly());
    }
    
    public static PDDocument load(final InputStream input, final String password, final MemoryUsageSetting memUsageSetting) throws IOException {
        return load(input, password, null, null, memUsageSetting);
    }
    
    public static PDDocument load(final InputStream input, final String password, final InputStream keyStore, final String alias, final MemoryUsageSetting memUsageSetting) throws IOException {
        final ScratchFile scratchFile = new ScratchFile(memUsageSetting);
        try {
            final RandomAccessRead source = scratchFile.createBuffer(input);
            final PDFParser parser = new PDFParser(source, password, keyStore, alias, scratchFile);
            parser.parse();
            return parser.getPDDocument();
        }
        catch (final IOException ioe) {
            IOUtils.closeQuietly(scratchFile);
            throw ioe;
        }
    }
    
    public static PDDocument load(final byte[] input) throws IOException {
        return load(input, "");
    }
    
    public static PDDocument load(final byte[] input, final String password) throws IOException {
        return load(input, password, null, null);
    }
    
    public static PDDocument load(final byte[] input, final String password, final InputStream keyStore, final String alias) throws IOException {
        return load(input, password, keyStore, alias, MemoryUsageSetting.setupMainMemoryOnly());
    }
    
    public static PDDocument load(final byte[] input, final String password, final InputStream keyStore, final String alias, final MemoryUsageSetting memUsageSetting) throws IOException {
        final ScratchFile scratchFile = new ScratchFile(memUsageSetting);
        final RandomAccessRead source = new RandomAccessBuffer(input);
        final PDFParser parser = new PDFParser(source, password, keyStore, alias, scratchFile);
        parser.parse();
        return parser.getPDDocument();
    }
    
    public void save(final String fileName) throws IOException {
        this.save(new File(fileName));
    }
    
    public void save(final File file) throws IOException {
        this.save(new BufferedOutputStream(new FileOutputStream(file)));
    }
    
    public void save(final OutputStream output) throws IOException {
        if (this.document.isClosed()) {
            throw new IOException("Cannot save a document which has been closed");
        }
        for (final PDFont font : this.fontsToSubset) {
            font.subset();
        }
        this.fontsToSubset.clear();
        final COSWriter writer = new COSWriter(output);
        try {
            writer.write(this);
        }
        finally {
            writer.close();
        }
    }
    
    public void saveIncremental(final OutputStream output) throws IOException {
        COSWriter writer = null;
        try {
            if (this.pdfSource == null) {
                throw new IllegalStateException("document was not loaded from a file or a stream");
            }
            writer = new COSWriter(output, this.pdfSource);
            writer.write(this, this.signInterface);
        }
        finally {
            if (writer != null) {
                writer.close();
            }
        }
    }
    
    public void saveIncremental(final OutputStream output, final Set<COSDictionary> objectsToWrite) throws IOException {
        if (this.pdfSource == null) {
            throw new IllegalStateException("document was not loaded from a file or a stream");
        }
        COSWriter writer = null;
        try {
            writer = new COSWriter(output, this.pdfSource, objectsToWrite);
            writer.write(this, this.signInterface);
        }
        finally {
            if (writer != null) {
                writer.close();
            }
        }
    }
    
    public ExternalSigningSupport saveIncrementalForExternalSigning(final OutputStream output) throws IOException {
        if (this.pdfSource == null) {
            throw new IllegalStateException("document was not loaded from a file or a stream");
        }
        PDSignature foundSignature = null;
        final Iterator<PDSignature> iterator = this.getSignatureDictionaries().iterator();
        while (iterator.hasNext()) {
            final PDSignature sig = foundSignature = iterator.next();
            if (sig.getCOSObject().isNeedToBeUpdated()) {
                break;
            }
        }
        final int[] byteRange = foundSignature.getByteRange();
        if (!Arrays.equals(byteRange, PDDocument.RESERVE_BYTE_RANGE)) {
            throw new IllegalStateException("signature reserve byte range has been changed after addSignature(), please set the byte range that existed after addSignature()");
        }
        final COSWriter writer = new COSWriter(output, this.pdfSource);
        writer.write(this);
        return this.signingSupport = new SigningSupport(writer);
    }
    
    public PDPage getPage(final int pageIndex) {
        return this.getDocumentCatalog().getPages().get(pageIndex);
    }
    
    public PDPageTree getPages() {
        return this.getDocumentCatalog().getPages();
    }
    
    public int getNumberOfPages() {
        return this.getDocumentCatalog().getPages().getCount();
    }
    
    @Override
    public void close() throws IOException {
        if (!this.document.isClosed()) {
            IOException firstException = null;
            if (this.signingSupport != null) {
                firstException = IOUtils.closeAndLogException(this.signingSupport, PDDocument.LOG, "SigningSupport", firstException);
            }
            firstException = IOUtils.closeAndLogException(this.document, PDDocument.LOG, "COSDocument", firstException);
            if (this.pdfSource != null) {
                firstException = IOUtils.closeAndLogException(this.pdfSource, PDDocument.LOG, "RandomAccessRead pdfSource", firstException);
            }
            for (final TrueTypeFont ttf : this.fontsToClose) {
                firstException = IOUtils.closeAndLogException(ttf, PDDocument.LOG, "TrueTypeFont", firstException);
            }
            if (firstException != null) {
                throw firstException;
            }
        }
    }
    
    public void protect(final ProtectionPolicy policy) throws IOException {
        if (this.isAllSecurityToBeRemoved()) {
            PDDocument.LOG.warn("do not call setAllSecurityToBeRemoved(true) before calling protect(), as protect() implies setAllSecurityToBeRemoved(false)");
            this.setAllSecurityToBeRemoved(false);
        }
        if (!this.isEncrypted()) {
            this.encryption = new PDEncryption();
        }
        final SecurityHandler securityHandler = SecurityHandlerFactory.INSTANCE.newSecurityHandlerForPolicy(policy);
        if (securityHandler == null) {
            throw new IOException("No security handler for policy " + policy);
        }
        this.getEncryption().setSecurityHandler(securityHandler);
    }
    
    public AccessPermission getCurrentAccessPermission() {
        if (this.accessPermission == null) {
            this.accessPermission = AccessPermission.getOwnerAccessPermission();
        }
        return this.accessPermission;
    }
    
    public boolean isAllSecurityToBeRemoved() {
        return this.allSecurityToBeRemoved;
    }
    
    public void setAllSecurityToBeRemoved(final boolean removeAllSecurity) {
        this.allSecurityToBeRemoved = removeAllSecurity;
    }
    
    public Long getDocumentId() {
        return this.documentId;
    }
    
    public void setDocumentId(final Long docId) {
        this.documentId = docId;
    }
    
    public float getVersion() {
        final float headerVersionFloat = this.getDocument().getVersion();
        if (headerVersionFloat >= 1.4f) {
            final String catalogVersion = this.getDocumentCatalog().getVersion();
            float catalogVersionFloat = -1.0f;
            if (catalogVersion != null) {
                try {
                    catalogVersionFloat = Float.parseFloat(catalogVersion);
                }
                catch (final NumberFormatException exception) {
                    PDDocument.LOG.error("Can't extract the version number of the document catalog.", exception);
                }
            }
            return Math.max(catalogVersionFloat, headerVersionFloat);
        }
        return headerVersionFloat;
    }
    
    public void setVersion(final float newVersion) {
        final float currentVersion = this.getVersion();
        if (newVersion == currentVersion) {
            return;
        }
        if (newVersion < currentVersion) {
            PDDocument.LOG.error("It's not allowed to downgrade the version of a pdf.");
            return;
        }
        if (this.getDocument().getVersion() >= 1.4f) {
            this.getDocumentCatalog().setVersion(Float.toString(newVersion));
        }
        else {
            this.getDocument().setVersion(newVersion);
        }
    }
    
    public ResourceCache getResourceCache() {
        return this.resourceCache;
    }
    
    public void setResourceCache(final ResourceCache resourceCache) {
        this.resourceCache = resourceCache;
    }
    
    static {
        RESERVE_BYTE_RANGE = new int[] { 0, 1000000000, 1000000000, 1000000000 };
        LOG = LogFactory.getLog(PDDocument.class);
        try {
            final WritableRaster raster = Raster.createBandedRaster(0, 1, 1, 3, new Point(0, 0));
            PDDeviceRGB.INSTANCE.toRGBImage(raster);
        }
        catch (final IOException ex) {
            PDDocument.LOG.debug("voodoo error", ex);
        }
        try {
            COSNumber.get("0");
            COSNumber.get("1");
        }
        catch (final IOException ex2) {}
    }
}
