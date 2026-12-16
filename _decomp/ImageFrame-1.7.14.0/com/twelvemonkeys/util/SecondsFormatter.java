// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import com.twelvemonkeys.lang.StringUtil;

class SecondsFormatter extends TimeFormatter
{
    SecondsFormatter(final int digits) {
        this.digits = digits;
    }
    
    @Override
    String format(final Time time) {
        if (this.digits < 0) {
            return Integer.toString(time.getTime());
        }
        if (time.getSeconds() >= Math.pow(10.0, this.digits)) {
            return Integer.toString(time.getSeconds());
        }
        return StringUtil.pad(String.valueOf(time.getSeconds()), this.digits, "0", true);
    }
}
