// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.text.AttributedString;
import java.text.BreakIterator;
import org.apache.pdfbox.pdmodel.font.PDFont;
import java.text.AttributedCharacterIterator;
import java.util.Iterator;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

class PlainText
{
    private static final float FONTSCALE = 1000.0f;
    private final List<Paragraph> paragraphs;
    
    PlainText(final String textValue) {
        this.paragraphs = new ArrayList<Paragraph>();
        if (textValue.isEmpty()) {
            this.paragraphs.add(new Paragraph(""));
        }
        else {
            final List<String> parts = Arrays.asList(textValue.replaceAll("\t", " ").split("\\r\\n|\\n|\\r|\\u2028|\\u2029"));
            for (String part : parts) {
                if (part.length() == 0) {
                    part = " ";
                }
                this.paragraphs.add(new Paragraph(part));
            }
        }
    }
    
    PlainText(final List<String> listValue) {
        this.paragraphs = new ArrayList<Paragraph>();
        for (final String part : listValue) {
            this.paragraphs.add(new Paragraph(part));
        }
    }
    
    List<Paragraph> getParagraphs() {
        return this.paragraphs;
    }
    
    static class TextAttribute extends AttributedCharacterIterator.Attribute
    {
        private static final long serialVersionUID = -3138885145941283005L;
        public static final AttributedCharacterIterator.Attribute WIDTH;
        
        protected TextAttribute(final String name) {
            super(name);
        }
        
        static {
            WIDTH = new TextAttribute("width");
        }
    }
    
    static class Paragraph
    {
        private final String textContent;
        
        Paragraph(final String text) {
            this.textContent = text;
        }
        
        String getText() {
            return this.textContent;
        }
        
        List<Line> getLines(final PDFont font, final float fontSize, final float width) throws IOException {
            final BreakIterator iterator = BreakIterator.getLineInstance();
            iterator.setText(this.textContent);
            final float scale = fontSize / 1000.0f;
            int start = iterator.first();
            int end = iterator.next();
            float lineWidth = 0.0f;
            final List<Line> textLines = new ArrayList<Line>();
            Line textLine = new Line();
            while (end != -1) {
                String word = this.textContent.substring(start, end);
                float wordWidth = font.getStringWidth(word) * scale;
                boolean wordNeedsSplit = false;
                int splitOffset = end - start;
                lineWidth += wordWidth;
                if (lineWidth >= width && Character.isWhitespace(word.charAt(word.length() - 1))) {
                    final float whitespaceWidth = font.getStringWidth(word.substring(word.length() - 1)) * scale;
                    lineWidth -= whitespaceWidth;
                }
                if (lineWidth >= width && !textLine.getWords().isEmpty()) {
                    textLine.setWidth(textLine.calculateWidth(font, fontSize));
                    textLines.add(textLine);
                    textLine = new Line();
                    lineWidth = font.getStringWidth(word) * scale;
                }
                if (wordWidth > width && textLine.getWords().isEmpty()) {
                    wordNeedsSplit = true;
                    String substring;
                    float substringWidth;
                    do {
                        --splitOffset;
                        substring = word.substring(0, splitOffset);
                        substringWidth = font.getStringWidth(substring) * scale;
                    } while (substringWidth >= width);
                    word = substring;
                    wordWidth = (lineWidth = font.getStringWidth(word) * scale);
                }
                final AttributedString as = new AttributedString(word);
                as.addAttribute(TextAttribute.WIDTH, wordWidth);
                final Word wordInstance = new Word(word);
                wordInstance.setAttributes(as);
                textLine.addWord(wordInstance);
                if (wordNeedsSplit) {
                    start += splitOffset;
                }
                else {
                    start = end;
                    end = iterator.next();
                }
            }
            textLine.setWidth(textLine.calculateWidth(font, fontSize));
            textLines.add(textLine);
            return textLines;
        }
    }
    
    static class Line
    {
        private final List<Word> words;
        private float lineWidth;
        
        Line() {
            this.words = new ArrayList<Word>();
        }
        
        float getWidth() {
            return this.lineWidth;
        }
        
        void setWidth(final float width) {
            this.lineWidth = width;
        }
        
        float calculateWidth(final PDFont font, final float fontSize) throws IOException {
            final float scale = fontSize / 1000.0f;
            float calculatedWidth = 0.0f;
            for (final Word word : this.words) {
                calculatedWidth += (float)word.getAttributes().getIterator().getAttribute(TextAttribute.WIDTH);
                final String text = word.getText();
                if (this.words.indexOf(word) == this.words.size() - 1 && Character.isWhitespace(text.charAt(text.length() - 1))) {
                    final float whitespaceWidth = font.getStringWidth(text.substring(text.length() - 1)) * scale;
                    calculatedWidth -= whitespaceWidth;
                }
            }
            return calculatedWidth;
        }
        
        List<Word> getWords() {
            return this.words;
        }
        
        float getInterWordSpacing(final float width) {
            return (width - this.lineWidth) / (this.words.size() - 1);
        }
        
        void addWord(final Word word) {
            this.words.add(word);
        }
    }
    
    static class Word
    {
        private AttributedString attributedString;
        private final String textContent;
        
        Word(final String text) {
            this.textContent = text;
        }
        
        String getText() {
            return this.textContent;
        }
        
        AttributedString getAttributes() {
            return this.attributedString;
        }
        
        void setAttributes(final AttributedString as) {
            this.attributedString = as;
        }
    }
}
