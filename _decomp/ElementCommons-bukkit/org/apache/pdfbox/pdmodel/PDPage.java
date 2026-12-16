// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDViewportDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.AnnotationFilter;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDTransition;
import org.apache.pdfbox.pdmodel.interactive.action.PDPageAdditionalActions;
import org.apache.pdfbox.pdmodel.common.PDMetadata;
import org.apache.pdfbox.pdmodel.common.COSArrayList;
import org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThreadBead;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.util.Matrix;
import java.io.IOException;
import java.util.Enumeration;
import java.io.SequenceInputStream;
import java.util.Collection;
import java.util.Collections;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSStream;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.common.PDStream;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.cos.COSDictionary;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import org.apache.pdfbox.contentstream.PDContentStream;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public class PDPage implements COSObjectable, PDContentStream
{
    private static final Log LOG;
    private final COSDictionary page;
    private PDResources pageResources;
    private ResourceCache resourceCache;
    private PDRectangle mediaBox;
    
    public PDPage() {
        this(PDRectangle.LETTER);
    }
    
    public PDPage(final PDRectangle mediaBox) {
        (this.page = new COSDictionary()).setItem(COSName.TYPE, COSName.PAGE);
        this.page.setItem(COSName.MEDIA_BOX, mediaBox);
    }
    
    public PDPage(final COSDictionary pageDictionary) {
        this.page = pageDictionary;
    }
    
    PDPage(final COSDictionary pageDictionary, final ResourceCache resourceCache) {
        this.page = pageDictionary;
        this.resourceCache = resourceCache;
    }
    
    @Override
    public COSDictionary getCOSObject() {
        return this.page;
    }
    
    public Iterator<PDStream> getContentStreams() {
        final List<PDStream> streams = new ArrayList<PDStream>();
        final COSBase base = this.page.getDictionaryObject(COSName.CONTENTS);
        if (base instanceof COSStream) {
            streams.add(new PDStream((COSStream)base));
        }
        else if (base instanceof COSArray && ((COSArray)base).size() > 0) {
            final COSArray array = (COSArray)base;
            for (int i = 0; i < array.size(); ++i) {
                final COSStream stream = (COSStream)array.getObject(i);
                streams.add(new PDStream(stream));
            }
        }
        return streams.iterator();
    }
    
    @Override
    public InputStream getContents() throws IOException {
        final COSBase base = this.page.getDictionaryObject(COSName.CONTENTS);
        if (base instanceof COSStream) {
            return ((COSStream)base).createInputStream();
        }
        if (base instanceof COSArray && ((COSArray)base).size() > 0) {
            final COSArray streams = (COSArray)base;
            final byte[] delimiter = { 10 };
            final List<InputStream> inputStreams = new ArrayList<InputStream>();
            for (int i = 0; i < streams.size(); ++i) {
                final COSBase strm = streams.getObject(i);
                if (strm instanceof COSStream) {
                    final COSStream stream = (COSStream)strm;
                    inputStreams.add(stream.createInputStream());
                    inputStreams.add(new ByteArrayInputStream(delimiter));
                }
            }
            return new SequenceInputStream(Collections.enumeration(inputStreams));
        }
        return new ByteArrayInputStream(new byte[0]);
    }
    
    public boolean hasContents() {
        final COSBase contents = this.page.getDictionaryObject(COSName.CONTENTS);
        if (contents instanceof COSStream) {
            return ((COSStream)contents).size() > 0;
        }
        return contents instanceof COSArray && ((COSArray)contents).size() > 0;
    }
    
    @Override
    public PDResources getResources() {
        if (this.pageResources == null) {
            final COSBase base = PDPageTree.getInheritableAttribute(this.page, COSName.RESOURCES);
            if (base instanceof COSDictionary) {
                this.pageResources = new PDResources((COSDictionary)base, this.resourceCache);
            }
        }
        return this.pageResources;
    }
    
    public void setResources(final PDResources resources) {
        this.pageResources = resources;
        if (resources != null) {
            this.page.setItem(COSName.RESOURCES, resources);
        }
        else {
            this.page.removeItem(COSName.RESOURCES);
        }
    }
    
    public int getStructParents() {
        return this.page.getInt(COSName.STRUCT_PARENTS);
    }
    
    public void setStructParents(final int structParents) {
        this.page.setInt(COSName.STRUCT_PARENTS, structParents);
    }
    
    @Override
    public PDRectangle getBBox() {
        return this.getCropBox();
    }
    
    @Override
    public Matrix getMatrix() {
        return new Matrix();
    }
    
    public PDRectangle getMediaBox() {
        if (this.mediaBox == null) {
            final COSBase base = PDPageTree.getInheritableAttribute(this.page, COSName.MEDIA_BOX);
            if (base instanceof COSArray) {
                this.mediaBox = new PDRectangle((COSArray)base);
            }
        }
        if (this.mediaBox == null) {
            PDPage.LOG.debug("Can't find MediaBox, will use U.S. Letter");
            this.mediaBox = PDRectangle.LETTER;
        }
        return this.mediaBox;
    }
    
    public void setMediaBox(final PDRectangle mediaBox) {
        this.mediaBox = mediaBox;
        if (mediaBox == null) {
            this.page.removeItem(COSName.MEDIA_BOX);
        }
        else {
            this.page.setItem(COSName.MEDIA_BOX, mediaBox);
        }
    }
    
    public PDRectangle getCropBox() {
        final COSBase base = PDPageTree.getInheritableAttribute(this.page, COSName.CROP_BOX);
        if (base instanceof COSArray) {
            return this.clipToMediaBox(new PDRectangle((COSArray)base));
        }
        return this.getMediaBox();
    }
    
    public void setCropBox(final PDRectangle cropBox) {
        if (cropBox == null) {
            this.page.removeItem(COSName.CROP_BOX);
        }
        else {
            this.page.setItem(COSName.CROP_BOX, cropBox.getCOSArray());
        }
    }
    
    public PDRectangle getBleedBox() {
        final COSBase base = this.page.getDictionaryObject(COSName.BLEED_BOX);
        if (base instanceof COSArray) {
            return this.clipToMediaBox(new PDRectangle((COSArray)base));
        }
        return this.getCropBox();
    }
    
    public void setBleedBox(final PDRectangle bleedBox) {
        if (bleedBox == null) {
            this.page.removeItem(COSName.BLEED_BOX);
        }
        else {
            this.page.setItem(COSName.BLEED_BOX, bleedBox);
        }
    }
    
    public PDRectangle getTrimBox() {
        final COSBase base = this.page.getDictionaryObject(COSName.TRIM_BOX);
        if (base instanceof COSArray) {
            return this.clipToMediaBox(new PDRectangle((COSArray)base));
        }
        return this.getCropBox();
    }
    
    public void setTrimBox(final PDRectangle trimBox) {
        if (trimBox == null) {
            this.page.removeItem(COSName.TRIM_BOX);
        }
        else {
            this.page.setItem(COSName.TRIM_BOX, trimBox);
        }
    }
    
    public PDRectangle getArtBox() {
        final COSBase base = this.page.getDictionaryObject(COSName.ART_BOX);
        if (base instanceof COSArray) {
            return this.clipToMediaBox(new PDRectangle((COSArray)base));
        }
        return this.getCropBox();
    }
    
    public void setArtBox(final PDRectangle artBox) {
        if (artBox == null) {
            this.page.removeItem(COSName.ART_BOX);
        }
        else {
            this.page.setItem(COSName.ART_BOX, artBox);
        }
    }
    
    private PDRectangle clipToMediaBox(final PDRectangle box) {
        final PDRectangle mediaBox = this.getMediaBox();
        final PDRectangle result = new PDRectangle();
        result.setLowerLeftX(Math.max(mediaBox.getLowerLeftX(), box.getLowerLeftX()));
        result.setLowerLeftY(Math.max(mediaBox.getLowerLeftY(), box.getLowerLeftY()));
        result.setUpperRightX(Math.min(mediaBox.getUpperRightX(), box.getUpperRightX()));
        result.setUpperRightY(Math.min(mediaBox.getUpperRightY(), box.getUpperRightY()));
        return result;
    }
    
    public int getRotation() {
        final COSBase obj = PDPageTree.getInheritableAttribute(this.page, COSName.ROTATE);
        if (obj instanceof COSNumber) {
            final int rotationAngle = ((COSNumber)obj).intValue();
            if (rotationAngle % 90 == 0) {
                return (rotationAngle % 360 + 360) % 360;
            }
        }
        return 0;
    }
    
    public void setRotation(final int rotation) {
        this.page.setInt(COSName.ROTATE, rotation);
    }
    
    public void setContents(final PDStream contents) {
        this.page.setItem(COSName.CONTENTS, contents);
    }
    
    public void setContents(final List<PDStream> contents) {
        final COSArray array = new COSArray();
        for (final PDStream stream : contents) {
            array.add(stream);
        }
        this.page.setItem(COSName.CONTENTS, array);
    }
    
    public List<PDThreadBead> getThreadBeads() {
        COSArray beads = (COSArray)this.page.getDictionaryObject(COSName.B);
        if (beads == null) {
            beads = new COSArray();
        }
        final List<PDThreadBead> pdObjects = new ArrayList<PDThreadBead>();
        for (int i = 0; i < beads.size(); ++i) {
            final COSBase base = beads.getObject(i);
            PDThreadBead bead = null;
            if (base instanceof COSDictionary) {
                bead = new PDThreadBead((COSDictionary)base);
            }
            pdObjects.add(bead);
        }
        return new COSArrayList<PDThreadBead>(pdObjects, beads);
    }
    
    public void setThreadBeads(final List<PDThreadBead> beads) {
        this.page.setItem(COSName.B, COSArrayList.converterToCOSArray(beads));
    }
    
    public PDMetadata getMetadata() {
        PDMetadata retval = null;
        final COSBase base = this.page.getDictionaryObject(COSName.METADATA);
        if (base instanceof COSStream) {
            retval = new PDMetadata((COSStream)base);
        }
        return retval;
    }
    
    public void setMetadata(final PDMetadata meta) {
        this.page.setItem(COSName.METADATA, meta);
    }
    
    public PDPageAdditionalActions getActions() {
        final COSBase base = this.page.getDictionaryObject(COSName.AA);
        COSDictionary addAct;
        if (base instanceof COSDictionary) {
            addAct = (COSDictionary)base;
        }
        else {
            addAct = new COSDictionary();
            this.page.setItem(COSName.AA, addAct);
        }
        return new PDPageAdditionalActions(addAct);
    }
    
    public void setActions(final PDPageAdditionalActions actions) {
        this.page.setItem(COSName.AA, actions);
    }
    
    public PDTransition getTransition() {
        final COSBase base = this.page.getDictionaryObject(COSName.TRANS);
        return (base instanceof COSDictionary) ? new PDTransition((COSDictionary)base) : null;
    }
    
    public void setTransition(final PDTransition transition) {
        this.page.setItem(COSName.TRANS, transition);
    }
    
    public void setTransition(final PDTransition transition, final float duration) {
        this.page.setItem(COSName.TRANS, transition);
        this.page.setItem(COSName.DUR, new COSFloat(duration));
    }
    
    public List<PDAnnotation> getAnnotations() throws IOException {
        return this.getAnnotations(new AnnotationFilter() {
            @Override
            public boolean accept(final PDAnnotation annotation) {
                return true;
            }
        });
    }
    
    public List<PDAnnotation> getAnnotations(final AnnotationFilter annotationFilter) throws IOException {
        final COSBase base = this.page.getDictionaryObject(COSName.ANNOTS);
        if (base instanceof COSArray) {
            final COSArray annots = (COSArray)base;
            final List<PDAnnotation> actuals = new ArrayList<PDAnnotation>();
            for (int i = 0; i < annots.size(); ++i) {
                final COSBase item = annots.getObject(i);
                if (item != null) {
                    final PDAnnotation createdAnnotation = PDAnnotation.createAnnotation(item);
                    if (annotationFilter.accept(createdAnnotation)) {
                        actuals.add(createdAnnotation);
                    }
                }
            }
            return new COSArrayList<PDAnnotation>(actuals, annots);
        }
        return new COSArrayList<PDAnnotation>(this.page, COSName.ANNOTS);
    }
    
    public void setAnnotations(final List<PDAnnotation> annotations) {
        this.page.setItem(COSName.ANNOTS, COSArrayList.converterToCOSArray(annotations));
    }
    
    @Override
    public boolean equals(final Object other) {
        return other instanceof PDPage && ((PDPage)other).getCOSObject() == this.getCOSObject();
    }
    
    @Override
    public int hashCode() {
        return this.page.hashCode();
    }
    
    public ResourceCache getResourceCache() {
        return this.resourceCache;
    }
    
    public List<PDViewportDictionary> getViewports() {
        final COSBase base = this.page.getDictionaryObject(COSName.VP);
        if (!(base instanceof COSArray)) {
            return null;
        }
        final COSArray array = (COSArray)base;
        final List<PDViewportDictionary> viewports = new ArrayList<PDViewportDictionary>();
        for (int i = 0; i < array.size(); ++i) {
            final COSBase base2 = array.getObject(i);
            if (base2 instanceof COSDictionary) {
                viewports.add(new PDViewportDictionary((COSDictionary)base2));
            }
            else {
                PDPage.LOG.warn("Array element " + base2 + " is skipped, must be a (viewport) dictionary");
            }
        }
        return viewports;
    }
    
    public void setViewports(final List<PDViewportDictionary> viewports) {
        if (viewports == null) {
            this.page.removeItem(COSName.VP);
            return;
        }
        final COSArray array = new COSArray();
        for (final PDViewportDictionary viewport : viewports) {
            array.add(viewport);
        }
        this.page.setItem(COSName.VP, array);
    }
    
    public float getUserUnit() {
        final float userUnit = this.page.getFloat(COSName.USER_UNIT, 1.0f);
        return (userUnit > 0.0f) ? userUnit : 1.0f;
    }
    
    public void setUserUnit(final float userUnit) {
        if (userUnit <= 0.0f) {
            throw new IllegalArgumentException("User unit must be positive");
        }
        this.page.setFloat(COSName.USER_UNIT, userUnit);
    }
    
    static {
        LOG = LogFactory.getLog(PDPage.class);
    }
}
