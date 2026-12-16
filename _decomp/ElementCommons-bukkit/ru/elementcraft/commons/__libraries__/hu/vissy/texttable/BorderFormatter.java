// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.EnumMap;

public class BorderFormatter
{
    public static final LineSpec HIDDEN;
    public static final DefaultFormatters DEFAULT_TYPE;
    private EnumMap<LineType, LineSpec> lineSpecifications;
    private EnumMap<RowType, RowSpec> rowSpecifications;
    private int leftPaddingWidth;
    private int rightPaddingWidth;
    private boolean drawVerticalEdge;
    private boolean drawVerticalSeparator;
    
    private BorderFormatter(final Builder builder) {
        this.lineSpecifications = new EnumMap<LineType, LineSpec>(LineType.class);
        this.rowSpecifications = new EnumMap<RowType, RowSpec>(RowType.class);
        this.leftPaddingWidth = 1;
        this.rightPaddingWidth = 1;
        this.drawVerticalEdge = true;
        this.drawVerticalSeparator = true;
        this.lineSpecifications = new EnumMap<LineType, LineSpec>(builder.lineSpecifications);
        this.rowSpecifications = new EnumMap<RowType, RowSpec>(builder.rowSpecifications);
        this.leftPaddingWidth = builder.leftPaddingWidth;
        this.rightPaddingWidth = builder.rightPaddingWidth;
        this.drawVerticalEdge = builder.drawVerticalEdge;
        this.drawVerticalSeparator = builder.drawVerticalSeparator;
    }
    
    private String repeate(final char c, final int w) {
        return new String(new byte[w]).replace('\0', c);
    }
    
    public int calculateOneColumnWidth(final List<Integer> widths) {
        return widths.stream().mapToInt(i -> i).sum() + (widths.size() - 1) * (this.leftPaddingWidth + this.rightPaddingWidth) + (this.drawVerticalSeparator ? (widths.size() - 1) : 0);
    }
    
    public String drawLine(final List<Integer> widths, final LineType lineType, final boolean skipInternal) {
        final LineSpec spec = this.lineSpecifications.get(lineType);
        if (spec.isHidden()) {
            return "";
        }
        return widths.stream().map(w -> {
            final String l = this.repeate(spec.getPadding(), this.leftPaddingWidth) + this.repeate(spec.getBody(), w) + this.repeate(spec.getPadding(), this.rightPaddingWidth);
            return l;
        }).collect((Collector<? super Object, ?, String>)Collectors.joining(this.drawVerticalSeparator ? ("" + (skipInternal ? spec.getBody() : spec.getInternal())) : "", this.drawVerticalEdge ? ("" + spec.getLeftEdge()) : "", this.drawVerticalEdge ? ("" + spec.getRightEdge()) : "")) + "\n";
    }
    
    public String drawData(final List<String> data, final RowType rowType) {
        final RowSpec spec = this.rowSpecifications.get(rowType);
        return data.stream().map(w -> {
            final String l = this.repeate(spec.getPadding(), this.leftPaddingWidth) + w + this.repeate(spec.getPadding(), this.rightPaddingWidth);
            return l;
        }).collect((Collector<? super Object, ?, String>)Collectors.joining(this.drawVerticalSeparator ? ("" + spec.getInternal()) : "", this.drawVerticalEdge ? ("" + spec.getLeftEdge()) : "", this.drawVerticalEdge ? ("" + spec.getRightEdge()) : "")) + "\n";
    }
    
    static {
        HIDDEN = new LineSpec();
        DEFAULT_TYPE = DefaultFormatters.ASCII_LINEDRAW_DOUBLE;
    }
    
    public static class LineSpec
    {
        private char leftEdge;
        private char internal;
        private char body;
        private char rightEdge;
        private char padding;
        private boolean hidden;
        
        public LineSpec(final char leftEdge, final char internal, final char padding, final char body, final char rightEdge) {
            this.leftEdge = leftEdge;
            this.internal = internal;
            this.body = body;
            this.rightEdge = rightEdge;
            this.padding = padding;
        }
        
        public LineSpec(final char leftEdge, final char internal, final char body, final char rightEdge) {
            this(leftEdge, internal, body, body, rightEdge);
        }
        
        public LineSpec(final char edge, final char internal, final char body) {
            this(edge, internal, body, body, edge);
        }
        
        public LineSpec(final char vertical, final char body) {
            this(vertical, vertical, body, body, vertical);
        }
        
        LineSpec() {
            this.hidden = true;
        }
        
        public char getLeftEdge() {
            return this.leftEdge;
        }
        
        public char getInternal() {
            return this.internal;
        }
        
        public char getBody() {
            return this.body;
        }
        
        public char getPadding() {
            return this.padding;
        }
        
        public char getRightEdge() {
            return this.rightEdge;
        }
        
        boolean isHidden() {
            return this.hidden;
        }
    }
    
    public static class RowSpec extends LineSpec
    {
        private static final char UNSUPPORTED = '\0';
        
        public RowSpec(final char leftEdge, final char internal, final char padding, final char rightEdge) {
            super(leftEdge, internal, padding, '\0', rightEdge);
        }
        
        public RowSpec(final char edge, final char internal, final char padding) {
            this(edge, internal, padding, edge);
        }
        
        public RowSpec(final char edge, final char padding) {
            this(edge, edge, padding, edge);
        }
        
        public RowSpec(final char edge) {
            this(edge, edge, ' ', edge);
        }
    }
    
    public enum LineType
    {
        TOP_EDGE, 
        HEADING_LINE, 
        HEADER_LINE, 
        INTERNAL_LINE, 
        SEPARATOR_LINE, 
        AGGREGATE_LINE, 
        BOTTOM_EDGE;
    }
    
    public enum RowType
    {
        HEADING, 
        HEADER, 
        DATA, 
        AGGREGATE;
    }
    
    public enum DefaultFormatters
    {
        UNICODE_LINEDRAW {
            @Override
            void populate(final Builder bfb) {
                bfb.lineSpecifications.put(LineType.TOP_EDGE, new LineSpec('\u2554', '\u2564', '\u2550', '\u2557'));
                bfb.lineSpecifications.put(LineType.HEADING_LINE, new LineSpec('\u2560', '\u2564', '\u2550', '\u2563'));
                bfb.lineSpecifications.put(LineType.HEADER_LINE, new LineSpec('\u2560', '\u256a', '\u2550', '\u2563'));
                bfb.lineSpecifications.put(LineType.SEPARATOR_LINE, new LineSpec('\u2560', '\u256a', '\u2550', '\u2563'));
                bfb.lineSpecifications.put(LineType.INTERNAL_LINE, new LineSpec('\u255f', '\u253c', '\u2500', '\u2562'));
                bfb.lineSpecifications.put(LineType.AGGREGATE_LINE, new LineSpec('\u2560', '\u256a', '\u2550', '\u2563'));
                bfb.lineSpecifications.put(LineType.BOTTOM_EDGE, new LineSpec('\u255a', '\u2567', '\u2550', '\u255d'));
                bfb.rowSpecifications.put(RowType.HEADING, new RowSpec('\u2551', '\u2502', ' '));
                bfb.rowSpecifications.put(RowType.HEADER, new RowSpec('\u2551', '\u2502', ' '));
                bfb.rowSpecifications.put(RowType.DATA, new RowSpec('\u2551', '\u2502', ' '));
                bfb.rowSpecifications.put(RowType.AGGREGATE, new RowSpec('\u2551', '\u2502', ' '));
            }
        }, 
        ASCII_LINEDRAW {
            @Override
            void populate(final Builder bfb) {
                final LineSpec simpleLine = new LineSpec('+', '-');
                bfb.lineSpecifications.put(LineType.TOP_EDGE, simpleLine);
                bfb.lineSpecifications.put(LineType.HEADING_LINE, simpleLine);
                bfb.lineSpecifications.put(LineType.HEADER_LINE, simpleLine);
                bfb.lineSpecifications.put(LineType.SEPARATOR_LINE, simpleLine);
                bfb.lineSpecifications.put(LineType.INTERNAL_LINE, simpleLine);
                bfb.lineSpecifications.put(LineType.AGGREGATE_LINE, simpleLine);
                bfb.lineSpecifications.put(LineType.BOTTOM_EDGE, simpleLine);
                bfb.rowSpecifications.put(RowType.HEADING, new RowSpec('|'));
                bfb.rowSpecifications.put(RowType.HEADER, new RowSpec('|'));
                bfb.rowSpecifications.put(RowType.DATA, new RowSpec('|'));
                bfb.rowSpecifications.put(RowType.AGGREGATE, new RowSpec('|'));
            }
        }, 
        ASCII_LINEDRAW_DOUBLE {
            @Override
            void populate(final Builder bfb) {
                final LineSpec simpleLine = new LineSpec('+', '-');
                final LineSpec doubleLine = new LineSpec('+', '=');
                bfb.lineSpecifications.put(LineType.TOP_EDGE, doubleLine);
                bfb.lineSpecifications.put(LineType.HEADING_LINE, doubleLine);
                bfb.lineSpecifications.put(LineType.HEADER_LINE, doubleLine);
                bfb.lineSpecifications.put(LineType.SEPARATOR_LINE, doubleLine);
                bfb.lineSpecifications.put(LineType.INTERNAL_LINE, simpleLine);
                bfb.lineSpecifications.put(LineType.AGGREGATE_LINE, doubleLine);
                bfb.lineSpecifications.put(LineType.BOTTOM_EDGE, doubleLine);
                bfb.rowSpecifications.put(RowType.HEADING, new RowSpec('|'));
                bfb.rowSpecifications.put(RowType.HEADER, new RowSpec('|'));
                bfb.rowSpecifications.put(RowType.DATA, new RowSpec('|'));
                bfb.rowSpecifications.put(RowType.AGGREGATE, new RowSpec('|'));
            }
        }, 
        NO_VERTICAL {
            @Override
            void populate(final Builder bfb) {
                final LineSpec simpleLine = new LineSpec('-', ' ', '-', '-');
                final LineSpec fullLine = new LineSpec('-', '-');
                bfb.lineSpecifications.put(LineType.TOP_EDGE, fullLine);
                bfb.lineSpecifications.put(LineType.HEADING_LINE, fullLine);
                bfb.lineSpecifications.put(LineType.HEADER_LINE, simpleLine);
                bfb.lineSpecifications.put(LineType.SEPARATOR_LINE, simpleLine);
                bfb.lineSpecifications.put(LineType.INTERNAL_LINE, BorderFormatter.HIDDEN);
                bfb.lineSpecifications.put(LineType.AGGREGATE_LINE, simpleLine);
                bfb.lineSpecifications.put(LineType.BOTTOM_EDGE, fullLine);
                bfb.rowSpecifications.put(RowType.HEADING, new RowSpec(' '));
                bfb.rowSpecifications.put(RowType.HEADER, new RowSpec(' '));
                bfb.rowSpecifications.put(RowType.DATA, new RowSpec(' '));
                bfb.rowSpecifications.put(RowType.AGGREGATE, new RowSpec(' '));
                bfb.withDrawVerticalEdge(false);
            }
        };
        
        abstract void populate(final Builder p0);
    }
    
    public static class Builder
    {
        private EnumMap<LineType, LineSpec> lineSpecifications;
        private EnumMap<RowType, RowSpec> rowSpecifications;
        private int leftPaddingWidth;
        private int rightPaddingWidth;
        private boolean drawVerticalEdge;
        private boolean drawVerticalSeparator;
        
        public Builder(final DefaultFormatters def) {
            this.lineSpecifications = new EnumMap<LineType, LineSpec>(LineType.class);
            this.rowSpecifications = new EnumMap<RowType, RowSpec>(RowType.class);
            this.leftPaddingWidth = 1;
            this.rightPaddingWidth = 1;
            this.drawVerticalEdge = true;
            this.drawVerticalSeparator = true;
            def.populate(this);
        }
        
        public Builder withLeftPaddingWidth(final int leftPaddingWidth) {
            this.leftPaddingWidth = leftPaddingWidth;
            return this;
        }
        
        public Builder withRightPaddingWidth(final int rightPaddingWidth) {
            this.rightPaddingWidth = rightPaddingWidth;
            return this;
        }
        
        public Builder withPaddingWidth(final int paddingWidth) {
            this.withLeftPaddingWidth(paddingWidth);
            this.withRightPaddingWidth(paddingWidth);
            return this;
        }
        
        public Builder withDrawVerticalEdge(final boolean drawVerticalEdge) {
            this.drawVerticalEdge = drawVerticalEdge;
            return this;
        }
        
        public Builder withDrawVerticalSeparator(final boolean drawVerticalSeparator) {
            this.drawVerticalSeparator = drawVerticalSeparator;
            return this;
        }
        
        public Builder withLine(final LineSpec spec, final LineType lineType) {
            this.lineSpecifications.put(lineType, spec);
            return this;
        }
        
        public Builder withLine(final LineSpec spec, final LineType... lineTypes) {
            for (final LineType t : lineTypes) {
                this.lineSpecifications.put(t, spec);
            }
            return this;
        }
        
        public Builder withUniformLine(final LineSpec spec) {
            for (final LineType t : LineType.values()) {
                this.lineSpecifications.put(t, spec);
            }
            return this;
        }
        
        public Builder withRow(final RowSpec spec, final RowType rowType) {
            this.rowSpecifications.put(rowType, spec);
            return this;
        }
        
        public Builder withRow(final RowSpec spec, final RowType... rowTypes) {
            for (final RowType t : rowTypes) {
                this.rowSpecifications.put(t, spec);
            }
            return this;
        }
        
        public Builder withUniformRow(final RowSpec spec) {
            for (final RowType t : RowType.values()) {
                this.rowSpecifications.put(t, spec);
            }
            return this;
        }
        
        public Builder copyFrom(final LineType fromType, final LineType toType) {
            return this.withLine(this.lineSpecifications.get(fromType), toType);
        }
        
        public Builder copyFrom(final LineType fromType, final LineType... toTypes) {
            for (final LineType t : toTypes) {
                this.withLine(this.lineSpecifications.get(fromType), t);
            }
            return this;
        }
        
        public Builder copyFrom(final RowType fromType, final RowType toType) {
            return this.withRow(this.rowSpecifications.get(fromType), toType);
        }
        
        public Builder copyFrom(final RowType fromType, final RowType... toTypes) {
            for (final RowType t : toTypes) {
                this.withRow(this.rowSpecifications.get(fromType), t);
            }
            return this;
        }
        
        public BorderFormatter build() {
            return new BorderFormatter(this, null);
        }
    }
}
