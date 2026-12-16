// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.hu.vissy.texttable.contentformatter;

public class EllipsisDecorator
{
    private TextSegment keptPart;
    private String ellipsisSign;
    private boolean trimToWord;
    
    private EllipsisDecorator(final Builder builder) {
        this.trimToWord = builder.trimToWord;
        this.keptPart = builder.keptPart;
        this.ellipsisSign = builder.ellipsisSign;
    }
    
    public String decorate(final String value, final int width) {
        if (value.length() <= width) {
            return value;
        }
        final int usefulWidth = Math.max(0, width - this.keptPart.getNumberOfEllipsises() * this.ellipsisSign.length());
        String keptText = "";
        if (usefulWidth == 0) {
            keptText = "";
        }
        else {
            switch (this.keptPart) {
                case START: {
                    int i = usefulWidth;
                    if (this.trimToWord) {
                        while (i >= 0 && value.charAt(i) != ' ') {
                            --i;
                        }
                        if (i < 0) {
                            i = usefulWidth;
                        }
                    }
                    --i;
                    keptText = value.substring(0, i + 1);
                    break;
                }
                case CENTER: {
                    final int sp = (value.length() - usefulWidth) / 2;
                    int i = sp + usefulWidth;
                    if (this.trimToWord) {
                        while (i >= 0 && value.charAt(i) != ' ') {
                            --i;
                        }
                        if (i < 0) {
                            i = sp + usefulWidth;
                        }
                    }
                    --i;
                    keptText = value.substring(sp, i + 1);
                    break;
                }
                case END: {
                    int i = value.length() - usefulWidth - 1;
                    if (this.trimToWord) {
                        while (i < value.length() && value.charAt(i) != ' ') {
                            ++i;
                        }
                        if (i >= value.length()) {
                            i = value.length() - usefulWidth - 1;
                        }
                    }
                    ++i;
                    keptText = value.substring(i);
                    break;
                }
            }
        }
        String decorated = "";
        switch (this.keptPart) {
            case START: {
                decorated = keptText + this.ellipsisSign;
                break;
            }
            case CENTER: {
                decorated = this.ellipsisSign + keptText + this.ellipsisSign;
                break;
            }
            case END: {
                decorated = this.ellipsisSign + keptText;
                break;
            }
        }
        return decorated.substring(0, Math.min(width, decorated.length()));
    }
    
    public TextSegment getKeptPart() {
        return this.keptPart;
    }
    
    public String getEllipsisSign() {
        return this.ellipsisSign;
    }
    
    public boolean isTrimToWord() {
        return this.trimToWord;
    }
    
    public enum TextSegment
    {
        START(1), 
        CENTER(2), 
        END(1);
        
        private int numberOfEllipsises;
        
        private TextSegment(final int numberOfEllipsises) {
            this.numberOfEllipsises = numberOfEllipsises;
        }
        
        public int getNumberOfEllipsises() {
            return this.numberOfEllipsises;
        }
    }
    
    public static class Builder
    {
        private boolean trimToWord;
        private TextSegment keptPart;
        private String ellipsisSign;
        
        public Builder() {
            this.trimToWord = false;
            this.keptPart = TextSegment.START;
            this.ellipsisSign = "...";
        }
        
        public Builder withTrimToWord(final boolean trimToWord) {
            this.trimToWord = trimToWord;
            return this;
        }
        
        public Builder withKeptPart(final TextSegment keptPart) {
            this.keptPart = keptPart;
            return this;
        }
        
        public Builder withEllipsisSign(final String ellipsisSign) {
            if (ellipsisSign == null || ellipsisSign.isEmpty()) {
                throw new IllegalArgumentException("Ellipses sign can't be empty or null.");
            }
            this.ellipsisSign = ellipsisSign;
            return this;
        }
        
        public EllipsisDecorator build() {
            return new EllipsisDecorator(this, null);
        }
    }
}
