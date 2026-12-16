// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.annotation.layout;

import java.io.IOException;
import java.util.List;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;

public class PlainTextFormatter
{
    private static final int FONTSCALE = 1000;
    private final AppearanceStyle appearanceStyle;
    private final boolean wrapLines;
    private final float width;
    private final PDAppearanceContentStream contents;
    private final PlainText textContent;
    private final TextAlign textAlignment;
    private float horizontalOffset;
    private float verticalOffset;
    
    private PlainTextFormatter(final Builder builder) {
        this.appearanceStyle = builder.appearanceStyle;
        this.wrapLines = builder.wrapLines;
        this.width = builder.width;
        this.contents = builder.contents;
        this.textContent = builder.textContent;
        this.textAlignment = builder.textAlignment;
        this.horizontalOffset = builder.horizontalOffset;
        this.verticalOffset = builder.verticalOffset;
    }
    
    public void format() throws IOException {
        if (this.textContent != null && !this.textContent.getParagraphs().isEmpty()) {
            boolean isFirstParagraph = true;
            for (final PlainText.Paragraph paragraph : this.textContent.getParagraphs()) {
                if (this.wrapLines) {
                    final List<PlainText.Line> lines = paragraph.getLines(this.appearanceStyle.getFont(), this.appearanceStyle.getFontSize(), this.width);
                    this.processLines(lines, isFirstParagraph);
                    isFirstParagraph = false;
                }
                else {
                    float startOffset = 0.0f;
                    final float lineWidth = this.appearanceStyle.getFont().getStringWidth(paragraph.getText()) * this.appearanceStyle.getFontSize() / 1000.0f;
                    if (lineWidth < this.width) {
                        switch (this.textAlignment) {
                            case CENTER: {
                                startOffset = (this.width - lineWidth) / 2.0f;
                                break;
                            }
                            case RIGHT: {
                                startOffset = this.width - lineWidth;
                                break;
                            }
                            default: {
                                startOffset = 0.0f;
                                break;
                            }
                        }
                    }
                    this.contents.newLineAtOffset(this.horizontalOffset + startOffset, this.verticalOffset);
                    this.contents.showText(paragraph.getText());
                }
            }
        }
    }
    
    private void processLines(final List<PlainText.Line> lines, final boolean isFirstParagraph) throws IOException {
        float lastPos = 0.0f;
        float startOffset = 0.0f;
        float interWordSpacing = 0.0f;
        for (final PlainText.Line line : lines) {
            switch (this.textAlignment) {
                case CENTER: {
                    startOffset = (this.width - line.getWidth()) / 2.0f;
                    break;
                }
                case RIGHT: {
                    startOffset = this.width - line.getWidth();
                    break;
                }
                case JUSTIFY: {
                    if (lines.indexOf(line) != lines.size() - 1) {
                        interWordSpacing = line.getInterWordSpacing(this.width);
                        break;
                    }
                    break;
                }
                default: {
                    startOffset = 0.0f;
                    break;
                }
            }
            final float offset = -lastPos + startOffset + this.horizontalOffset;
            if (lines.indexOf(line) == 0 && isFirstParagraph) {
                this.contents.newLineAtOffset(offset, this.verticalOffset);
            }
            else {
                this.verticalOffset -= this.appearanceStyle.getLeading();
                this.contents.newLineAtOffset(offset, -this.appearanceStyle.getLeading());
            }
            lastPos += offset;
            final List<PlainText.Word> words = line.getWords();
            for (final PlainText.Word word : words) {
                this.contents.showText(word.getText());
                final float wordWidth = (float)word.getAttributes().getIterator().getAttribute(PlainText.TextAttribute.WIDTH);
                if (words.indexOf(word) != words.size() - 1) {
                    this.contents.newLineAtOffset(wordWidth + interWordSpacing, 0.0f);
                    lastPos = lastPos + wordWidth + interWordSpacing;
                }
            }
        }
        this.horizontalOffset -= lastPos;
    }
    
    enum TextAlign
    {
        LEFT(0), 
        CENTER(1), 
        RIGHT(2), 
        JUSTIFY(4);
        
        private final int alignment;
        
        private TextAlign(final int alignment) {
            this.alignment = alignment;
        }
        
        int getTextAlign() {
            return this.alignment;
        }
        
        public static TextAlign valueOf(final int alignment) {
            for (final TextAlign textAlignment : values()) {
                if (textAlignment.getTextAlign() == alignment) {
                    return textAlignment;
                }
            }
            return TextAlign.LEFT;
        }
    }
    
    public static class Builder
    {
        private PDAppearanceContentStream contents;
        private AppearanceStyle appearanceStyle;
        private boolean wrapLines;
        private float width;
        private PlainText textContent;
        private TextAlign textAlignment;
        private float horizontalOffset;
        private float verticalOffset;
        
        public Builder(final PDAppearanceContentStream contents) {
            this.wrapLines = false;
            this.width = 0.0f;
            this.textAlignment = TextAlign.LEFT;
            this.horizontalOffset = 0.0f;
            this.verticalOffset = 0.0f;
            this.contents = contents;
        }
        
        public Builder style(final AppearanceStyle appearanceStyle) {
            this.appearanceStyle = appearanceStyle;
            return this;
        }
        
        public Builder wrapLines(final boolean wrapLines) {
            this.wrapLines = wrapLines;
            return this;
        }
        
        public Builder width(final float width) {
            this.width = width;
            return this;
        }
        
        public Builder textAlign(final int alignment) {
            this.textAlignment = TextAlign.valueOf(alignment);
            return this;
        }
        
        public Builder textAlign(final TextAlign alignment) {
            this.textAlignment = alignment;
            return this;
        }
        
        public Builder text(final PlainText textContent) {
            this.textContent = textContent;
            return this;
        }
        
        public Builder initialOffset(final float horizontalOffset, final float verticalOffset) {
            this.horizontalOffset = horizontalOffset;
            this.verticalOffset = verticalOffset;
            return this;
        }
        
        public PlainTextFormatter build() {
            return new PlainTextFormatter(this, null);
        }
    }
}
