// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.multipdf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.graphics.color.PDOutputIntent;
import java.util.LinkedHashMap;
import org.apache.pdfbox.pdmodel.common.PDNameTreeNode;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement;
import org.apache.pdfbox.pdmodel.PDStructureElementNameTreeNode;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDMarkInfo;
import org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PDViewerPreferences;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PageMode;
import org.apache.pdfbox.pdmodel.PDDocumentNameDestinationDictionary;
import org.apache.pdfbox.pdmodel.PDDocumentNameDictionary;
import org.apache.pdfbox.pdmodel.common.PDDestinationOrAction;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import java.util.Map;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.common.PDNumberTreeNode;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDParentTreeValue;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureTreeRoot;
import java.util.Set;
import java.util.HashSet;
import java.util.Arrays;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDDocumentOutline;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionGoTo;
import java.util.Collections;
import java.util.Iterator;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.io.IOException;
import org.apache.pdfbox.io.MemoryUsageSetting;
import java.util.Collection;
import java.io.InputStream;
import java.io.FileNotFoundException;
import java.io.File;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.common.PDMetadata;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import java.io.OutputStream;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDFMergerUtility
{
    private static final Log LOG;
    private final List<Object> sources;
    private String destinationFileName;
    private OutputStream destinationStream;
    private boolean ignoreAcroFormErrors;
    private PDDocumentInformation destinationDocumentInformation;
    private PDMetadata destinationMetadata;
    private DocumentMergeMode documentMergeMode;
    private AcroFormMergeMode acroFormMergeMode;
    private int nextFieldNum;
    
    public PDFMergerUtility() {
        this.ignoreAcroFormErrors = false;
        this.destinationDocumentInformation = null;
        this.destinationMetadata = null;
        this.documentMergeMode = DocumentMergeMode.PDFBOX_LEGACY_MODE;
        this.acroFormMergeMode = AcroFormMergeMode.PDFBOX_LEGACY_MODE;
        this.nextFieldNum = 1;
        this.sources = new ArrayList<Object>();
    }
    
    public AcroFormMergeMode getAcroFormMergeMode() {
        return this.acroFormMergeMode;
    }
    
    public void setAcroFormMergeMode(final AcroFormMergeMode theAcroFormMergeMode) {
        this.acroFormMergeMode = theAcroFormMergeMode;
    }
    
    public void setDocumentMergeMode(final DocumentMergeMode theDocumentMergeMode) {
        this.documentMergeMode = theDocumentMergeMode;
    }
    
    public DocumentMergeMode getDocumentMergeMode() {
        return this.documentMergeMode;
    }
    
    public String getDestinationFileName() {
        return this.destinationFileName;
    }
    
    public void setDestinationFileName(final String destination) {
        this.destinationFileName = destination;
    }
    
    public OutputStream getDestinationStream() {
        return this.destinationStream;
    }
    
    public void setDestinationStream(final OutputStream destStream) {
        this.destinationStream = destStream;
    }
    
    public PDDocumentInformation getDestinationDocumentInformation() {
        return this.destinationDocumentInformation;
    }
    
    public void setDestinationDocumentInformation(final PDDocumentInformation info) {
        this.destinationDocumentInformation = info;
    }
    
    public PDMetadata getDestinationMetadata() {
        return this.destinationMetadata;
    }
    
    public void setDestinationMetadata(final PDMetadata meta) {
        this.destinationMetadata = meta;
    }
    
    public void addSource(final String source) throws FileNotFoundException {
        this.addSource(new File(source));
    }
    
    public void addSource(final File source) throws FileNotFoundException {
        this.sources.add(source);
    }
    
    public void addSource(final InputStream source) {
        this.sources.add(source);
    }
    
    public void addSources(final List<InputStream> sourcesList) {
        this.sources.addAll(sourcesList);
    }
    
    @Deprecated
    public void mergeDocuments() throws IOException {
        this.mergeDocuments(MemoryUsageSetting.setupMainMemoryOnly());
    }
    
    public void mergeDocuments(final MemoryUsageSetting memUsageSetting) throws IOException {
        if (this.documentMergeMode == DocumentMergeMode.PDFBOX_LEGACY_MODE) {
            this.legacyMergeDocuments(memUsageSetting);
        }
        else if (this.documentMergeMode == DocumentMergeMode.OPTIMIZE_RESOURCES_MODE) {
            this.optimizedMergeDocuments(memUsageSetting);
        }
    }
    
    private void optimizedMergeDocuments(final MemoryUsageSetting memUsageSetting) throws IOException {
        PDDocument destination = null;
        try {
            destination = new PDDocument(memUsageSetting);
            final PDFCloneUtility cloner = new PDFCloneUtility(destination);
            for (final Object sourceObject : this.sources) {
                PDDocument sourceDoc = null;
                try {
                    if (sourceObject instanceof File) {
                        sourceDoc = PDDocument.load((File)sourceObject, memUsageSetting);
                    }
                    else {
                        sourceDoc = PDDocument.load((InputStream)sourceObject, memUsageSetting);
                    }
                    for (final PDPage page : sourceDoc.getPages()) {
                        final PDPage newPage = new PDPage((COSDictionary)cloner.cloneForNewDocument(page.getCOSObject()));
                        newPage.setCropBox(page.getCropBox());
                        newPage.setMediaBox(page.getMediaBox());
                        newPage.setRotation(page.getRotation());
                        final PDResources resources = page.getResources();
                        if (resources != null) {
                            newPage.setResources(new PDResources((COSDictionary)cloner.cloneForNewDocument(resources)));
                        }
                        else {
                            newPage.setResources(new PDResources());
                        }
                        destination.addPage(newPage);
                    }
                }
                finally {
                    IOUtils.closeQuietly(sourceDoc);
                }
            }
            if (this.destinationStream == null) {
                destination.save(this.destinationFileName);
            }
            else {
                destination.save(this.destinationStream);
            }
        }
        finally {
            IOUtils.closeQuietly(destination);
        }
    }
    
    private void legacyMergeDocuments(final MemoryUsageSetting memUsageSetting) throws IOException {
        PDDocument destination = null;
        if (this.sources != null && this.sources.size() > 0) {
            final List<PDDocument> tobeclosed = new ArrayList<PDDocument>();
            try {
                final MemoryUsageSetting partitionedMemSetting = (memUsageSetting != null) ? memUsageSetting.getPartitionedCopy(this.sources.size() + 1) : MemoryUsageSetting.setupMainMemoryOnly();
                destination = new PDDocument(partitionedMemSetting);
                for (final Object sourceObject : this.sources) {
                    PDDocument sourceDoc = null;
                    if (sourceObject instanceof File) {
                        sourceDoc = PDDocument.load((File)sourceObject, partitionedMemSetting);
                    }
                    else {
                        sourceDoc = PDDocument.load((InputStream)sourceObject, partitionedMemSetting);
                    }
                    tobeclosed.add(sourceDoc);
                    this.appendDocument(destination, sourceDoc);
                }
                if (this.destinationDocumentInformation != null) {
                    destination.setDocumentInformation(this.destinationDocumentInformation);
                }
                if (this.destinationMetadata != null) {
                    destination.getDocumentCatalog().setMetadata(this.destinationMetadata);
                }
                if (this.destinationStream == null) {
                    destination.save(this.destinationFileName);
                }
                else {
                    destination.save(this.destinationStream);
                }
            }
            finally {
                if (destination != null) {
                    IOUtils.closeAndLogException(destination, PDFMergerUtility.LOG, "PDDocument", null);
                }
                for (final PDDocument doc : tobeclosed) {
                    IOUtils.closeAndLogException(doc, PDFMergerUtility.LOG, "PDDocument", null);
                }
            }
        }
    }
    
    public void appendDocument(final PDDocument destination, final PDDocument source) throws IOException {
        if (source.getDocument().isClosed()) {
            throw new IOException("Error: source PDF is closed.");
        }
        if (destination.getDocument().isClosed()) {
            throw new IOException("Error: destination PDF is closed.");
        }
        final PDDocumentCatalog destCatalog = destination.getDocumentCatalog();
        final PDDocumentCatalog srcCatalog = source.getDocumentCatalog();
        if (this.isDynamicXfa(srcCatalog.getAcroForm())) {
            throw new IOException("Error: can't merge source document containing dynamic XFA form content.");
        }
        final PDDocumentInformation destInfo = destination.getDocumentInformation();
        final PDDocumentInformation srcInfo = source.getDocumentInformation();
        this.mergeInto(srcInfo.getCOSObject(), destInfo.getCOSObject(), Collections.emptySet());
        final float destVersion = destination.getVersion();
        final float srcVersion = source.getVersion();
        if (destVersion < srcVersion) {
            destination.setVersion(srcVersion);
        }
        int pageIndexOpenActionDest = -1;
        if (destCatalog.getOpenAction() == null) {
            PDDestinationOrAction openAction = null;
            try {
                openAction = srcCatalog.getOpenAction();
            }
            catch (final IOException ex) {
                PDFMergerUtility.LOG.error("Invalid OpenAction ignored", ex);
            }
            PDDestination openActionDestination = null;
            if (openAction instanceof PDActionGoTo) {
                openActionDestination = ((PDActionGoTo)openAction).getDestination();
            }
            else if (openAction instanceof PDDestination) {
                openActionDestination = (PDDestination)openAction;
            }
            if (openActionDestination instanceof PDPageDestination) {
                final PDPage page = ((PDPageDestination)openActionDestination).getPage();
                if (page != null) {
                    pageIndexOpenActionDest = srcCatalog.getPages().indexOf(page);
                }
            }
            destCatalog.setOpenAction(openAction);
        }
        final PDFCloneUtility cloner = new PDFCloneUtility(destination);
        this.mergeAcroForm(cloner, destCatalog, srcCatalog);
        final COSArray destThreads = (COSArray)destCatalog.getCOSObject().getDictionaryObject(COSName.THREADS);
        final COSArray srcThreads = (COSArray)cloner.cloneForNewDocument(destCatalog.getCOSObject().getDictionaryObject(COSName.THREADS));
        if (destThreads == null) {
            destCatalog.getCOSObject().setItem(COSName.THREADS, srcThreads);
        }
        else {
            destThreads.addAll(srcThreads);
        }
        final PDDocumentNameDictionary destNames = destCatalog.getNames();
        final PDDocumentNameDictionary srcNames = srcCatalog.getNames();
        if (srcNames != null) {
            if (destNames == null) {
                destCatalog.getCOSObject().setItem(COSName.NAMES, cloner.cloneForNewDocument(srcNames));
            }
            else {
                cloner.cloneMerge(srcNames, destNames);
            }
        }
        if (destNames != null) {
            destNames.getCOSObject().removeItem(COSName.ID_TREE);
            PDFMergerUtility.LOG.warn("Removed /IDTree from /Names dictionary, doesn't belong there");
        }
        final PDDocumentNameDestinationDictionary destDests = destCatalog.getDests();
        final PDDocumentNameDestinationDictionary srcDests = srcCatalog.getDests();
        if (srcDests != null) {
            if (destDests == null) {
                destCatalog.getCOSObject().setItem(COSName.DESTS, cloner.cloneForNewDocument(srcDests));
            }
            else {
                cloner.cloneMerge(srcDests, destDests);
            }
        }
        final PDDocumentOutline destOutline = destCatalog.getDocumentOutline();
        final PDDocumentOutline srcOutline = srcCatalog.getDocumentOutline();
        if (srcOutline != null) {
            if (destOutline == null || destOutline.getFirstChild() == null) {
                final PDDocumentOutline cloned = new PDDocumentOutline((COSDictionary)cloner.cloneForNewDocument(srcOutline));
                destCatalog.setDocumentOutline(cloned);
            }
            else {
                PDOutlineItem destLastOutlineItem;
                for (destLastOutlineItem = destOutline.getFirstChild(); destLastOutlineItem.getNextSibling() != null; destLastOutlineItem = destLastOutlineItem.getNextSibling()) {}
                for (final PDOutlineItem item : srcOutline.children()) {
                    final COSDictionary clonedDict = (COSDictionary)cloner.cloneForNewDocument(item);
                    clonedDict.removeItem(COSName.PREV);
                    clonedDict.removeItem(COSName.NEXT);
                    final PDOutlineItem clonedItem = new PDOutlineItem(clonedDict);
                    destLastOutlineItem.insertSiblingAfter(clonedItem);
                    destLastOutlineItem = destLastOutlineItem.getNextSibling();
                }
            }
        }
        final PageMode destPageMode = destCatalog.getPageMode();
        final PageMode srcPageMode = srcCatalog.getPageMode();
        if (destPageMode == null) {
            destCatalog.setPageMode(srcPageMode);
        }
        COSDictionary destLabels = destCatalog.getCOSObject().getCOSDictionary(COSName.PAGE_LABELS);
        final COSDictionary srcLabels = srcCatalog.getCOSObject().getCOSDictionary(COSName.PAGE_LABELS);
        if (srcLabels != null) {
            final int destPageCount = destination.getNumberOfPages();
            COSArray destNums;
            if (destLabels == null) {
                destLabels = new COSDictionary();
                destNums = new COSArray();
                destLabels.setItem(COSName.NUMS, destNums);
                destCatalog.getCOSObject().setItem(COSName.PAGE_LABELS, destLabels);
            }
            else {
                destNums = (COSArray)destLabels.getDictionaryObject(COSName.NUMS);
            }
            final COSArray srcNums = (COSArray)srcLabels.getDictionaryObject(COSName.NUMS);
            if (srcNums != null) {
                final int startSize = destNums.size();
                for (int i = 0; i < srcNums.size(); i += 2) {
                    final COSBase base = srcNums.getObject(i);
                    if (!(base instanceof COSNumber)) {
                        PDFMergerUtility.LOG.error("page labels ignored, index " + i + " should be a number, but is " + base);
                        while (destNums.size() > startSize) {
                            destNums.remove(startSize);
                        }
                        break;
                    }
                    final COSNumber labelIndex = (COSNumber)base;
                    final long labelIndexValue = labelIndex.intValue();
                    destNums.add(COSInteger.get(labelIndexValue + destPageCount));
                    destNums.add(cloner.cloneForNewDocument(srcNums.getObject(i + 1)));
                }
            }
        }
        final COSStream destMetadata = destCatalog.getCOSObject().getCOSStream(COSName.METADATA);
        final COSStream srcMetadata = srcCatalog.getCOSObject().getCOSStream(COSName.METADATA);
        if (destMetadata == null && srcMetadata != null) {
            try {
                final PDStream newStream = new PDStream(destination, srcMetadata.createInputStream(), (COSName)null);
                this.mergeInto(srcMetadata, newStream.getCOSObject(), new HashSet<COSName>(Arrays.asList(COSName.FILTER, COSName.LENGTH)));
                destCatalog.getCOSObject().setItem(COSName.METADATA, newStream);
            }
            catch (final IOException ex2) {
                PDFMergerUtility.LOG.error("Metadata skipped because it could not be read", ex2);
            }
        }
        final COSDictionary destOCP = destCatalog.getCOSObject().getCOSDictionary(COSName.OCPROPERTIES);
        final COSDictionary srcOCP = srcCatalog.getCOSObject().getCOSDictionary(COSName.OCPROPERTIES);
        if (destOCP == null && srcOCP != null) {
            destCatalog.getCOSObject().setItem(COSName.OCPROPERTIES, cloner.cloneForNewDocument(srcOCP));
        }
        else if (destOCP != null && srcOCP != null) {
            cloner.cloneMerge(srcOCP, destOCP);
        }
        this.mergeOutputIntents(cloner, srcCatalog, destCatalog);
        boolean mergeStructTree = false;
        int destParentTreeNextKey = -1;
        Map<Integer, COSObjectable> srcNumberTreeAsMap = null;
        Map<Integer, COSObjectable> destNumberTreeAsMap = null;
        final PDStructureTreeRoot srcStructTree = srcCatalog.getStructureTreeRoot();
        PDStructureTreeRoot destStructTree = destCatalog.getStructureTreeRoot();
        if (destStructTree == null && srcStructTree != null) {
            destStructTree = new PDStructureTreeRoot();
            destCatalog.setStructureTreeRoot(destStructTree);
            destStructTree.setParentTree(new PDNumberTreeNode(PDParentTreeValue.class));
            for (final PDPage page2 : destCatalog.getPages()) {
                page2.getCOSObject().removeItem(COSName.STRUCT_PARENTS);
                for (final PDAnnotation ann : page2.getAnnotations()) {
                    ann.getCOSObject().removeItem(COSName.STRUCT_PARENT);
                }
            }
        }
        if (destStructTree != null) {
            final PDNumberTreeNode destParentTree = destStructTree.getParentTree();
            destParentTreeNextKey = destStructTree.getParentTreeNextKey();
            if (destParentTree != null) {
                destNumberTreeAsMap = getNumberTreeAsMap(destParentTree);
                if (destParentTreeNextKey < 0) {
                    if (destNumberTreeAsMap.isEmpty()) {
                        destParentTreeNextKey = 0;
                    }
                    else {
                        destParentTreeNextKey = Collections.max((Collection<? extends Integer>)destNumberTreeAsMap.keySet()) + 1;
                    }
                }
                if (destParentTreeNextKey >= 0 && srcStructTree != null) {
                    final PDNumberTreeNode srcParentTree = srcStructTree.getParentTree();
                    if (srcParentTree != null) {
                        srcNumberTreeAsMap = getNumberTreeAsMap(srcParentTree);
                        if (!srcNumberTreeAsMap.isEmpty()) {
                            mergeStructTree = true;
                        }
                    }
                }
            }
        }
        final Map<COSDictionary, COSDictionary> objMapping = new HashMap<COSDictionary, COSDictionary>();
        int pageIndex = 0;
        for (final PDPage page3 : srcCatalog.getPages()) {
            final PDPage newPage = new PDPage((COSDictionary)cloner.cloneForNewDocument(page3.getCOSObject()));
            if (!mergeStructTree) {
                newPage.getCOSObject().removeItem(COSName.STRUCT_PARENTS);
                for (final PDAnnotation ann2 : newPage.getAnnotations()) {
                    ann2.getCOSObject().removeItem(COSName.STRUCT_PARENT);
                }
            }
            newPage.setCropBox(page3.getCropBox());
            newPage.setMediaBox(page3.getMediaBox());
            newPage.setRotation(page3.getRotation());
            final PDResources resources = page3.getResources();
            if (resources != null) {
                newPage.setResources(new PDResources((COSDictionary)cloner.cloneForNewDocument(resources)));
            }
            else {
                newPage.setResources(new PDResources());
            }
            if (mergeStructTree) {
                this.updateStructParentEntries(newPage, destParentTreeNextKey);
                objMapping.put(page3.getCOSObject(), newPage.getCOSObject());
                final List<PDAnnotation> oldAnnots = page3.getAnnotations();
                final List<PDAnnotation> newAnnots = newPage.getAnnotations();
                for (int j = 0; j < oldAnnots.size(); ++j) {
                    objMapping.put(oldAnnots.get(j).getCOSObject(), newAnnots.get(j).getCOSObject());
                }
            }
            destination.addPage(newPage);
            if (pageIndex == pageIndexOpenActionDest) {
                final PDDestinationOrAction openAction2 = destCatalog.getOpenAction();
                PDPageDestination pageDestination;
                if (openAction2 instanceof PDActionGoTo) {
                    pageDestination = (PDPageDestination)((PDActionGoTo)openAction2).getDestination();
                }
                else {
                    pageDestination = (PDPageDestination)openAction2;
                }
                pageDestination.setPage(newPage);
            }
            ++pageIndex;
        }
        if (mergeStructTree) {
            this.updatePageReferences(cloner, srcNumberTreeAsMap, objMapping);
            int maxSrcKey = -1;
            for (final Map.Entry<Integer, COSObjectable> entry : srcNumberTreeAsMap.entrySet()) {
                final int srcKey = entry.getKey();
                maxSrcKey = Math.max(srcKey, maxSrcKey);
                destNumberTreeAsMap.put(destParentTreeNextKey + srcKey, cloner.cloneForNewDocument(entry.getValue()));
            }
            destParentTreeNextKey += maxSrcKey + 1;
            final PDNumberTreeNode newParentTreeNode = new PDNumberTreeNode(PDParentTreeValue.class);
            newParentTreeNode.setNumbers(destNumberTreeAsMap);
            destStructTree.setParentTree(newParentTreeNode);
            destStructTree.setParentTreeNextKey(destParentTreeNextKey);
            this.mergeKEntries(cloner, srcStructTree, destStructTree);
            this.mergeRoleMap(srcStructTree, destStructTree);
            this.mergeIDTree(cloner, srcStructTree, destStructTree);
            this.mergeMarkInfo(destCatalog, srcCatalog);
            this.mergeLanguage(destCatalog, srcCatalog);
            this.mergeViewerPreferences(destCatalog, srcCatalog);
        }
    }
    
    private void mergeViewerPreferences(final PDDocumentCatalog destCatalog, final PDDocumentCatalog srcCatalog) {
        final PDViewerPreferences srcViewerPreferences = srcCatalog.getViewerPreferences();
        if (srcViewerPreferences == null) {
            return;
        }
        PDViewerPreferences destViewerPreferences = destCatalog.getViewerPreferences();
        if (destViewerPreferences == null) {
            destViewerPreferences = new PDViewerPreferences(new COSDictionary());
            destCatalog.setViewerPreferences(destViewerPreferences);
        }
        this.mergeInto(srcViewerPreferences.getCOSObject(), destViewerPreferences.getCOSObject(), Collections.emptySet());
        if (srcViewerPreferences.hideToolbar() || destViewerPreferences.hideToolbar()) {
            destViewerPreferences.setHideToolbar(true);
        }
        if (srcViewerPreferences.hideMenubar() || destViewerPreferences.hideMenubar()) {
            destViewerPreferences.setHideMenubar(true);
        }
        if (srcViewerPreferences.hideWindowUI() || destViewerPreferences.hideWindowUI()) {
            destViewerPreferences.setHideWindowUI(true);
        }
        if (srcViewerPreferences.fitWindow() || destViewerPreferences.fitWindow()) {
            destViewerPreferences.setFitWindow(true);
        }
        if (srcViewerPreferences.centerWindow() || destViewerPreferences.centerWindow()) {
            destViewerPreferences.setCenterWindow(true);
        }
        if (srcViewerPreferences.displayDocTitle() || destViewerPreferences.displayDocTitle()) {
            destViewerPreferences.setDisplayDocTitle(true);
        }
    }
    
    private void mergeLanguage(final PDDocumentCatalog destCatalog, final PDDocumentCatalog srcCatalog) {
        if (destCatalog.getLanguage() == null && srcCatalog.getLanguage() != null) {
            destCatalog.setLanguage(srcCatalog.getLanguage());
        }
    }
    
    private void mergeMarkInfo(final PDDocumentCatalog destCatalog, final PDDocumentCatalog srcCatalog) {
        PDMarkInfo destMark = destCatalog.getMarkInfo();
        PDMarkInfo srcMark = srcCatalog.getMarkInfo();
        if (destMark == null) {
            destMark = new PDMarkInfo();
        }
        if (srcMark == null) {
            srcMark = new PDMarkInfo();
        }
        destMark.setMarked(true);
        destMark.setSuspect(srcMark.isSuspect() || destMark.isSuspect());
        destMark.setSuspect(srcMark.usesUserProperties() || destMark.usesUserProperties());
        destCatalog.setMarkInfo(destMark);
    }
    
    private void mergeKEntries(final PDFCloneUtility cloner, final PDStructureTreeRoot srcStructTree, final PDStructureTreeRoot destStructTree) throws IOException {
        final COSArray newKArray = new COSArray();
        if (destStructTree.getK() != null) {
            final COSBase base = destStructTree.getK();
            if (base instanceof COSArray) {
                newKArray.addAll((COSArray)base);
            }
            else {
                newKArray.add(base);
            }
        }
        if (srcStructTree.getK() != null) {
            final COSBase base = cloner.cloneForNewDocument(srcStructTree.getK());
            if (base instanceof COSArray) {
                newKArray.addAll((COSArray)base);
            }
            else {
                newKArray.add(base);
            }
        }
        if (newKArray.size() > 0) {
            final COSDictionary kDictLevel0 = new COSDictionary();
            this.updateParentEntry(newKArray, kDictLevel0);
            kDictLevel0.setItem(COSName.K, newKArray);
            kDictLevel0.setItem(COSName.P, destStructTree);
            kDictLevel0.setItem(COSName.S, COSName.DOCUMENT);
            destStructTree.setK(kDictLevel0);
        }
    }
    
    private void mergeIDTree(final PDFCloneUtility cloner, final PDStructureTreeRoot srcStructTree, final PDStructureTreeRoot destStructTree) throws IOException {
        final PDNameTreeNode<PDStructureElement> srcIDTree = srcStructTree.getIDTree();
        PDNameTreeNode<PDStructureElement> destIDTree = destStructTree.getIDTree();
        if (srcIDTree == null) {
            return;
        }
        if (destIDTree == null) {
            destIDTree = new PDStructureElementNameTreeNode();
        }
        final Map<String, PDStructureElement> srcNames = getIDTreeAsMap(srcIDTree);
        final Map<String, PDStructureElement> destNames = getIDTreeAsMap(destIDTree);
        for (final Map.Entry<String, PDStructureElement> entry : srcNames.entrySet()) {
            if (destNames.containsKey(entry.getKey())) {
                PDFMergerUtility.LOG.warn("key " + entry.getKey() + " already exists in destination IDTree");
            }
            else {
                destNames.put(entry.getKey(), new PDStructureElement((COSDictionary)cloner.cloneForNewDocument(entry.getValue().getCOSObject())));
            }
        }
        destIDTree = new PDStructureElementNameTreeNode();
        destIDTree.setNames(destNames);
        destStructTree.setIDTree(destIDTree);
    }
    
    static Map<String, PDStructureElement> getIDTreeAsMap(final PDNameTreeNode<PDStructureElement> idTree) throws IOException {
        Map<String, PDStructureElement> names = idTree.getNames();
        if (names == null) {
            names = new LinkedHashMap<String, PDStructureElement>();
        }
        else {
            names = new LinkedHashMap<String, PDStructureElement>(names);
        }
        final List<PDNameTreeNode<PDStructureElement>> kids = idTree.getKids();
        if (kids != null) {
            for (final PDNameTreeNode<PDStructureElement> kid : kids) {
                names.putAll(getIDTreeAsMap(kid));
            }
        }
        return names;
    }
    
    static Map<Integer, COSObjectable> getNumberTreeAsMap(final PDNumberTreeNode tree) throws IOException {
        Map<Integer, COSObjectable> numbers = tree.getNumbers();
        if (numbers == null) {
            numbers = new LinkedHashMap<Integer, COSObjectable>();
        }
        else {
            numbers = new LinkedHashMap<Integer, COSObjectable>(numbers);
        }
        final List<PDNumberTreeNode> kids = tree.getKids();
        if (kids != null) {
            for (final PDNumberTreeNode kid : kids) {
                numbers.putAll(getNumberTreeAsMap(kid));
            }
        }
        return numbers;
    }
    
    private void mergeRoleMap(final PDStructureTreeRoot srcStructTree, final PDStructureTreeRoot destStructTree) {
        final COSDictionary srcDict = srcStructTree.getCOSObject().getCOSDictionary(COSName.ROLE_MAP);
        final COSDictionary destDict = destStructTree.getCOSObject().getCOSDictionary(COSName.ROLE_MAP);
        if (srcDict == null) {
            return;
        }
        if (destDict == null) {
            destStructTree.getCOSObject().setItem(COSName.ROLE_MAP, srcDict);
            return;
        }
        for (final Map.Entry<COSName, COSBase> entry : srcDict.entrySet()) {
            final COSBase destValue = destDict.getDictionaryObject(entry.getKey());
            if (destValue != null && destValue.equals(entry.getValue())) {
                continue;
            }
            if (destDict.containsKey(entry.getKey())) {
                PDFMergerUtility.LOG.warn("key " + entry.getKey() + " already exists in destination RoleMap");
            }
            else {
                destDict.setItem(entry.getKey(), entry.getValue());
            }
        }
    }
    
    private void mergeOutputIntents(final PDFCloneUtility cloner, final PDDocumentCatalog srcCatalog, final PDDocumentCatalog destCatalog) throws IOException {
        final List<PDOutputIntent> srcOutputIntents = srcCatalog.getOutputIntents();
        final List<PDOutputIntent> dstOutputIntents = destCatalog.getOutputIntents();
        for (final PDOutputIntent srcOI : srcOutputIntents) {
            final String srcOCI = srcOI.getOutputConditionIdentifier();
            if (srcOCI != null && !"Custom".equals(srcOCI)) {
                boolean skip = false;
                for (final PDOutputIntent dstOI : dstOutputIntents) {
                    if (dstOI.getOutputConditionIdentifier().equals(srcOCI)) {
                        skip = true;
                        break;
                    }
                }
                if (skip) {
                    continue;
                }
            }
            destCatalog.addOutputIntent(new PDOutputIntent((COSDictionary)cloner.cloneForNewDocument(srcOI)));
            dstOutputIntents.add(srcOI);
        }
    }
    
    private void mergeAcroForm(final PDFCloneUtility cloner, final PDDocumentCatalog destCatalog, final PDDocumentCatalog srcCatalog) throws IOException {
        try {
            final PDAcroForm destAcroForm = destCatalog.getAcroForm();
            final PDAcroForm srcAcroForm = srcCatalog.getAcroForm();
            if (destAcroForm == null && srcAcroForm != null) {
                destCatalog.getCOSObject().setItem(COSName.ACRO_FORM, cloner.cloneForNewDocument(srcAcroForm.getCOSObject()));
            }
            else if (srcAcroForm != null) {
                if (this.acroFormMergeMode == AcroFormMergeMode.PDFBOX_LEGACY_MODE) {
                    this.acroFormLegacyMode(cloner, destAcroForm, srcAcroForm);
                }
                else if (this.acroFormMergeMode == AcroFormMergeMode.JOIN_FORM_FIELDS_MODE) {
                    this.acroFormJoinFieldsMode(cloner, destAcroForm, srcAcroForm);
                }
            }
        }
        catch (final IOException e) {
            if (!this.ignoreAcroFormErrors) {
                throw new IOException(e);
            }
        }
    }
    
    private void acroFormJoinFieldsMode(final PDFCloneUtility cloner, final PDAcroForm destAcroForm, final PDAcroForm srcAcroForm) throws IOException {
        final List<PDField> srcFields = srcAcroForm.getFields();
        if (srcFields != null && !srcFields.isEmpty()) {
            final COSBase base = destAcroForm.getCOSObject().getItem(COSName.FIELDS);
            COSArray destFields;
            if (base instanceof COSArray) {
                destFields = (COSArray)base;
            }
            else {
                destFields = new COSArray();
            }
            for (final PDField srcField : srcAcroForm.getFieldTree()) {
                final PDField destinationField = destAcroForm.getField(srcField.getFullyQualifiedName());
                if (destinationField == null) {
                    final COSDictionary importedField = (COSDictionary)cloner.cloneForNewDocument(srcField.getCOSObject());
                    destFields.add(importedField);
                }
                else {
                    this.mergeFields(cloner, destinationField, srcField);
                }
            }
            destAcroForm.getCOSObject().setItem(COSName.FIELDS, destFields);
        }
    }
    
    private void mergeFields(final PDFCloneUtility cloner, final PDField destField, final PDField srcField) {
        if (destField instanceof PDNonTerminalField && srcField instanceof PDNonTerminalField) {
            PDFMergerUtility.LOG.info("Skipping non terminal field " + srcField.getFullyQualifiedName());
            return;
        }
        if (destField.getFieldType() == "Tx" && destField.getFieldType() == "Tx") {
            if (destField.getCOSObject().containsKey(COSName.KIDS)) {
                final COSArray widgets = destField.getCOSObject().getCOSArray(COSName.KIDS);
                for (final PDAnnotationWidget srcWidget : srcField.getWidgets()) {
                    try {
                        widgets.add(cloner.cloneForNewDocument(srcWidget.getCOSObject()));
                    }
                    catch (final IOException ioe) {
                        PDFMergerUtility.LOG.warn("Unable to clone widget for source field " + srcField.getFullyQualifiedName());
                    }
                }
            }
            else {
                final COSArray widgets = new COSArray();
                try {
                    COSDictionary widgetAsCOS = (COSDictionary)cloner.cloneForNewDocument(destField.getWidgets().get(0));
                    this.cleanupWidgetCOSDictionary(widgetAsCOS, true);
                    widgetAsCOS.setItem(COSName.PARENT, destField);
                    widgets.add(widgetAsCOS);
                    for (final PDAnnotationWidget srcWidget2 : srcField.getWidgets()) {
                        try {
                            widgetAsCOS = (COSDictionary)cloner.cloneForNewDocument(srcWidget2.getCOSObject());
                            this.cleanupWidgetCOSDictionary(widgetAsCOS, false);
                            widgetAsCOS.setItem(COSName.PARENT, destField);
                            widgets.add(widgetAsCOS);
                        }
                        catch (final IOException ioe2) {
                            PDFMergerUtility.LOG.warn("Unable to clone widget for source field " + srcField.getFullyQualifiedName());
                        }
                    }
                    destField.getCOSObject().setItem(COSName.KIDS, widgets);
                    this.cleanupFieldCOSDictionary(destField.getCOSObject());
                }
                catch (final IOException ioe3) {
                    PDFMergerUtility.LOG.warn("Unable to clone widget for destination field " + destField.getFullyQualifiedName());
                }
            }
        }
        else {
            PDFMergerUtility.LOG.info("Only merging two text fields is currently supported");
            PDFMergerUtility.LOG.info("Skipping merging of " + srcField.getFullyQualifiedName() + " into " + destField.getFullyQualifiedName());
        }
    }
    
    private void cleanupFieldCOSDictionary(final COSDictionary fieldCos) {
        fieldCos.removeItem(COSName.F);
        fieldCos.removeItem(COSName.MK);
        fieldCos.removeItem(COSName.P);
        fieldCos.removeItem(COSName.RECT);
        fieldCos.removeItem(COSName.SUBTYPE);
        fieldCos.removeItem(COSName.TYPE);
    }
    
    private void cleanupWidgetCOSDictionary(final COSDictionary widgetCos, final boolean removeDAEntry) {
        if (removeDAEntry) {
            widgetCos.removeItem(COSName.DA);
        }
        widgetCos.removeItem(COSName.FT);
        widgetCos.removeItem(COSName.T);
        widgetCos.removeItem(COSName.V);
    }
    
    private void acroFormLegacyMode(final PDFCloneUtility cloner, final PDAcroForm destAcroForm, final PDAcroForm srcAcroForm) throws IOException {
        final List<PDField> srcFields = srcAcroForm.getFields();
        if (srcFields != null && !srcFields.isEmpty()) {
            final String prefix = "dummyFieldName";
            final int prefixLength = "dummyFieldName".length();
            for (final PDField destField : destAcroForm.getFieldTree()) {
                final String fieldName = destField.getPartialName();
                if (fieldName.startsWith("dummyFieldName")) {
                    this.nextFieldNum = Math.max(this.nextFieldNum, Integer.parseInt(fieldName.substring(prefixLength, fieldName.length())) + 1);
                }
            }
            final COSBase base = destAcroForm.getCOSObject().getItem(COSName.FIELDS);
            COSArray destFields;
            if (base instanceof COSArray) {
                destFields = (COSArray)base;
            }
            else {
                destFields = new COSArray();
            }
            for (final PDField srcField : srcAcroForm.getFields()) {
                final COSDictionary dstField = (COSDictionary)cloner.cloneForNewDocument(srcField.getCOSObject());
                if (destAcroForm.getField(srcField.getFullyQualifiedName()) != null) {
                    dstField.setString(COSName.T, "dummyFieldName" + this.nextFieldNum++);
                }
                destFields.add(dstField);
            }
            destAcroForm.getCOSObject().setItem(COSName.FIELDS, destFields);
        }
    }
    
    public boolean isIgnoreAcroFormErrors() {
        return this.ignoreAcroFormErrors;
    }
    
    public void setIgnoreAcroFormErrors(final boolean ignoreAcroFormErrorsValue) {
        this.ignoreAcroFormErrors = ignoreAcroFormErrorsValue;
    }
    
    private void updatePageReferences(final PDFCloneUtility cloner, final Map<Integer, COSObjectable> numberTreeAsMap, final Map<COSDictionary, COSDictionary> objMapping) throws IOException {
        for (final COSObjectable obj : numberTreeAsMap.values()) {
            if (obj == null) {
                continue;
            }
            final PDParentTreeValue val = (PDParentTreeValue)obj;
            final COSBase base = val.getCOSObject();
            if (base instanceof COSArray) {
                this.updatePageReferences(cloner, (COSArray)base, objMapping);
            }
            else {
                this.updatePageReferences(cloner, (COSDictionary)base, objMapping);
            }
        }
    }
    
    private void updatePageReferences(final PDFCloneUtility cloner, final COSDictionary parentTreeEntry, final Map<COSDictionary, COSDictionary> objMapping) throws IOException {
        final COSDictionary pageDict = parentTreeEntry.getCOSDictionary(COSName.PG);
        if (objMapping.containsKey(pageDict)) {
            parentTreeEntry.setItem(COSName.PG, objMapping.get(pageDict));
        }
        final COSBase obj = parentTreeEntry.getDictionaryObject(COSName.OBJ);
        if (obj instanceof COSDictionary) {
            final COSDictionary objDict = (COSDictionary)obj;
            if (objMapping.containsKey(objDict)) {
                parentTreeEntry.setItem(COSName.OBJ, objMapping.get(objDict));
            }
            else {
                final COSBase item = parentTreeEntry.getItem(COSName.OBJ);
                if (item instanceof COSObject) {
                    PDFMergerUtility.LOG.debug("clone potential orphan object in structure tree: " + item + ", Type: " + objDict.getNameAsString(COSName.TYPE) + ", Subtype: " + objDict.getNameAsString(COSName.SUBTYPE) + ", T: " + objDict.getNameAsString(COSName.T));
                }
                else {
                    PDFMergerUtility.LOG.debug("clone potential orphan object in structure tree, Type: " + objDict.getNameAsString(COSName.TYPE) + ", Subtype: " + objDict.getNameAsString(COSName.SUBTYPE) + ", T: " + objDict.getNameAsString(COSName.T));
                }
                parentTreeEntry.setItem(COSName.OBJ, cloner.cloneForNewDocument(obj));
            }
        }
        final COSBase kSubEntry = parentTreeEntry.getDictionaryObject(COSName.K);
        if (kSubEntry instanceof COSArray) {
            this.updatePageReferences(cloner, (COSArray)kSubEntry, objMapping);
        }
        else if (kSubEntry instanceof COSDictionary) {
            this.updatePageReferences(cloner, (COSDictionary)kSubEntry, objMapping);
        }
    }
    
    private void updatePageReferences(final PDFCloneUtility cloner, final COSArray parentTreeEntry, final Map<COSDictionary, COSDictionary> objMapping) throws IOException {
        for (int i = 0; i < parentTreeEntry.size(); ++i) {
            final COSBase subEntry = parentTreeEntry.getObject(i);
            if (subEntry instanceof COSArray) {
                this.updatePageReferences(cloner, (COSArray)subEntry, objMapping);
            }
            else if (subEntry instanceof COSDictionary) {
                this.updatePageReferences(cloner, (COSDictionary)subEntry, objMapping);
            }
        }
    }
    
    private void updateParentEntry(final COSArray kArray, final COSDictionary newParent) {
        for (int i = 0; i < kArray.size(); ++i) {
            final COSBase subEntry = kArray.getObject(i);
            if (subEntry instanceof COSDictionary) {
                final COSDictionary dictEntry = (COSDictionary)subEntry;
                if (dictEntry.getDictionaryObject(COSName.P) != null) {
                    dictEntry.setItem(COSName.P, newParent);
                }
            }
        }
    }
    
    private void updateStructParentEntries(final PDPage page, final int structParentOffset) throws IOException {
        if (page.getStructParents() >= 0) {
            page.setStructParents(page.getStructParents() + structParentOffset);
        }
        final List<PDAnnotation> annots = page.getAnnotations();
        final List<PDAnnotation> newannots = new ArrayList<PDAnnotation>();
        for (final PDAnnotation annot : annots) {
            if (annot.getStructParent() >= 0) {
                annot.setStructParent(annot.getStructParent() + structParentOffset);
            }
            newannots.add(annot);
        }
        page.setAnnotations(newannots);
    }
    
    private boolean isDynamicXfa(final PDAcroForm acroForm) {
        return acroForm != null && acroForm.xfaIsDynamic();
    }
    
    private void mergeInto(final COSDictionary src, final COSDictionary dst, final Set<COSName> exclude) {
        for (final Map.Entry<COSName, COSBase> entry : src.entrySet()) {
            if (!exclude.contains(entry.getKey()) && !dst.containsKey(entry.getKey())) {
                dst.setItem(entry.getKey(), entry.getValue());
            }
        }
    }
    
    static {
        LOG = LogFactory.getLog(PDFMergerUtility.class);
    }
    
    public enum DocumentMergeMode
    {
        OPTIMIZE_RESOURCES_MODE, 
        PDFBOX_LEGACY_MODE;
    }
    
    public enum AcroFormMergeMode
    {
        JOIN_FORM_FIELDS_MODE, 
        PDFBOX_LEGACY_MODE;
    }
}
