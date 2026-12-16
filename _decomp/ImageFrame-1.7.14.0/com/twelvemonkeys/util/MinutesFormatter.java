// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import com.twelvemonkeys.lang.StringUtil;

class MinutesFormatter extends TimeFormatter
{
    MinutesFormatter(final int digits) {
        this.digits = digits;
    }
    
    @Override
    String format(final Time time) {
        if (time.getMinutes() >= Math.pow(10.0, this.digits)) {
            return Integer.toString(time.getMinutes());
        }
        return StringUtil.pad(String.valueOf(time.getMinutes()), this.digits, "0", true);
    }
}
