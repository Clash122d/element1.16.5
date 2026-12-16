// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.graphics.optionalcontent.PDOptionalContentProperties;
import org.apache.pdfbox.pdmodel.common.PDPageLabels;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureTreeRoot;
import org.apache.pdfbox.pdmodel.interactive.action.PDURIDictionary;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.graphics.color.PDOutputIntent;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDMarkInfo;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.apache.pdfbox.pdmodel.interactive.action.PDDocumentCatalogAdditionalActions;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;
import org.apache.pdfbox.pdmodel.common.PDDestinationOrAction;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDMetadata;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThread;
import java.util.List;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDDocumentOutline;
import org.apache.pdfbox.pdmodel.interactive.viewerpreferences.PDViewerPreferences;
import org.apache.pdfbox.pdmodel.fixup.AcroFormDefaultFixup;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.fixup.PDDocumentFixup;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDDocumentCatalog implements COSObjectable
{
    private static final Log LOG;
    private final COSDictionary root;
    private final PDDocument document;
    private PDDocumentFixup acroFormFixupApplied;
    private PDAcroForm cachedAcroForm;
    
    public PDDocumentCatalog(final PDDocument doc) {
        this.document = doc;
        (this.root = new COSDictionary()).setItem(COSName.TYPE, COSName.CATALOG);
        this.document.getDocument().getTrailer().setItem(COSName.ROOT, this.root);
    }
    
    public PDDocumentCatalog(final PDDocument doc, final COSDictionary rootDictionary) {
        this.document = doc;
        this.root = rootDictionary;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.root;
    }
    
    public PDAcroForm getAcroForm() {
        return this.getAcroForm(new AcroFormDefaultFixup(this.document));
    }
    
    public PDAcroForm getAcroForm(final PDDocumentFixup acroFormFixup) {
        if (acroFormFixup != null && acroFormFixup != this.acroFormFixupApplied) {
            acroFormFixup.apply();
            this.cachedAcroForm = null;
            this.acroFormFixupApplied = acroFormFixup;
        }
        else if (this.acroFormFixupApplied != null) {
            PDDocumentCatalog.LOG.debug("AcroForm content has already been retrieved with fixes applied - original content changed because of that");
        }
        if (this.cachedAcroForm == null) {
            final COSDictionary dict = (COSDictionary)this.root.getDictionaryObject(COSName.ACRO_FORM);
            this.cachedAcroForm = ((dict == null) ? null : new PDAcroForm(this.document, dict));
        }
        return this.cachedAcroForm;
    }
    
    public void setAcroForm(final PDAcroForm acroForm) {
        this.root.setItem(COSName.ACRO_FORM, acroForm);
        this.cachedAcroForm = null;
    }
    
    public PDPageTree getPages() {
        return new PDPageTree((COSDictionary)this.root.getDictionaryObject(COSName.PAGES), this.document);
    }
    
    public PDViewerPreferences getViewerPreferences() {
        final COSBase base = this.root.getDictionaryObject(COSName.VIEWER_PREFERENCES);
        return (base instanceof COSDictionary) ? new PDViewerPreferences((COSDictionary)base) : null;
    }
    
    public void setViewerPreferences(final PDViewerPreferences prefs) {
        this.root.setItem(COSName.VIEWER_PREFERENCES, prefs);
    }
    
    public PDDocumentOutline getDocumentOutline() {
        final COSBase cosObj = this.root.getDictionaryObject(COSName.OUTLINES);
        return (cosObj instanceof COSDictionary) ? new PDDocumentOutline((COSDictionary)cosObj) : null;
    }
    
    public void setDocumentOutline(final PDDocumentOutline outlines) {
        this.root.setItem(COSName.OUTLINES, outlines);
    }
    
    public List<PDThread> getThreads() {
        COSArray array = (COSArray)this.root.getDictionaryObject(COSName.THREADS);
        if (array == null) {
            array = new COSArray();
            this.root.setItem(COSName.THREADS, array);
        }
        final List<PDThread> pdObjects = new ArrayList<PDThread>();
        for (int i = 0; i < array.size(); ++i) {
            pdObjects.add(new PDThread((COSDictionary)array.getObject(i)));
        }
        return new COSArrayList<PDThread>(pdObjects, array);
    }
    
    public void setThreads(final List<PDThread> threads) {
        this.root.setItem(COSName.THREADS, COSArrayList.converterToCOSArray(threads));
    }
    
    public PDMetadata getMetadata() {
        final COSBase metaObj = this.root.getDictionaryObject(COSName.METADATA);
        if (metaObj instanceof COSStream) {
            return new PDMetadata((COSStream)metaObj);
        }
        return null;
    }
    
    public void setMetadata(final PDMetadata meta) {
        this.root.setItem(COSName.METADATA, meta);
    }
    
    public void setOpenAction(final PDDestinationOrAction action) {
        this.root.setItem(COSName.OPEN_ACTION, action);
    }
    
    public PDDestinationOrAction getOpenAction() throws IOException {
        final COSBase openAction = this.root.getDictionaryObject(COSName.OPEN_ACTION);
        if (openAction instanceof COSDictionary) {
            return PDActionFactory.createAction((COSDictionary)openAction);
        }
        if (openAction instanceof COSArray) {
            return PDDestination.create(openAction);
        }
        return null;
    }
    
    public PDDocumentCatalogAdditionalActions getActions() {
        COSDictionary addAction = (COSDictionary)this.root.getDictionaryObject(COSName.AA);
        if (addAction == null) {
            addAction = new COSDictionary();
            this.root.setItem(COSName.AA, addAction);
        }
        return new PDDocumentCatalogAdditionalActions(addAction);
    }
    
    public void setActions(final PDDocumentCatalogAdditionalActions actions) {
        this.root.setItem(COSName.AA, actions);
    }
    
    public PDDocumentNameDictionary getNames() {
        final COSDictionary names = (COSDictionary)this.root.getDictionaryObject(COSName.NAMES);
        return (names == null) ? null : new PDDocumentNameDictionary(this, names);
    }
    
    public PDDocumentNameDestinationDictionary getDests() {
        PDDocumentNameDestinationDictionary nameDic = null;
        final COSDictionary dests = (COSDictionary)this.root.getDictionaryObject(COSName.DESTS);
        if (dests != null) {
            nameDic = new PDDocumentNameDestinationDictionary(dests);
        }
        return nameDic;
    }
    
    public PDPageDestination findNamedDestinationPage(final PDNamedDestination namedDest) throws IOException {
        PDPageDestination pageDestination = null;
        final PDDocumentNameDictionary namesDict = this.getNames();
        if (namesDict != null) {
            final PDDestinationNameTreeNode destsTree = namesDict.getDests();
            if (destsTree != null) {
                pageDestination = destsTree.getValue(namedDest.getNamedDestination());
            }
        }
        if (pageDestination == null) {
            final PDDocumentNameDestinationDictionary nameDestDict = this.getDests();
            if (nameDestDict != null) {
                final String name = namedDest.getNamedDestination();
                pageDestination = (PDPageDestination)nameDestDict.getDestination(name);
            }
        }
        return pageDestination;
    }
    
    public void setNames(final PDDocumentNameDictionary names) {
        this.root.setItem(COSName.NAMES, names);
    }
    
    public PDMarkInfo getMarkInfo() {
        final COSDictionary dic = (COSDictionary)this.root.getDictionaryObject(COSName.MARK_INFO);
        return (dic == null) ? null : new PDMarkInfo(dic);
    }
    
    public void setMarkInfo(final PDMarkInfo markInfo) {
        this.root.setItem(COSName.MARK_INFO, markInfo);
    }
    
    public List<PDOutputIntent> getOutputIntents() {
        final List<PDOutputIntent> retval = new ArrayList<PDOutputIntent>();
        final COSArray array = (COSArray)this.root.getDictionaryObject(COSName.OUTPUT_INTENTS);
        if (array != null) {
            for (COSBase cosBase : array) {
                if (cosBase instanceof COSObject) {
                    cosBase = ((COSObject)cosBase).getObject();
                }
                final PDOutputIntent oi = new PDOutputIntent((COSDictionary)cosBase);
                retval.add(oi);
            }
        }
        return retval;
    }
    
    public void addOutputIntent(final PDOutputIntent outputIntent) {
        COSArray array = (COSArray)this.root.getDictionaryObject(COSName.OUTPUT_INTENTS);
        if (array == null) {
            array = new COSArray();
            this.root.setItem(COSName.OUTPUT_INTENTS, array);
        }
        array.add(outputIntent.getCOSObject());
    }
    
    public void setOutputIntents(final List<PDOutputIntent> outputIntents) {
        final COSArray array = new COSArray();
        for (final PDOutputIntent intent : outputIntents) {
            array.add(intent.getCOSObject());
        }
        this.root.setItem(COSName.OUTPUT_INTENTS, array);
    }
    
    public PageMode getPageMode() {
        final String mode = this.root.getNameAsString(COSName.PAGE_MODE);
        if (mode != null) {
            try {
                return PageMode.fromString(mode);
            }
            catch (final IllegalArgumentException e) {
                return PageMode.USE_NONE;
            }
        }
        return PageMode.USE_NONE;
    }
    
    public void setPageMode(final PageMode mode) {
        this.root.setName(COSName.PAGE_MODE, mode.stringValue());
    }
    
    public PageLayout getPageLayout() {
        final String mode = this.root.getNameAsString(COSName.PAGE_LAYOUT);
        if (mode != null) {
            return PageLayout.fromString(mode);
        }
        return PageLayout.SINGLE_PAGE;
    }
    
    public void setPageLayout(final PageLayout layout) {
        this.root.setName(COSName.PAGE_LAYOUT, layout.stringValue());
    }
    
    public PDURIDictionary getURI() {
        final COSDictionary uri = (COSDictionary)this.root.getDictionaryObject(COSName.URI);
        return (uri == null) ? null : new PDURIDictionary(uri);
    }
    
    public void setURI(final PDURIDictionary uri) {
        this.root.setItem(COSName.URI, uri);
    }
    
    public PDStructureTreeRoot getStructureTreeRoot() {
        final COSDictionary dict = this.root.getCOSDictionary(COSName.STRUCT_TREE_ROOT);
        return (dict == null) ? null : new PDStructureTreeRoot(dict);
    }
    
    public void setStructureTreeRoot(final PDStructureTreeRoot treeRoot) {
        this.root.setItem(COSName.STRUCT_TREE_ROOT, treeRoot);
    }
    
    public String getLanguage() {
        return this.root.getString(COSName.LANG);
    }
    
    public void setLanguage(final String language) {
        this.root.setString(COSName.LANG, language);
    }
    
    public String getVersion() {
        return this.root.getNameAsString(COSName.VERSION);
    }
    
    public void setVersion(final String version) {
        this.root.setName(COSName.VERSION, version);
    }
    
    public PDPageLabels getPageLabels() throws IOException {
        final COSDictionary dict = (COSDictionary)this.root.getDictionaryObject(COSName.PAGE_LABELS);
        return (dict == null) ? null : new PDPageLabels(this.document, dict);
    }
    
    public void setPageLabels(final PDPageLabels labels) {
        this.root.setItem(COSName.PAGE_LABELS, labels);
    }
    
    public PDOptionalContentProperties getOCProperties() {
        final COSDictionary dict = (COSDictionary)this.root.getDictionaryObject(COSName.OCPROPERTIES);
        return (dict == null) ? null : new PDOptionalContentProperties(dict);
    }
    
    public void setOCProperties(final PDOptionalContentProperties ocProperties) {
        this.root.setItem(COSName.OCPROPERTIES, ocProperties);
        if (ocProperties != null && this.document.getVersion() < 1.5) {
            this.document.setVersion(1.5f);
        }
    }
    
    static {
        LOG = LogFactory.getLog(PDDocumentCatalog.class);
    }
}
