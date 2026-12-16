// 
// Decompiled by Procyon v0.6.0
// 

package de.rototor.pdfbox.graphics2d;

import java.awt.Graphics;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.graphics.color.PDICCBased;
import java.awt.color.ICC_Profile;
import java.awt.color.ICC_ColorSpace;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import java.awt.Color;
import java.awt.image.ImageObserver;
import java.awt.image.BufferedImage;
import java.awt.Image;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import java.util.HashMap;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.color.PDColorSpace;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import java.lang.ref.SoftReference;
import java.util.Map;

public class PdfBoxGraphics2DLosslessImageEncoder implements IPdfBoxGraphics2DImageEncoder
{
    private Map<ImageSoftReference, SoftReference<PDImageXObject>> imageMap;
    private Map<ProfileSoftReference, SoftReference<PDColorSpace>> profileMap;
    private SoftReference<PDDocument> doc;
    
    public PdfBoxGraphics2DLosslessImageEncoder() {
        this.imageMap = new HashMap<ImageSoftReference, SoftReference<PDImageXObject>>();
        this.profileMap = new HashMap<ProfileSoftReference, SoftReference<PDColorSpace>>();
    }
    
    @Override
    public PDImageXObject encodeImage(final PDDocument document, final PDPageContentStream contentStream, final Image image) {
        BufferedImage bi;
        if (image instanceof BufferedImage) {
            bi = (BufferedImage)image;
        }
        else {
            final int width = image.getWidth(null);
            final int height = image.getHeight(null);
            bi = new BufferedImage(width, height, 6);
            final Graphics graphics = bi.getGraphics();
            if (!graphics.drawImage(image, 0, 0, null, null)) {
                throw new IllegalStateException("Not fully loaded images are not supported.");
            }
            graphics.dispose();
        }
        try {
            if (this.doc == null || this.doc.get() != document) {
                this.imageMap = new HashMap<ImageSoftReference, SoftReference<PDImageXObject>>();
                this.profileMap = new HashMap<ProfileSoftReference, SoftReference<PDColorSpace>>();
                this.doc = new SoftReference<PDDocument>(document);
            }
            final SoftReference<PDImageXObject> pdImageXObjectSoftReference = this.imageMap.get(new ImageSoftReference(image));
            PDImageXObject imageXObject = (pdImageXObjectSoftReference == null) ? null : pdImageXObjectSoftReference.get();
            if (imageXObject == null) {
                imageXObject = LosslessFactory.createFromImage(document, bi);
                if (bi.getColorModel().getColorSpace() instanceof ICC_ColorSpace) {
                    final ICC_Profile profile = ((ICC_ColorSpace)bi.getColorModel().getColorSpace()).getProfile();
                    if (((ICC_ColorSpace)bi.getColorModel().getColorSpace()).getProfile() != ICC_Profile.getInstance(1000)) {
                        final SoftReference<PDColorSpace> pdProfileRef = this.profileMap.get(new ProfileSoftReference(profile));
                        PDColorSpace pdProfile = (pdProfileRef == null) ? null : pdProfileRef.get();
                        if (pdProfile == null) {
                            pdProfile = imageXObject.getColorSpace();
                            if (pdProfile instanceof PDICCBased) {
                                this.profileMap.put(new ProfileSoftReference(profile), new SoftReference<PDColorSpace>(pdProfile));
                            }
                        }
                        imageXObject.setColorSpace(pdProfile);
                    }
                }
                this.imageMap.put(new ImageSoftReference(image), new SoftReference<PDImageXObject>(imageXObject));
            }
            return imageXObject;
        }
        catch (final IOException e) {
            throw new RuntimeException("Could not encode Image", e);
        }
    }
    
    private class ImageSoftReference extends SoftReference<Image>
    {
        ImageSoftReference(final Image referent) {
            super(referent);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null) {
                return false;
            }
            assert obj instanceof ImageSoftReference;
            return ((ImageSoftReference)obj).get() == this.get();
        }
        
        @Override
        public int hashCode() {
            final Image image = this.get();
            if (image == null) {
                return 0;
            }
            return image.hashCode();
        }
    }
    
    private class ProfileSoftReference extends SoftReference<ICC_Profile>
    {
        ProfileSoftReference(final ICC_Profile referent) {
            super(referent);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == null) {
                return false;
            }
            assert obj instanceof ProfileSoftReference;
            return ((ProfileSoftReference)obj).get() == this.get();
        }
        
        @Override
        public int hashCode() {
            final ICC_Profile image = this.get();
            if (image == null) {
                return 0;
            }
            return image.hashCode();
        }
    }
}
