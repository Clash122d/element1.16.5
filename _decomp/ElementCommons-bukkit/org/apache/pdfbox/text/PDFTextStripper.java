// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.text;

import java.io.BufferedInputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.Collection;
import java.text.Normalizer;
import java.util.StringTokenizer;
import java.io.Reader;
import java.io.LineNumberReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.text.Bidi;
import java.util.LinkedList;
import java.util.SortedSet;
import java.util.SortedMap;
import java.util.Collections;
import java.util.Comparator;
import org.apache.pdfbox.util.QuickSort;
import org.apache.pdfbox.pdmodel.interactive.pagenavigation.PDThreadBead;
import java.util.Iterator;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageTree;
import java.io.StringWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.regex.Pattern;
import java.io.Writer;
import org.apache.pdfbox.pdmodel.PDDocument;
import java.util.TreeSet;
import java.util.TreeMap;
import java.util.Map;
import java.util.ArrayList;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.util.List;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.outline.PDOutlineItem;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PDFTextStripper extends LegacyPDFStreamEngine
{
    private static float defaultIndentThreshold;
    private static float defaultDropThreshold;
    private static final boolean useCustomQuickSort;
    private static final Log LOG;
    protected final String LINE_SEPARATOR;
    private String lineSeparator;
    private String wordSeparator;
    private String paragraphStart;
    private String paragraphEnd;
    private String pageStart;
    private String pageEnd;
    private String articleStart;
    private String articleEnd;
    private int currentPageNo;
    private int startPage;
    private int endPage;
    private PDOutlineItem startBookmark;
    private int startBookmarkPageNumber;
    private int endBookmarkPageNumber;
    private PDOutlineItem endBookmark;
    private boolean suppressDuplicateOverlappingText;
    private boolean shouldSeparateByBeads;
    private boolean sortByPosition;
    private boolean addMoreFormatting;
    private float indentThreshold;
    private float dropThreshold;
    private float spacingTolerance;
    private float averageCharTolerance;
    private List<PDRectangle> beadRectangles;
    protected ArrayList<List<TextPosition>> charactersByArticle;
    private Map<String, TreeMap<Float, TreeSet<Float>>> characterListMapping;
    protected PDDocument document;
    protected Writer output;
    private boolean inParagraph;
    private static final float END_OF_LAST_TEXT_X_RESET_VALUE = -1.0f;
    private static final float MAX_Y_FOR_LINE_RESET_VALUE = -3.4028235E38f;
    private static final float EXPECTED_START_OF_NEXT_WORD_X_RESET_VALUE = -3.4028235E38f;
    private static final float MAX_HEIGHT_FOR_LINE_RESET_VALUE = -1.0f;
    private static final float MIN_Y_TOP_FOR_LINE_RESET_VALUE = Float.MAX_VALUE;
    private static final float LAST_WORD_SPACING_RESET_VALUE = -1.0f;
    private static final String[] LIST_ITEM_EXPRESSIONS;
    private List<Pattern> listOfPatterns;
    private static Map<Character, Character> MIRRORING_CHAR_MAP;
    
    public PDFTextStripper() throws IOException {
        this.LINE_SEPARATOR = System.getProperty("line.separator");
        this.lineSeparator = this.LINE_SEPARATOR;
        this.wordSeparator = " ";
        this.paragraphStart = "";
        this.paragraphEnd = "";
        this.pageStart = "";
        this.pageEnd = this.LINE_SEPARATOR;
        this.articleStart = "";
        this.articleEnd = "";
        this.currentPageNo = 0;
        this.startPage = 1;
        this.endPage = Integer.MAX_VALUE;
        this.startBookmark = null;
        this.startBookmarkPageNumber = -1;
        this.endBookmarkPageNumber = -1;
        this.endBookmark = null;
        this.suppressDuplicateOverlappingText = true;
        this.shouldSeparateByBeads = true;
        this.sortByPosition = false;
        this.addMoreFormatting = false;
        this.indentThreshold = PDFTextStripper.defaultIndentThreshold;
        this.dropThreshold = PDFTextStripper.defaultDropThreshold;
        this.spacingTolerance = 0.5f;
        this.averageCharTolerance = 0.3f;
        this.beadRectangles = null;
        this.charactersByArticle = new ArrayList<List<TextPosition>>();
        this.characterListMapping = new HashMap<String, TreeMap<Float, TreeSet<Float>>>();
        this.listOfPatterns = null;
    }
    
    public String getText(final PDDocument doc) throws IOException {
        final StringWriter outputStream = new StringWriter();
        this.writeText(doc, outputStream);
        return outputStream.toString();
    }
    
    private void resetEngine() {
        this.currentPageNo = 0;
        this.document = null;
        if (this.charactersByArticle != null) {
            this.charactersByArticle.clear();
        }
        if (this.characterListMapping != null) {
            this.characterListMapping.clear();
        }
    }
    
    public void writeText(final PDDocument doc, final Writer outputStream) throws IOException {
        this.resetEngine();
        this.document = doc;
        this.output = outputStream;
        if (this.getAddMoreFormatting()) {
            this.paragraphEnd = this.lineSeparator;
            this.pageStart = this.lineSeparator;
            this.articleStart = this.lineSeparator;
            this.articleEnd = this.lineSeparator;
        }
        this.startDocument(this.document);
        this.processPages(this.document.getPages());
        this.endDocument(this.document);
    }
    
    protected void processPages(final PDPageTree pages) throws IOException {
        final PDPage startBookmarkPage = (this.startBookmark == null) ? null : this.startBookmark.findDestinationPage(this.document);
        if (startBookmarkPage != null) {
            this.startBookmarkPageNumber = pages.indexOf(startBookmarkPage) + 1;
        }
        else {
            this.startBookmarkPageNumber = -1;
        }
        final PDPage endBookmarkPage = (this.endBookmark == null) ? null : this.endBookmark.findDestinationPage(this.document);
        if (endBookmarkPage != null) {
            this.endBookmarkPageNumber = pages.indexOf(endBookmarkPage) + 1;
        }
        else {
            this.endBookmarkPageNumber = -1;
        }
        if (this.startBookmarkPageNumber == -1 && this.startBookmark != null && this.endBookmarkPageNumber == -1 && this.endBookmark != null && this.startBookmark.getCOSObject() == this.endBookmark.getCOSObject()) {
            this.startBookmarkPageNumber = 0;
            this.endBookmarkPageNumber = 0;
        }
        for (final PDPage page : pages) {
            ++this.currentPageNo;
            if (page.hasContents()) {
                this.processPage(page);
            }
        }
    }
    
    protected void startDocument(final PDDocument document) throws IOException {
    }
    
    protected void endDocument(final PDDocument document) throws IOException {
    }
    
    @Override
    public void processPage(final PDPage page) throws IOException {
        if (this.currentPageNo >= this.startPage && this.currentPageNo <= this.endPage && (this.startBookmarkPageNumber == -1 || this.currentPageNo >= this.startBookmarkPageNumber) && (this.endBookmarkPageNumber == -1 || this.currentPageNo <= this.endBookmarkPageNumber)) {
            this.startPage(page);
            int numberOfArticleSections = 1;
            if (this.shouldSeparateByBeads) {
                this.fillBeadRectangles(page);
                numberOfArticleSections += this.beadRectangles.size() * 2;
            }
            final int originalSize = this.charactersByArticle.size();
            this.charactersByArticle.ensureCapacity(numberOfArticleSections);
            for (int lastIndex = Math.max(numberOfArticleSections, originalSize), i = 0; i < lastIndex; ++i) {
                if (i < originalSize) {
                    this.charactersByArticle.get(i).clear();
                }
                else if (numberOfArticleSections < originalSize) {
                    this.charactersByArticle.remove(i);
                }
                else {
                    this.charactersByArticle.add(new ArrayList<TextPosition>());
                }
            }
            this.characterListMapping.clear();
            super.processPage(page);
            this.writePage();
            this.endPage(page);
        }
    }
    
    private void fillBeadRectangles(final PDPage page) {
        this.beadRectangles = new ArrayList<PDRectangle>();
        for (final PDThreadBead bead : page.getThreadBeads()) {
            if (bead == null || bead.getRectangle() == null) {
                this.beadRectangles.add(null);
            }
            else {
                final PDRectangle rect = bead.getRectangle();
                final PDRectangle mediaBox = page.getMediaBox();
                final float upperRightY = mediaBox.getUpperRightY() - rect.getLowerLeftY();
                final float lowerLeftY = mediaBox.getUpperRightY() - rect.getUpperRightY();
                rect.setLowerLeftY(lowerLeftY);
                rect.setUpperRightY(upperRightY);
                final PDRectangle cropBox = page.getCropBox();
                if (cropBox.getLowerLeftX() != 0.0f || cropBox.getLowerLeftY() != 0.0f) {
                    rect.setLowerLeftX(rect.getLowerLeftX() - cropBox.getLowerLeftX());
                    rect.setLowerLeftY(rect.getLowerLeftY() - cropBox.getLowerLeftY());
                    rect.setUpperRightX(rect.getUpperRightX() - cropBox.getLowerLeftX());
                    rect.setUpperRightY(rect.getUpperRightY() - cropBox.getLowerLeftY());
                }
                this.beadRectangles.add(rect);
            }
        }
    }
    
    protected void startArticle() throws IOException {
        this.startArticle(true);
    }
    
    protected void startArticle(final boolean isLTR) throws IOException {
        this.output.write(this.getArticleStart());
    }
    
    protected void endArticle() throws IOException {
        this.output.write(this.getArticleEnd());
    }
    
    protected void startPage(final PDPage page) throws IOException {
    }
    
    protected void endPage(final PDPage page) throws IOException {
    }
    
    protected void writePage() throws IOException {
        float maxYForLine = -3.4028235E38f;
        float minYTopForLine = Float.MAX_VALUE;
        float endOfLastTextX = -1.0f;
        float lastWordSpacing = -1.0f;
        float maxHeightForLine = -1.0f;
        PositionWrapper lastPosition = null;
        PositionWrapper lastLineStartPosition = null;
        boolean startOfPage = true;
        if (this.charactersByArticle.size() > 0) {
            this.writePageStart();
        }
        for (final List<TextPosition> textList : this.charactersByArticle) {
            if (this.getSortByPosition()) {
                final TextPositionComparator comparator = new TextPositionComparator();
                if (PDFTextStripper.useCustomQuickSort) {
                    QuickSort.sort(textList, comparator);
                }
                else {
                    Collections.sort(textList, comparator);
                }
            }
            this.startArticle();
            boolean startOfArticle = true;
            final List<LineItem> line = new ArrayList<LineItem>();
            final Iterator<TextPosition> textIter = textList.iterator();
            float previousAveCharWidth = -1.0f;
            while (textIter.hasNext()) {
                final TextPosition position = textIter.next();
                final PositionWrapper current = new PositionWrapper(position);
                final String characterValue = position.getUnicode();
                if (lastPosition != null && (position.getFont() != lastPosition.getTextPosition().getFont() || position.getFontSize() != lastPosition.getTextPosition().getFontSize())) {
                    previousAveCharWidth = -1.0f;
                }
                float positionX;
                float positionY;
                float positionWidth;
                float positionHeight;
                if (this.getSortByPosition()) {
                    positionX = position.getXDirAdj();
                    positionY = position.getYDirAdj();
                    positionWidth = position.getWidthDirAdj();
                    positionHeight = position.getHeightDir();
                }
                else {
                    positionX = position.getX();
                    positionY = position.getY();
                    positionWidth = position.getWidth();
                    positionHeight = position.getHeight();
                }
                final int wordCharCount = position.getIndividualWidths().length;
                final float wordSpacing = position.getWidthOfSpace();
                float deltaSpace;
                if (wordSpacing == 0.0f || Float.isNaN(wordSpacing)) {
                    deltaSpace = Float.MAX_VALUE;
                }
                else if (lastWordSpacing < 0.0f) {
                    deltaSpace = wordSpacing * this.getSpacingTolerance();
                }
                else {
                    deltaSpace = (wordSpacing + lastWordSpacing) / 2.0f * this.getSpacingTolerance();
                }
                float averageCharWidth;
                if (previousAveCharWidth < 0.0f) {
                    averageCharWidth = positionWidth / wordCharCount;
                }
                else {
                    averageCharWidth = (previousAveCharWidth + positionWidth / wordCharCount) / 2.0f;
                }
                final float deltaCharWidth = averageCharWidth * this.getAverageCharTolerance();
                float expectedStartOfNextWordX = -3.4028235E38f;
                if (endOfLastTextX != -1.0f) {
                    expectedStartOfNextWordX = endOfLastTextX + Math.min(deltaSpace, deltaCharWidth);
                }
                if (lastPosition != null) {
                    if (startOfArticle) {
                        lastPosition.setArticleStart();
                        startOfArticle = false;
                    }
                    if (!this.overlap(positionY, positionHeight, maxYForLine, maxHeightForLine)) {
                        this.writeLine(this.normalize(line));
                        line.clear();
                        lastLineStartPosition = this.handleLineSeparation(current, lastPosition, lastLineStartPosition, maxHeightForLine);
                        expectedStartOfNextWordX = -3.4028235E38f;
                        maxYForLine = -3.4028235E38f;
                        maxHeightForLine = -1.0f;
                        minYTopForLine = Float.MAX_VALUE;
                    }
                    if (expectedStartOfNextWordX != -3.4028235E38f && expectedStartOfNextWordX < positionX && (this.wordSeparator.isEmpty() || (lastPosition.getTextPosition().getUnicode() != null && !lastPosition.getTextPosition().getUnicode().endsWith(this.wordSeparator)))) {
                        line.add(LineItem.getWordSeparator());
                    }
                    if (Math.abs(position.getX() - lastPosition.getTextPosition().getX()) > wordSpacing + deltaSpace) {
                        maxYForLine = -3.4028235E38f;
                        maxHeightForLine = -1.0f;
                        minYTopForLine = Float.MAX_VALUE;
                    }
                }
                if (positionY >= maxYForLine) {
                    maxYForLine = positionY;
                }
                endOfLastTextX = positionX + positionWidth;
                if (characterValue != null) {
                    if (startOfPage && lastPosition == null) {
                        this.writeParagraphStart();
                    }
                    line.add(new LineItem(position));
                }
                maxHeightForLine = Math.max(maxHeightForLine, positionHeight);
                minYTopForLine = Math.min(minYTopForLine, positionY - positionHeight);
                lastPosition = current;
                if (startOfPage) {
                    lastPosition.setParagraphStart();
                    lastPosition.setLineStart();
                    lastLineStartPosition = lastPosition;
                    startOfPage = false;
                }
                lastWordSpacing = wordSpacing;
                previousAveCharWidth = averageCharWidth;
            }
            if (line.size() > 0) {
                this.writeLine(this.normalize(line));
                this.writeParagraphEnd();
            }
            this.endArticle();
        }
        this.writePageEnd();
    }
    
    private boolean overlap(final float y1, final float height1, final float y2, final float height2) {
        return this.within(y1, y2, 0.1f) || (y2 <= y1 && y2 >= y1 - height1) || (y1 <= y2 && y1 >= y2 - height2);
    }
    
    protected void writeLineSeparator() throws IOException {
        this.output.write(this.getLineSeparator());
    }
    
    protected void writeWordSeparator() throws IOException {
        this.output.write(this.getWordSeparator());
    }
    
    protected void writeCharacters(final TextPosition text) throws IOException {
        this.output.write(text.getUnicode());
    }
    
    protected void writeString(final String text, final List<TextPosition> textPositions) throws IOException {
        this.writeString(text);
    }
    
    protected void writeString(final String text) throws IOException {
        this.output.write(text);
    }
    
    private boolean within(final float first, final float second, final float variance) {
        return second < first + variance && second > first - variance;
    }
    
    @Override
    protected void processTextPosition(final TextPosition text) {
        boolean showCharacter = true;
        if (this.suppressDuplicateOverlappingText) {
            showCharacter = false;
            final String textCharacter = text.getUnicode();
            final float textX = text.getX();
            final float textY = text.getY();
            TreeMap<Float, TreeSet<Float>> sameTextCharacters = this.characterListMapping.get(textCharacter);
            if (sameTextCharacters == null) {
                sameTextCharacters = new TreeMap<Float, TreeSet<Float>>();
                this.characterListMapping.put(textCharacter, sameTextCharacters);
            }
            boolean suppressCharacter = false;
            final float tolerance = text.getWidth() / textCharacter.length() / 3.0f;
            final SortedMap<Float, TreeSet<Float>> xMatches = sameTextCharacters.subMap(textX - tolerance, textX + tolerance);
            for (final TreeSet<Float> xMatch : xMatches.values()) {
                final SortedSet<Float> yMatches = xMatch.subSet(textY - tolerance, textY + tolerance);
                if (!yMatches.isEmpty()) {
                    suppressCharacter = true;
                    break;
                }
            }
            if (!suppressCharacter) {
                TreeSet<Float> ySet = sameTextCharacters.get(textX);
                if (ySet == null) {
                    ySet = new TreeSet<Float>();
                    sameTextCharacters.put(textX, ySet);
                }
                ySet.add(textY);
                showCharacter = true;
            }
        }
        if (showCharacter) {
            int foundArticleDivisionIndex = -1;
            int notFoundButFirstLeftAndAboveArticleDivisionIndex = -1;
            int notFoundButFirstLeftArticleDivisionIndex = -1;
            int notFoundButFirstAboveArticleDivisionIndex = -1;
            final float x = text.getX();
            final float y = text.getY();
            if (this.shouldSeparateByBeads) {
                for (int i = 0; i < this.beadRectangles.size() && foundArticleDivisionIndex == -1; ++i) {
                    final PDRectangle rect = this.beadRectangles.get(i);
                    if (rect != null) {
                        if (rect.contains(x, y)) {
                            foundArticleDivisionIndex = i * 2 + 1;
                        }
                        else if ((x < rect.getLowerLeftX() || y < rect.getUpperRightY()) && notFoundButFirstLeftAndAboveArticleDivisionIndex == -1) {
                            notFoundButFirstLeftAndAboveArticleDivisionIndex = i * 2;
                        }
                        else if (x < rect.getLowerLeftX() && notFoundButFirstLeftArticleDivisionIndex == -1) {
                            notFoundButFirstLeftArticleDivisionIndex = i * 2;
                        }
                        else if (y < rect.getUpperRightY() && notFoundButFirstAboveArticleDivisionIndex == -1) {
                            notFoundButFirstAboveArticleDivisionIndex = i * 2;
                        }
                    }
                    else {
                        foundArticleDivisionIndex = 0;
                    }
                }
            }
            else {
                foundArticleDivisionIndex = 0;
            }
            int articleDivisionIndex;
            if (foundArticleDivisionIndex != -1) {
                articleDivisionIndex = foundArticleDivisionIndex;
            }
            else if (notFoundButFirstLeftAndAboveArticleDivisionIndex != -1) {
                articleDivisionIndex = notFoundButFirstLeftAndAboveArticleDivisionIndex;
            }
            else if (notFoundButFirstLeftArticleDivisionIndex != -1) {
                articleDivisionIndex = notFoundButFirstLeftArticleDivisionIndex;
            }
            else if (notFoundButFirstAboveArticleDivisionIndex != -1) {
                articleDivisionIndex = notFoundButFirstAboveArticleDivisionIndex;
            }
            else {
                articleDivisionIndex = this.charactersByArticle.size() - 1;
            }
            final List<TextPosition> textList = this.charactersByArticle.get(articleDivisionIndex);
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
        }
    }
    
    public int getStartPage() {
        return this.startPage;
    }
    
    public void setStartPage(final int startPageValue) {
        this.startPage = startPageValue;
    }
    
    public int getEndPage() {
        return this.endPage;
    }
    
    public void setEndPage(final int endPageValue) {
        this.endPage = endPageValue;
    }
    
    public void setLineSeparator(final String separator) {
        this.lineSeparator = separator;
    }
    
    public String getLineSeparator() {
        return this.lineSeparator;
    }
    
    public String getWordSeparator() {
        return this.wordSeparator;
    }
    
    public void setWordSeparator(final String separator) {
        this.wordSeparator = separator;
    }
    
    public boolean getSuppressDuplicateOverlappingText() {
        return this.suppressDuplicateOverlappingText;
    }
    
    protected int getCurrentPageNo() {
        return this.currentPageNo;
    }
    
    protected Writer getOutput() {
        return this.output;
    }
    
    protected List<List<TextPosition>> getCharactersByArticle() {
        return this.charactersByArticle;
    }
    
    public void setSuppressDuplicateOverlappingText(final boolean suppressDuplicateOverlappingTextValue) {
        this.suppressDuplicateOverlappingText = suppressDuplicateOverlappingTextValue;
    }
    
    public boolean getSeparateByBeads() {
        return this.shouldSeparateByBeads;
    }
    
    public void setShouldSeparateByBeads(final boolean aShouldSeparateByBeads) {
        this.shouldSeparateByBeads = aShouldSeparateByBeads;
    }
    
    public PDOutlineItem getEndBookmark() {
        return this.endBookmark;
    }
    
    public void setEndBookmark(final PDOutlineItem aEndBookmark) {
        this.endBookmark = aEndBookmark;
    }
    
    public PDOutlineItem getStartBookmark() {
        return this.startBookmark;
    }
    
    public void setStartBookmark(final PDOutlineItem aStartBookmark) {
        this.startBookmark = aStartBookmark;
    }
    
    public boolean getAddMoreFormatting() {
        return this.addMoreFormatting;
    }
    
    public void setAddMoreFormatting(final boolean newAddMoreFormatting) {
        this.addMoreFormatting = newAddMoreFormatting;
    }
    
    public boolean getSortByPosition() {
        return this.sortByPosition;
    }
    
    public void setSortByPosition(final boolean newSortByPosition) {
        this.sortByPosition = newSortByPosition;
    }
    
    public float getSpacingTolerance() {
        return this.spacingTolerance;
    }
    
    public void setSpacingTolerance(final float spacingToleranceValue) {
        this.spacingTolerance = spacingToleranceValue;
    }
    
    public float getAverageCharTolerance() {
        return this.averageCharTolerance;
    }
    
    public void setAverageCharTolerance(final float averageCharToleranceValue) {
        this.averageCharTolerance = averageCharToleranceValue;
    }
    
    public float getIndentThreshold() {
        return this.indentThreshold;
    }
    
    public void setIndentThreshold(final float indentThresholdValue) {
        this.indentThreshold = indentThresholdValue;
    }
    
    public float getDropThreshold() {
        return this.dropThreshold;
    }
    
    public void setDropThreshold(final float dropThresholdValue) {
        this.dropThreshold = dropThresholdValue;
    }
    
    public String getParagraphStart() {
        return this.paragraphStart;
    }
    
    public void setParagraphStart(final String s) {
        this.paragraphStart = s;
    }
    
    public String getParagraphEnd() {
        return this.paragraphEnd;
    }
    
    public void setParagraphEnd(final String s) {
        this.paragraphEnd = s;
    }
    
    public String getPageStart() {
        return this.pageStart;
    }
    
    public void setPageStart(final String pageStartValue) {
        this.pageStart = pageStartValue;
    }
    
    public String getPageEnd() {
        return this.pageEnd;
    }
    
    public void setPageEnd(final String pageEndValue) {
        this.pageEnd = pageEndValue;
    }
    
    public String getArticleStart() {
        return this.articleStart;
    }
    
    public void setArticleStart(final String articleStartValue) {
        this.articleStart = articleStartValue;
    }
    
    public String getArticleEnd() {
        return this.articleEnd;
    }
    
    public void setArticleEnd(final String articleEndValue) {
        this.articleEnd = articleEndValue;
    }
    
    private PositionWrapper handleLineSeparation(final PositionWrapper current, final PositionWrapper lastPosition, PositionWrapper lastLineStartPosition, final float maxHeightForLine) throws IOException {
        current.setLineStart();
        this.isParagraphSeparation(current, lastPosition, lastLineStartPosition, maxHeightForLine);
        lastLineStartPosition = current;
        if (current.isParagraphStart()) {
            if (lastPosition.isArticleStart()) {
                if (lastPosition.isLineStart()) {
                    this.writeLineSeparator();
                }
                this.writeParagraphStart();
            }
            else {
                this.writeLineSeparator();
                this.writeParagraphSeparator();
            }
        }
        else {
            this.writeLineSeparator();
        }
        return lastLineStartPosition;
    }
    
    private void isParagraphSeparation(final PositionWrapper position, final PositionWrapper lastPosition, final PositionWrapper lastLineStartPosition, final float maxHeightForLine) {
        boolean result = false;
        if (lastLineStartPosition == null) {
            result = true;
        }
        else {
            final float yGap = Math.abs(position.getTextPosition().getYDirAdj() - lastPosition.getTextPosition().getYDirAdj());
            final float newYVal = this.multiplyFloat(this.getDropThreshold(), maxHeightForLine);
            final float xGap = position.getTextPosition().getXDirAdj() - lastLineStartPosition.getTextPosition().getXDirAdj();
            final float newXVal = this.multiplyFloat(this.getIndentThreshold(), position.getTextPosition().getWidthOfSpace());
            final float positionWidth = this.multiplyFloat(0.25f, position.getTextPosition().getWidth());
            if (yGap > newYVal) {
                result = true;
            }
            else if (xGap > newXVal) {
                if (!lastLineStartPosition.isParagraphStart()) {
                    result = true;
                }
                else {
                    position.setHangingIndent();
                }
            }
            else if (xGap < -position.getTextPosition().getWidthOfSpace()) {
                if (!lastLineStartPosition.isParagraphStart()) {
                    result = true;
                }
            }
            else if (Math.abs(xGap) < positionWidth) {
                if (lastLineStartPosition.isHangingIndent()) {
                    position.setHangingIndent();
                }
                else if (lastLineStartPosition.isParagraphStart()) {
                    final Pattern liPattern = this.matchListItemPattern(lastLineStartPosition);
                    if (liPattern != null) {
                        final Pattern currentPattern = this.matchListItemPattern(position);
                        if (liPattern == currentPattern) {
                            result = true;
                        }
                    }
                }
            }
        }
        if (result) {
            position.setParagraphStart();
        }
    }
    
    private float multiplyFloat(final float value1, final float value2) {
        return Math.round(value1 * value2 * 1000.0f) / 1000.0f;
    }
    
    protected void writeParagraphSeparator() throws IOException {
        this.writeParagraphEnd();
        this.writeParagraphStart();
    }
    
    protected void writeParagraphStart() throws IOException {
        if (this.inParagraph) {
            this.writeParagraphEnd();
            this.inParagraph = false;
        }
        this.output.write(this.getParagraphStart());
        this.inParagraph = true;
    }
    
    protected void writeParagraphEnd() throws IOException {
        if (!this.inParagraph) {
            this.writeParagraphStart();
        }
        this.output.write(this.getParagraphEnd());
        this.inParagraph = false;
    }
    
    protected void writePageStart() throws IOException {
        this.output.write(this.getPageStart());
    }
    
    protected void writePageEnd() throws IOException {
        this.output.write(this.getPageEnd());
    }
    
    private Pattern matchListItemPattern(final PositionWrapper pw) {
        final TextPosition tp = pw.getTextPosition();
        final String txt = tp.getUnicode();
        return matchPattern(txt, this.getListItemPatterns());
    }
    
    protected void setListItemPatterns(final List<Pattern> patterns) {
        this.listOfPatterns = patterns;
    }
    
    protected List<Pattern> getListItemPatterns() {
        if (this.listOfPatterns == null) {
            this.listOfPatterns = new ArrayList<Pattern>();
            for (final String expression : PDFTextStripper.LIST_ITEM_EXPRESSIONS) {
                final Pattern p = Pattern.compile(expression);
                this.listOfPatterns.add(p);
            }
        }
        return this.listOfPatterns;
    }
    
    protected static Pattern matchPattern(final String string, final List<Pattern> patterns) {
        for (final Pattern p : patterns) {
            if (p.matcher(string).matches()) {
                return p;
            }
        }
        return null;
    }
    
    private void writeLine(final List<WordWithTextPositions> line) throws IOException {
        for (int numberOfStrings = line.size(), i = 0; i < numberOfStrings; ++i) {
            final WordWithTextPositions word = line.get(i);
            this.writeString(word.getText(), word.getTextPositions());
            if (i < numberOfStrings - 1) {
                this.writeWordSeparator();
            }
        }
    }
    
    private List<WordWithTextPositions> normalize(final List<LineItem> line) {
        final List<WordWithTextPositions> normalized = new LinkedList<WordWithTextPositions>();
        StringBuilder lineBuilder = new StringBuilder();
        final List<TextPosition> wordPositions = new ArrayList<TextPosition>();
        for (final LineItem item : line) {
            lineBuilder = this.normalizeAdd(normalized, lineBuilder, wordPositions, item);
        }
        if (lineBuilder.length() > 0) {
            normalized.add(this.createWord(lineBuilder.toString(), wordPositions));
        }
        return normalized;
    }
    
    private String handleDirection(final String word) {
        final Bidi bidi = new Bidi(word, -2);
        if (!bidi.isMixed() && bidi.getBaseLevel() == 0) {
            return word;
        }
        final int runCount = bidi.getRunCount();
        final byte[] levels = new byte[runCount];
        final Integer[] runs = new Integer[runCount];
        for (int i = 0; i < runCount; ++i) {
            levels[i] = (byte)bidi.getRunLevel(i);
            runs[i] = i;
        }
        Bidi.reorderVisually(levels, 0, runs, 0, runCount);
        final StringBuilder result = new StringBuilder();
        for (final int index : runs) {
            final int start = bidi.getRunStart(index);
            int end = bidi.getRunLimit(index);
            final int level = levels[index];
            if ((level & 0x1) != 0x0) {
                while (--end >= start) {
                    final char character = word.charAt(end);
                    if (Character.isMirrored(word.codePointAt(end))) {
                        if (PDFTextStripper.MIRRORING_CHAR_MAP.containsKey(character)) {
                            result.append(PDFTextStripper.MIRRORING_CHAR_MAP.get(character));
                        }
                        else {
                            result.append(character);
                        }
                    }
                    else {
                        result.append(character);
                    }
                }
            }
            else {
                result.append(word, start, end);
            }
        }
        return result.toString();
    }
    
    private static void parseBidiFile(final InputStream inputStream) throws IOException {
        final LineNumberReader rd = new LineNumberReader(new InputStreamReader(inputStream));
        while (true) {
            String s = rd.readLine();
            if (s == null) {
                break;
            }
            final int comment = s.indexOf(35);
            if (comment != -1) {
                s = s.substring(0, comment);
            }
            if (s.length() < 2) {
                continue;
            }
            final StringTokenizer st = new StringTokenizer(s, ";");
            final int nFields = st.countTokens();
            final Character[] fields = new Character[nFields];
            for (int i = 0; i < nFields; ++i) {
                fields[i] = (char)Integer.parseInt(st.nextToken().trim(), 16);
            }
            if (fields.length != 2) {
                continue;
            }
            PDFTextStripper.MIRRORING_CHAR_MAP.put(fields[0], fields[1]);
        }
    }
    
    private WordWithTextPositions createWord(final String word, final List<TextPosition> wordPositions) {
        return new WordWithTextPositions(this.normalizeWord(word), wordPositions);
    }
    
    private String normalizeWord(final String word) {
        StringBuilder builder = null;
        int p = 0;
        int q = 0;
        for (int strLength = word.length(); q < strLength; ++q) {
            final char c = word.charAt(q);
            if (('\ufb00' <= c && c <= '\ufdff') || ('\ufe70' <= c && c <= '\ufeff')) {
                if (builder == null) {
                    builder = new StringBuilder(strLength * 2);
                }
                builder.append(word.substring(p, q));
                if (c == '\ufdf2' && q > 0 && (word.charAt(q - 1) == '\u0627' || word.charAt(q - 1) == '\ufe8d')) {
                    builder.append("\u0644\u0644\u0647");
                }
                else {
                    builder.append(Normalizer.normalize(word.substring(q, q + 1), Normalizer.Form.NFKC).trim());
                }
                p = q + 1;
            }
        }
        if (builder == null) {
            return this.handleDirection(word);
        }
        builder.append(word.substring(p, q));
        return this.handleDirection(builder.toString());
    }
    
    private StringBuilder normalizeAdd(final List<WordWithTextPositions> normalized, StringBuilder lineBuilder, final List<TextPosition> wordPositions, final LineItem item) {
        if (item.isWordSeparator()) {
            normalized.add(this.createWord(lineBuilder.toString(), new ArrayList<TextPosition>(wordPositions)));
            lineBuilder = new StringBuilder();
            wordPositions.clear();
        }
        else {
            final TextPosition text = item.getTextPosition();
            lineBuilder.append(text.getUnicode());
            wordPositions.add(text);
        }
        return lineBuilder;
    }
    
    static {
        PDFTextStripper.defaultIndentThreshold = 2.0f;
        PDFTextStripper.defaultDropThreshold = 2.5f;
        LOG = LogFactory.getLog(PDFTextStripper.class);
        String strDrop = null;
        String strIndent = null;
        try {
            final String className = PDFTextStripper.class.getSimpleName().toLowerCase();
            String prop = className + ".indent";
            strIndent = System.getProperty(prop);
            prop = className + ".drop";
            strDrop = System.getProperty(prop);
        }
        catch (final SecurityException ex) {}
        if (strIndent != null && strIndent.length() > 0) {
            try {
                PDFTextStripper.defaultIndentThreshold = Float.parseFloat(strIndent);
            }
            catch (final NumberFormatException ex2) {}
        }
        if (strDrop != null && strDrop.length() > 0) {
            try {
                PDFTextStripper.defaultDropThreshold = Float.parseFloat(strDrop);
            }
            catch (final NumberFormatException ex3) {}
        }
        boolean is16orLess = false;
        try {
            final String version = System.getProperty("java.specification.version");
            final StringTokenizer st = new StringTokenizer(version, ".");
            final int majorVersion = Integer.parseInt(st.nextToken());
            int minorVersion = 0;
            if (st.hasMoreTokens()) {
                minorVersion = Integer.parseInt(st.nextToken());
            }
            is16orLess = (majorVersion == 1 && minorVersion <= 6);
        }
        catch (final SecurityException ex4) {}
        catch (final NumberFormatException ex5) {}
        useCustomQuickSort = !is16orLess;
        LIST_ITEM_EXPRESSIONS = new String[] { "\\.", "\\d+\\.", "\\[\\d+\\]", "\\d+\\)", "[A-Z]\\.", "[a-z]\\.", "[A-Z]\\)", "[a-z]\\)", "[IVXL]+\\.", "[ivxl]+\\." };
        PDFTextStripper.MIRRORING_CHAR_MAP = new HashMap<Character, Character>();
        final String path = "/org/apache/pdfbox/resources/text/BidiMirroring.txt";
        final InputStream input = new BufferedInputStream(PDFTextStripper.class.getResourceAsStream(path));
        try {
            parseBidiFile(input);
        }
        catch (final IOException e) {
            PDFTextStripper.LOG.warn("Could not parse BidiMirroring.txt, mirroring char map will be empty: " + e.getMessage());
            try {
                input.close();
            }
            catch (final IOException e) {
                PDFTextStripper.LOG.error("Could not close BidiMirroring.txt ", e);
            }
        }
        finally {
            try {
                input.close();
            }
            catch (final IOException e2) {
                PDFTextStripper.LOG.error("Could not close BidiMirroring.txt ", e2);
            }
        }
    }
    
    private static final class LineItem
    {
        public static LineItem WORD_SEPARATOR;
        private final TextPosition textPosition;
        
        public static LineItem getWordSeparator() {
            return LineItem.WORD_SEPARATOR;
        }
        
        private LineItem() {
            this.textPosition = null;
        }
        
        LineItem(final TextPosition textPosition) {
            this.textPosition = textPosition;
        }
        
        public TextPosition getTextPosition() {
            return this.textPosition;
        }
        
        public boolean isWordSeparator() {
            return this.textPosition == null;
        }
        
        static {
            LineItem.WORD_SEPARATOR = new LineItem();
        }
    }
    
    private static final class WordWithTextPositions
    {
        String text;
        List<TextPosition> textPositions;
        
        WordWithTextPositions(final String word, final List<TextPosition> positions) {
            this.text = word;
            this.textPositions = positions;
        }
        
        public String getText() {
            return this.text;
        }
        
        public List<TextPosition> getTextPositions() {
            return this.textPositions;
        }
    }
    
    private static final class PositionWrapper
    {
        private boolean isLineStart;
        private boolean isParagraphStart;
        private boolean isPageBreak;
        private boolean isHangingIndent;
        private boolean isArticleStart;
        private TextPosition position;
        
        PositionWrapper(final TextPosition position) {
            this.isLineStart = false;
            this.isParagraphStart = false;
            this.isPageBreak = false;
            this.isHangingIndent = false;
            this.isArticleStart = false;
            this.position = null;
            this.position = position;
        }
        
        public TextPosition getTextPosition() {
            return this.position;
        }
        
        public boolean isLineStart() {
            return this.isLineStart;
        }
        
        public void setLineStart() {
            this.isLineStart = true;
        }
        
        public boolean isParagraphStart() {
            return this.isParagraphStart;
        }
        
        public void setParagraphStart() {
            this.isParagraphStart = true;
        }
        
        public boolean isArticleStart() {
            return this.isArticleStart;
        }
        
        public void setArticleStart() {
            this.isArticleStart = true;
        }
        
        public boolean isPageBreak() {
            return this.isPageBreak;
        }
        
        public void setPageBreak() {
            this.isPageBreak = true;
        }
        
        public boolean isHangingIndent() {
            return this.isHangingIndent;
        }
        
        public void setHangingIndent() {
            this.isHangingIndent = true;
        }
    }
}
