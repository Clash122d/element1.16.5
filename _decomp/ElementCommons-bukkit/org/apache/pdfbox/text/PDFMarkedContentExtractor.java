// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.text;

import org.apache.pdfbox.pdmodel.PDPage;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.contentstream.operator.markedcontent.DrawObject;
import org.apache.pdfbox.contentstream.operator.markedcontent.EndMarkedContentSequence;
import org.apache.pdfbox.contentstream.operator.markedcontent.BeginMarkedContentSequence;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;
import org.apache.pdfbox.contentstream.operator.markedcontent.BeginMarkedContentSequenceWithProperties;
import java.util.HashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.io.IOException;
import java.util.Map;
import java.util.Deque;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;
import java.util.List;

public class PDFMarkedContentExtractor extends LegacyPDFStreamEngine
{
    private final boolean suppressDuplicateOverlappingText = true;
    private final List<PDMarkedContent> markedContents;
    private final Deque<PDMarkedContent> currentMarkedContents;
    private final Map<String, List<TextPosition>> characterListMapping;
    
    public PDFMarkedContentExtractor() throws IOException {
        this(null);
    }
    
    public PDFMarkedContentExtractor(final String encoding) throws IOException {
        this.markedContents = new ArrayList<PDMarkedContent>();
        this.currentMarkedContents = new ArrayDeque<PDMarkedContent>();
        this.characterListMapping = new HashMap<String, List<TextPosition>>();
        this.addOperator(new BeginMarkedContentSequenceWithProperties());
        this.addOperator(new BeginMarkedContentSequence());
        this.addOperator(new EndMarkedContentSequence());
        this.addOperator(new DrawObject());
    }
    
    private boolean within(final float first, final float second, final float variance) {
        return second > first - variance && second < first + variance;
    }
    
    @Override
    public void beginMarkedContentSequence(final COSName tag, final COSDictionary properties) {
        final PDMarkedContent markedContent = PDMarkedContent.create(tag, properties);
        if (this.currentMarkedContents.isEmpty()) {
            this.markedContents.add(markedContent);
        }
        else {
            final PDMarkedContent currentMarkedContent = this.currentMarkedContents.peek();
            if (currentMarkedContent != null) {
                currentMarkedContent.addMarkedContent(markedContent);
            }
        }
        this.currentMarkedContents.push(markedContent);
    }
    
    @Override
    public void endMarkedContentSequence() {
        if (!this.currentMarkedContents.isEmpty()) {
            this.currentMarkedContents.pop();
        }
    }
    
    public void xobject(final PDXObject xobject) {
        if (!this.currentMarkedContents.isEmpty()) {
            this.currentMarkedContents.peek().addXObject(xobject);
        }
    }
    
    @Override
    protected void processTextPosition(final TextPosition text) {
        boolean showCharacter = true;
        this.getClass();
        showCharacter = false;
        final String textCharacter = text.getUnicode();
        final float textX = text.getX();
        final float textY = text.getY();
        List<TextPosition> sameTextCharacters = this.characterListMapping.get(textCharacter);
        if (sameTextCharacters == null) {
            sameTextCharacters = new ArrayList<TextPosition>();
            this.characterListMapping.put(textCharacter, sameTextCharacters);
        }
        boolean suppressCharacter = false;
        final float tolerance = text.getWidth() / textCharacter.length() / 3.0f;
        for (final TextPosition character : sameTextCharacters) {
            final TextPosition sameTextCharacter = character;
            final String charCharacter = character.getUnicode();
            final float charX = character.getX();
            final float charY = character.getY();
            if (charCharacter != null && this.within(charX, textX, tolerance) && this.within(charY, textY, tolerance)) {
                suppressCharacter = true;
                break;
            }
        }
        if (!suppressCharacter) {
            sameTextCharacters.add(text);
            showCharacter = true;
        }
        if (showCharacter) {
            final List<TextPosition> textList = new ArrayList<TextPosition>();
            if (textList.isEmpty()) {
                textList.add(text);
            }
            else {
                final TextPosition previousTextPosition = textList.get(textList.size() - 1);
                if (text.isDiacritic() && previousTextPosition.contains(text)) {
                    previousTextPosition.mergeDiacritic(text);
                }
                else if (previousTextPosition.isDiacritic() && text.contains(previousTextPosition)) {
                    text.mergeDiacritic(previousTextPosition);
                    textList.remove(textList.size() - 1);
                    textList.add(text);
                }
                else {
                    textList.add(text);
                }
            }
            if (!this.currentMarkedContents.isEmpty()) {
                this.currentMarkedContents.peek().addText(text);
            }
        }
    }
    
    public List<PDMarkedContent> getMarkedContents() {
        return this.markedContents;
    }
}
