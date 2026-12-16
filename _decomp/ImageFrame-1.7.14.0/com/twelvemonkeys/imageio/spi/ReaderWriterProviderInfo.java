// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.spi;

import javax.imageio.stream.ImageOutputStream;
import javax.imageio.stream.ImageInputStream;
import com.twelvemonkeys.lang.Validate;

public abstract class ReaderWriterProviderInfo extends ProviderInfo
{
    private final String[] formatNames;
    private final String[] suffixes;
    private final String[] mimeTypes;
    private final String readerClassName;
    private final String[] readerSpiClassNames;
    private final Class<?>[] inputTypes;
    private final String writerClassName;
    private final String[] writerSpiClassNames;
    private final Class<?>[] outputTypes;
    private final boolean supportsStandardStreamMetadata;
    private final String nativeStreamMetadataFormatName;
    private final String nativeStreamMetadataFormatClassName;
    private final String[] extraStreamMetadataFormatNames;
    private final String[] extraStreamMetadataFormatClassNames;
    private final boolean supportsStandardImageMetadata;
    private final String nativeImageMetadataFormatName;
    private final String nativeImageMetadataFormatClassName;
    private final String[] extraImageMetadataFormatNames;
    private final String[] extraImageMetadataFormatClassNames;
    
    protected ReaderWriterProviderInfo(final Class<? extends ReaderWriterProviderInfo> clazz, final String[] formatNames, final String[] suffixes, final String[] mimeTypes, final String readerClassName, final String[] readerSpiClassNames, final String writerClassName, final String[] writerSpiClassNames, final boolean supportsStandardStreamMetadata, final String nativeStreamMetadataFormatName, final String nativeStreamMetadataFormatClassName, final String[] extraStreamMetadataFormatNames, final String[] extraStreamMetadataFormatClassNames, final boolean supportsStandardImageMetadata, final String nativeImageMetadataFormatName, final String nativeImageMetadataFormatClassName, final String[] extraImageMetadataFormatNames, final String[] extraImageMetadataFormatClassNames) {
        super(Validate.notNull(clazz).getPackage());
        this.inputTypes = new Class[] { ImageInputStream.class };
        this.outputTypes = new Class[] { ImageOutputStream.class };
        this.formatNames = formatNames;
        this.suffixes = suffixes;
        this.mimeTypes = mimeTypes;
        this.readerClassName = readerClassName;
        this.readerSpiClassNames = readerSpiClassNames;
        this.writerClassName = writerClassName;
        this.writerSpiClassNames = writerSpiClassNames;
        this.supportsStandardStreamMetadata = supportsStandardStreamMetadata;
        this.nativeStreamMetadataFormatName = nativeStreamMetadataFormatName;
        this.nativeStreamMetadataFormatClassName = nativeStreamMetadataFormatClassName;
        this.extraStreamMetadataFormatNames = extraStreamMetadataFormatNames;
        this.extraStreamMetadataFormatClassNames = extraStreamMetadataFormatClassNames;
        this.supportsStandardImageMetadata = supportsStandardImageMetadata;
        this.nativeImageMetadataFormatName = nativeImageMetadataFormatName;
        this.nativeImageMetadataFormatClassName = nativeImageMetadataFormatClassName;
        this.extraImageMetadataFormatNames = extraImageMetadataFormatNames;
        this.extraImageMetadataFormatClassNames = extraImageMetadataFormatClassNames;
    }
    
    public String[] formatNames() {
        return this.formatNames;
    }
    
    public String[] suffixes() {
        return this.suffixes;
    }
    
    public String[] mimeTypes() {
        return this.mimeTypes;
    }
    
    public String readerClassName() {
        return this.readerClassName;
    }
    
    public String[] readerSpiClassNames() {
        return this.readerSpiClassNames;
    }
    
    public Class[] inputTypes() {
        return this.inputTypes;
    }
    
    public String writerClassName() {
        return this.writerClassName;
    }
    
    public String[] writerSpiClassNames() {
        return this.writerSpiClassNames;
    }
    
    public Class[] outputTypes() {
        return this.outputTypes;
    }
    
    public boolean supportsStandardStreamMetadataFormat() {
        return this.supportsStandardStreamMetadata;
    }
    
    public String nativeStreamMetadataFormatName() {
        return this.nativeStreamMetadataFormatName;
    }
    
    public String nativeStreamMetadataFormatClassName() {
        return this.nativeStreamMetadataFormatClassName;
    }
    
    public String[] extraStreamMetadataFormatNames() {
        return this.extraStreamMetadataFormatNames;
    }
    
    public String[] extraStreamMetadataFormatClassNames() {
        return this.extraStreamMetadataFormatClassNames;
    }
    
    public boolean supportsStandardImageMetadataFormat() {
        return this.supportsStandardImageMetadata;
    }
    
    public String nativeImageMetadataFormatName() {
        return this.nativeImageMetadataFormatName;
    }
    
    public String nativeImageMetadataFormatClassName() {
        return this.nativeImageMetadataFormatClassName;
    }
    
    public String[] extraImageMetadataFormatNames() {
        return this.extraImageMetadataFormatNames;
    }
    
    public String[] extraImageMetadataFormatClassNames() {
        return this.extraImageMetadataFormatClassNames;
    }
}
