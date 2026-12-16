// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

class TextFormatter extends TimeFormatter
{
    String text;
    
    TextFormatter(final String text) {
        this.text = null;
        this.text = text;
        if (text != null) {
            this.digits = text.length();
        }
    }
    
    @Override
    String format(final Time time) {
        return this.text;
    }
}
