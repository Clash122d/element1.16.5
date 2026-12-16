// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.plugins.webp;

import com.twelvemonkeys.lang.Validate;
import javax.imageio.ImageTypeSpecifier;
import com.twelvemonkeys.imageio.StandardImageMetadataSupport;

final class WebPImageMetadata extends StandardImageMetadataSupport
{
    WebPImageMetadata(final ImageTypeSpecifier imageTypeSpecifier, final VP8xChunk vp8xChunk) {
        super(StandardImageMetadataSupport.builder(imageTypeSpecifier).withCompressionTypeName(Validate.notNull(vp8xChunk, "header").isLossless ? "VP8L" : "VP8").withCompressionLossless(vp8xChunk.isLossless).withPixelAspectRatio(1.0).withFormatVersion("1.0"));
    }
}
