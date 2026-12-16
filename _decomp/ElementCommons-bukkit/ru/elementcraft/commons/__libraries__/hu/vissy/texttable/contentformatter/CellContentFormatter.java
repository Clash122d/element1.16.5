// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter;

public class CellContentFormatter
{
    private String nullValue;
    private CellAlignment cellAlignment;
    private EllipsisDecorator ellipsesDecorator;
    private int minWidth;
    private int maxWidth;
    
    public static CellContentFormatter leftAlignedCell() {
        return new Builder().build();
    }
    
    public static CellContentFormatter rightAlignedCell() {
        return new Builder().withCellAlignment(new RightCellAlignment()).build();
    }
    
    public static CellContentFormatter centeredCell() {
        return new Builder().withCellAlignment(new CenterCellAlignment()).build();
    }
    
    private CellContentFormatter(final Builder builder) {
        this.ellipsesDecorator = builder.ellipsesDecorator;
        this.nullValue = builder.nullValue;
        this.cellAlignment = builder.cellAlignment;
        this.minWidth = builder.minWidth;
        this.maxWidth = builder.maxWidth;
    }
    
    public String formatCell(String value, final int width) {
        if (value == null) {
            value = this.nullValue;
        }
        if (value.length() == width) {
            return value;
        }
        if (value.length() > width) {
            value = this.ellipsesDecorator.decorate(value, width);
        }
        if (value.length() < width) {
            value = this.cellAlignment.align(value, width);
        }
        return value;
    }
    
    public String getNullValue() {
        return this.nullValue;
    }
    
    public CellAlignment getCellAlignment() {
        return this.cellAlignment;
    }
    
    public EllipsisDecorator getEllipsesDecorator() {
        return this.ellipsesDecorator;
    }
    
    public int getMinWidth() {
        return this.minWidth;
    }
    
    public int getMaxWidth() {
        return this.maxWidth;
    }
    
    public int boundWidth(final int width) {
        return Math.min(this.maxWidth, Math.max(width, this.minWidth));
    }
    
    public static class Builder
    {
        private EllipsisDecorator ellipsesDecorator;
        private String nullValue;
        private CellAlignment cellAlignment;
        private int minWidth;
        private int maxWidth;
        
        public Builder() {
            this.ellipsesDecorator = new EllipsisDecorator.Builder().build();
            this.nullValue = "";
            this.cellAlignment = new LeftCellAlignment();
            this.minWidth = 0;
            this.maxWidth = Integer.MAX_VALUE;
        }
        
        public Builder withEllipsesDecorator(final EllipsisDecorator ellipsesDecorator) {
            this.ellipsesDecorator = ellipsesDecorator;
            return this;
        }
        
        public Builder withNullValue(final String nullValue) {
            this.nullValue = nullValue;
            return this;
        }
        
        public Builder withCellAlignment(final CellAlignment cellAlignment) {
            this.cellAlignment = cellAlignment;
            return this;
        }
        
        public Builder withMinWidth(final int minWidth) {
            this.minWidth = minWidth;
            return this;
        }
        
        public Builder withMaxWidth(final int maxWidth) {
            this.maxWidth = maxWidth;
            return this;
        }
        
        public CellContentFormatter build() {
            return new CellContentFormatter(this, null);
        }
    }
}
