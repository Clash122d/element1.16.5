// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.cff;

import java.util.Collection;
import java.util.Iterator;
import java.util.Collections;
import java.util.Arrays;
import java.util.ArrayList;
import org.apache.fontbox.type1.Type1CharStringReader;
import java.util.List;

public class Type2CharString extends Type1CharString
{
    private float defWidthX;
    private float nominalWidthX;
    private int pathCount;
    private final List<Object> type2sequence;
    private final int gid;
    
    public Type2CharString(final Type1CharStringReader font, final String fontName, final String glyphName, final int gid, final List<Object> sequence, final int defaultWidthX, final int nomWidthX) {
        super(font, fontName, glyphName);
        this.defWidthX = 0.0f;
        this.nominalWidthX = 0.0f;
        this.pathCount = 0;
        this.gid = gid;
        this.type2sequence = sequence;
        this.defWidthX = (float)defaultWidthX;
        this.nominalWidthX = (float)nomWidthX;
        this.convertType1ToType2(sequence);
    }
    
    public int getGID() {
        return this.gid;
    }
    
    public List<Object> getType2Sequence() {
        return this.type2sequence;
    }
    
    private void convertType1ToType2(final List<Object> sequence) {
        this.type1Sequence = new ArrayList<Object>();
        this.pathCount = 0;
        final CharStringHandler handler = new CharStringHandler() {
            @Override
            public List<Number> handleCommand(final List<Number> numbers, final CharStringCommand command) {
                return Type2CharString.this.handleCommand(numbers, command);
            }
        };
        handler.handleSequence(sequence);
    }
    
    private List<Number> handleCommand(List<Number> numbers, final CharStringCommand command) {
        ++this.commandCount;
        final String name = CharStringCommand.TYPE2_VOCABULARY.get(command.getKey());
        if ("hstem".equals(name)) {
            numbers = this.clearStack(numbers, numbers.size() % 2 != 0);
            this.expandStemHints(numbers, true);
        }
        else if ("vstem".equals(name)) {
            numbers = this.clearStack(numbers, numbers.size() % 2 != 0);
            this.expandStemHints(numbers, false);
        }
        else if ("vmoveto".equals(name)) {
            numbers = this.clearStack(numbers, numbers.size() > 1);
            this.markPath();
            this.addCommand(numbers, command);
        }
        else if ("rlineto".equals(name)) {
            this.addCommandList(split(numbers, 2), command);
        }
        else if ("hlineto".equals(name)) {
            this.drawAlternatingLine(numbers, true);
        }
        else if ("vlineto".equals(name)) {
            this.drawAlternatingLine(numbers, false);
        }
        else if ("rrcurveto".equals(name)) {
            this.addCommandList(split(numbers, 6), command);
        }
        else if ("endchar".equals(name)) {
            numbers = this.clearStack(numbers, numbers.size() == 5 || numbers.size() == 1);
            this.closePath();
            if (numbers.size() == 4) {
                numbers.add(0, 0);
                this.addCommand(numbers, new CharStringCommand(12, 6));
            }
            else {
                this.addCommand(numbers, command);
            }
        }
        else if ("rmoveto".equals(name)) {
            numbers = this.clearStack(numbers, numbers.size() > 2);
            this.markPath();
            this.addCommand(numbers, command);
        }
        else if ("hmoveto".equals(name)) {
            numbers = this.clearStack(numbers, numbers.size() > 1);
            this.markPath();
            this.addCommand(numbers, command);
        }
        else if ("vhcurveto".equals(name)) {
            this.drawAlternatingCurve(numbers, false);
        }
        else if ("hvcurveto".equals(name)) {
            this.drawAlternatingCurve(numbers, true);
        }
        else if ("hflex".equals(name)) {
            final List<Number> first = Arrays.asList(numbers.get(0), 0, numbers.get(1), numbers.get(2), numbers.get(3), 0);
            final List<Number> second = Arrays.asList(numbers.get(4), 0, numbers.get(5), -numbers.get(2).floatValue(), numbers.get(6), 0);
            this.addCommandList((List<List<Number>>)Arrays.asList(first, second), new CharStringCommand(8));
        }
        else if ("flex".equals(name)) {
            final List<Number> first = numbers.subList(0, 6);
            final List<Number> second = numbers.subList(6, 12);
            this.addCommandList((List<List<Number>>)Arrays.asList(first, second), new CharStringCommand(8));
        }
        else if ("hflex1".equals(name)) {
            final List<Number> first = Arrays.asList(numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), numbers.get(4), 0);
            final List<Number> second = Arrays.asList(numbers.get(5), 0, numbers.get(6), numbers.get(7), numbers.get(8), 0);
            this.addCommandList((List<List<Number>>)Arrays.asList(first, second), new CharStringCommand(8));
        }
        else if ("flex1".equals(name)) {
            int dx = 0;
            int dy = 0;
            for (int i = 0; i < 5; ++i) {
                dx += numbers.get(i * 2).intValue();
                dy += numbers.get(i * 2 + 1).intValue();
            }
            final List<Number> first2 = numbers.subList(0, 6);
            final List<Number> second2 = Arrays.asList(numbers.get(6), numbers.get(7), numbers.get(8), numbers.get(9), (Math.abs(dx) > Math.abs(dy)) ? numbers.get(10) : Integer.valueOf(-dx), (Math.abs(dx) > Math.abs(dy)) ? Integer.valueOf(-dy) : numbers.get(10));
            this.addCommandList((List<List<Number>>)Arrays.asList(first2, second2), new CharStringCommand(8));
        }
        else if ("hstemhm".equals(name)) {
            numbers = this.clearStack(numbers, numbers.size() % 2 != 0);
            this.expandStemHints(numbers, true);
        }
        else if ("hintmask".equals(name) || "cntrmask".equals(name)) {
            numbers = this.clearStack(numbers, numbers.size() % 2 != 0);
            if (!numbers.isEmpty()) {
                this.expandStemHints(numbers, false);
            }
        }
        else if ("vstemhm".equals(name)) {
            numbers = this.clearStack(numbers, numbers.size() % 2 != 0);
            this.expandStemHints(numbers, false);
        }
        else if ("rcurveline".equals(name)) {
            if (numbers.size() >= 2) {
                this.addCommandList(split(numbers.subList(0, numbers.size() - 2), 6), new CharStringCommand(8));
                this.addCommand(numbers.subList(numbers.size() - 2, numbers.size()), new CharStringCommand(5));
            }
        }
        else if ("rlinecurve".equals(name)) {
            if (numbers.size() >= 6) {
                this.addCommandList(split(numbers.subList(0, numbers.size() - 6), 2), new CharStringCommand(5));
                this.addCommand(numbers.subList(numbers.size() - 6, numbers.size()), new CharStringCommand(8));
            }
        }
        else if ("vvcurveto".equals(name)) {
            this.drawCurve(numbers, false);
        }
        else if ("hhcurveto".equals(name)) {
            this.drawCurve(numbers, true);
        }
        else {
            this.addCommand(numbers, command);
        }
        return null;
    }
    
    private List<Number> clearStack(List<Number> numbers, final boolean flag) {
        if (this.type1Sequence.isEmpty()) {
            if (flag) {
                this.addCommand(Arrays.asList(0.0f, numbers.get(0).floatValue() + this.nominalWidthX), new CharStringCommand(13));
                numbers = numbers.subList(1, numbers.size());
            }
            else {
                this.addCommand(Arrays.asList(0.0f, this.defWidthX), new CharStringCommand(13));
            }
        }
        return numbers;
    }
    
    private void expandStemHints(final List<Number> numbers, final boolean horizontal) {
    }
    
    private void markPath() {
        if (this.pathCount > 0) {
            this.closePath();
        }
        ++this.pathCount;
    }
    
    private void closePath() {
        final CharStringCommand command = (this.pathCount > 0) ? this.type1Sequence.get(this.type1Sequence.size() - 1) : null;
        final CharStringCommand closepathCommand = new CharStringCommand(9);
        if (command != null && !closepathCommand.equals(command)) {
            this.addCommand(Collections.emptyList(), closepathCommand);
        }
    }
    
    private void drawAlternatingLine(List<Number> numbers, boolean horizontal) {
        while (!numbers.isEmpty()) {
            this.addCommand(numbers.subList(0, 1), new CharStringCommand(horizontal ? 6 : 7));
            numbers = numbers.subList(1, numbers.size());
            horizontal = !horizontal;
        }
    }
    
    private void drawAlternatingCurve(List<Number> numbers, boolean horizontal) {
        while (numbers.size() >= 4) {
            final boolean last = numbers.size() == 5;
            if (horizontal) {
                this.addCommand(Arrays.asList(numbers.get(0), 0, numbers.get(1), numbers.get(2), last ? numbers.get(4) : Integer.valueOf(0), numbers.get(3)), new CharStringCommand(8));
            }
            else {
                this.addCommand(Arrays.asList(0, numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), last ? numbers.get(4) : Integer.valueOf(0)), new CharStringCommand(8));
            }
            numbers = numbers.subList(last ? 5 : 4, numbers.size());
            horizontal = !horizontal;
        }
    }
    
    private void drawCurve(List<Number> numbers, final boolean horizontal) {
        while (numbers.size() >= 4) {
            final boolean first = numbers.size() % 4 == 1;
            if (horizontal) {
                this.addCommand(Arrays.asList(numbers.get(first ? 1 : 0), first ? numbers.get(0) : Integer.valueOf(0), numbers.get(first ? 2 : 1), numbers.get(first ? 3 : 2), numbers.get(first ? 4 : 3), 0), new CharStringCommand(8));
            }
            else {
                this.addCommand(Arrays.asList(first ? numbers.get(0) : Integer.valueOf(0), numbers.get(first ? 1 : 0), numbers.get(first ? 2 : 1), numbers.get(first ? 3 : 2), 0, numbers.get(first ? 4 : 3)), new CharStringCommand(8));
            }
            numbers = numbers.subList(first ? 5 : 4, numbers.size());
        }
    }
    
    private void addCommandList(final List<List<Number>> numbers, final CharStringCommand command) {
        for (final List<Number> ns : numbers) {
            this.addCommand(ns, command);
        }
    }
    
    private void addCommand(final List<Number> numbers, final CharStringCommand command) {
        this.type1Sequence.addAll(numbers);
        this.type1Sequence.add(command);
    }
    
    private static <E> List<List<E>> split(final List<E> list, final int size) {
        final List<List<E>> result = new ArrayList<List<E>>();
        for (int i = 0; i < list.size() / size; ++i) {
            result.add(list.subList(i * size, (i + 1) * size));
        }
        return result;
    }
}
