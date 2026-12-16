// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio;

import java.util.Arrays;
import javax.imageio.metadata.IIOInvalidTreeException;
import org.w3c.dom.Node;
import javax.imageio.metadata.IIOMetadata;

public abstract class AbstractMetadata extends IIOMetadata implements Cloneable
{
    protected AbstractMetadata(final boolean standardMetadataFormatSupported, final String nativeMetadataFormatName, final String nativeMetadataFormatClassName, final String[] extraMetadataFormatNames, final String[] extraMetadataFormatClassNames) {
        super(standardMetadataFormatSupported, nativeMetadataFormatName, nativeMetadataFormatClassName, extraMetadataFormatNames, extraMetadataFormatClassNames);
    }
    
    protected AbstractMetadata() {
        super(true, null, null, null, null);
    }
    
    @Override
    public boolean isReadOnly() {
        return true;
    }
    
    @Override
    public Node getAsTree(final String s) {
        this.validateFormatName(s);
        if (s.equals(this.nativeMetadataFormatName)) {
            return this.getNativeTree();
        }
        if (s.equals("javax_imageio_1.0")) {
            return this.getStandardTree();
        }
        return null;
    }
    
    protected Node getNativeTree() {
        throw new UnsupportedOperationException("getNativeTree");
    }
    
    @Override
    public void mergeTree(final String s, final Node offendingNode) throws IIOInvalidTreeException {
        this.assertMutable();
        this.validateFormatName(s);
        if (!offendingNode.getNodeName().equals(s)) {
            throw new IIOInvalidTreeException("Root must be " + s, offendingNode);
        }
    }
    
    @Override
    public void reset() {
        this.assertMutable();
    }
    
    protected final void assertMutable() {
        if (this.isReadOnly()) {
            throw new IllegalStateException("Metadata is read-only");
        }
    }
    
    protected final void validateFormatName(final String anObject) {
        final String[] metadataFormatNames = this.getMetadataFormatNames();
        if (metadataFormatNames != null) {
            final String[] array = metadataFormatNames;
            for (int length = array.length, i = 0; i < length; ++i) {
                if (array[i].equals(anObject)) {
                    return;
                }
            }
        }
        throw new IllegalArgumentException(String.format("Unsupported format name: \"%s\". Expected one of %s", anObject, Arrays.toString(metadataFormatNames)));
    }
    
    protected static String toListString(final short[] a) {
        final String string = Arrays.toString(a);
        return string.substring(1, string.length() - 1);
    }
}
