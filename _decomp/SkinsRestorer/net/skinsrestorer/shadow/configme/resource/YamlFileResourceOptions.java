// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.configme.resource;

import java.nio.charset.StandardCharsets;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.function.ToIntFunction;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import java.nio.charset.Charset;

public class YamlFileResourceOptions
{
    @NotNull
    private final Charset charset;
    @Nullable
    private final ToIntFunction<PropertyPathTraverser.PathElement> numberOfLinesBeforeFunction;
    private final int indentationSize;
    private final boolean splitDotPaths;
    
    protected YamlFileResourceOptions(@Nullable final Charset charset, @Nullable final ToIntFunction<PropertyPathTraverser.PathElement> numberOfLinesBeforeFunction, final int indentationSize, final boolean splitDotPaths) {
        this.charset = ((charset == null) ? StandardCharsets.UTF_8 : charset);
        this.numberOfLinesBeforeFunction = numberOfLinesBeforeFunction;
        this.indentationSize = indentationSize;
        this.splitDotPaths = splitDotPaths;
    }
    
    @NotNull
    public static Builder builder() {
        return new Builder();
    }
    
    @NotNull
    public Charset getCharset() {
        return this.charset;
    }
    
    public int getNumberOfEmptyLinesBefore(@NotNull final PropertyPathTraverser.PathElement pathElement) {
        return (this.numberOfLinesBeforeFunction == null) ? 0 : this.numberOfLinesBeforeFunction.applyAsInt(pathElement);
    }
    
    public int getIndentationSize() {
        return this.indentationSize;
    }
    
    public boolean splitDotPaths() {
        return this.splitDotPaths;
    }
    
    @NotNull
    public String getIndentation() {
        if (this.indentationSize == 4) {
            return "    ";
        }
        final StringBuilder sb = new StringBuilder(this.indentationSize);
        for (int i = 0; i < this.indentationSize; ++i) {
            sb.append(" ");
        }
        return sb.toString();
    }
    
    @Nullable
    protected final ToIntFunction<PropertyPathTraverser.PathElement> getIndentFunction() {
        return this.numberOfLinesBeforeFunction;
    }
    
    public static class Builder
    {
        private Charset charset;
        private ToIntFunction<PropertyPathTraverser.PathElement> numberOfLinesBeforeFunction;
        private int indentationSize;
        private boolean splitDotPaths;
        
        public Builder() {
            this.indentationSize = 4;
            this.splitDotPaths = true;
        }
        
        @NotNull
        public Builder charset(final Charset charset) {
            this.charset = charset;
            return this;
        }
        
        @NotNull
        public Builder numberOfLinesBeforeFunction(@NotNull final ToIntFunction<PropertyPathTraverser.PathElement> numberOfLinesBeforeFunction) {
            this.numberOfLinesBeforeFunction = numberOfLinesBeforeFunction;
            return this;
        }
        
        @NotNull
        public Builder indentationSize(final int indentationSize) {
            this.indentationSize = indentationSize;
            return this;
        }
        
        public Builder splitDotPaths(final boolean splitDotPaths) {
            this.splitDotPaths = splitDotPaths;
            return this;
        }
        
        @NotNull
        public YamlFileResourceOptions build() {
            return new YamlFileResourceOptions(this.charset, this.numberOfLinesBeforeFunction, this.indentationSize, this.splitDotPaths);
        }
    }
}
