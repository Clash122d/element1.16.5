// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_14;

import com.viaversion.viaversion.libs.mcstructs.snbt.impl.v1_12.SNbtSerializer_v1_12;

public class SNbtSerializer_v1_14 extends SNbtSerializer_v1_12
{
    @Override
    protected String escape(final String s) {
        final StringBuilder out = new StringBuilder(" ");
        char openQuotation = '\0';
        final char[] charArray;
        final char[] chars = charArray = s.toCharArray();
        for (final char c : charArray) {
            if (c == '\\') {
                out.append("\\");
            }
            else if (c == '\"' || c == '\'') {
                if (openQuotation == '\0') {
                    if (c == '\"') {
                        openQuotation = '\'';
                    }
                    else {
                        openQuotation = '\"';
                    }
                }
                if (openQuotation == c) {
                    out.append("\\");
                }
            }
            out.append(c);
        }
        if (openQuotation == '\0') {
            openQuotation = '\"';
        }
        out.setCharAt();
        out.append(openQuotation);
        return out.toString();
    }
}
