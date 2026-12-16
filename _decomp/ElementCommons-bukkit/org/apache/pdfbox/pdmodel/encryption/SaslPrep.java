// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.encryption;

import java.text.Normalizer;
import java.nio.CharBuffer;

class SaslPrep
{
    private SaslPrep() {
    }
    
    static String saslPrepQuery(final String str) {
        return saslPrep(str, true);
    }
    
    static String saslPrepStored(final String str) {
        return saslPrep(str, false);
    }
    
    private static String saslPrep(final String str, final boolean allowUnassigned) {
        final char[] chars = str.toCharArray();
        for (int i = 0; i < str.length(); ++i) {
            final char ch = str.charAt(i);
            if (nonAsciiSpace(ch)) {
                chars[i] = ' ';
            }
        }
        int length = 0;
        for (int j = 0; j < str.length(); ++j) {
            final char ch2 = chars[j];
            if (!mappedToNothing(ch2)) {
                chars[length++] = ch2;
            }
        }
        final String normalized = Normalizer.normalize(CharBuffer.wrap(chars, 0, length), Normalizer.Form.NFKC);
        boolean containsRandALCat = false;
        boolean containsLCat = false;
        boolean initialRandALCat = false;
        int k = 0;
        while (k < normalized.length()) {
            final int codepoint = normalized.codePointAt(k);
            if (prohibited(codepoint)) {
                throw new IllegalArgumentException("Prohibited character " + codepoint + " at position " + k);
            }
            final byte directionality = Character.getDirectionality(codepoint);
            final boolean isRandALcat = directionality == 1 || directionality == 2;
            containsRandALCat |= isRandALcat;
            containsLCat |= (directionality == 0);
            initialRandALCat |= (k == 0 && isRandALcat);
            if (!allowUnassigned && !Character.isDefined(codepoint)) {
                throw new IllegalArgumentException("Character at position " + k + " is unassigned");
            }
            k += Character.charCount(codepoint);
            if (initialRandALCat && k >= normalized.length() && !isRandALcat) {
                throw new IllegalArgumentException("First character is RandALCat, but last character is not");
            }
        }
        if (containsRandALCat && containsLCat) {
            throw new IllegalArgumentException("Contains both RandALCat characters and LCat characters");
        }
        return normalized;
    }
    
    static boolean prohibited(final int codepoint) {
        return nonAsciiSpace((char)codepoint) || asciiControl((char)codepoint) || nonAsciiControl(codepoint) || privateUse(codepoint) || nonCharacterCodePoint(codepoint) || surrogateCodePoint(codepoint) || inappropriateForPlainText(codepoint) || inappropriateForCanonical(codepoint) || changeDisplayProperties(codepoint) || tagging(codepoint);
    }
    
    private static boolean tagging(final int codepoint) {
        return codepoint == 917505 || (917536 <= codepoint && codepoint <= 917631);
    }
    
    private static boolean changeDisplayProperties(final int codepoint) {
        return codepoint == 832 || codepoint == 833 || codepoint == 8206 || codepoint == 8207 || codepoint == 8234 || codepoint == 8235 || codepoint == 8236 || codepoint == 8237 || codepoint == 8238 || codepoint == 8298 || codepoint == 8299 || codepoint == 8300 || codepoint == 8301 || codepoint == 8302 || codepoint == 8303;
    }
    
    private static boolean inappropriateForCanonical(final int codepoint) {
        return 12272 <= codepoint && codepoint <= 12283;
    }
    
    private static boolean inappropriateForPlainText(final int codepoint) {
        return codepoint == 65529 || codepoint == 65530 || codepoint == 65531 || codepoint == 65532 || codepoint == 65533;
    }
    
    private static boolean surrogateCodePoint(final int codepoint) {
        return 55296 <= codepoint && codepoint <= 57343;
    }
    
    private static boolean nonCharacterCodePoint(final int codepoint) {
        return (64976 <= codepoint && codepoint <= 65007) || (65534 <= codepoint && codepoint <= 65535) || (131070 <= codepoint && codepoint <= 131071) || (196606 <= codepoint && codepoint <= 196607) || (262142 <= codepoint && codepoint <= 262143) || (327678 <= codepoint && codepoint <= 327679) || (393214 <= codepoint && codepoint <= 393215) || (458750 <= codepoint && codepoint <= 458751) || (524286 <= codepoint && codepoint <= 524287) || (589822 <= codepoint && codepoint <= 589823) || (655358 <= codepoint && codepoint <= 655359) || (720894 <= codepoint && codepoint <= 720895) || (786430 <= codepoint && codepoint <= 786431) || (851966 <= codepoint && codepoint <= 851967) || (917502 <= codepoint && codepoint <= 917503) || (983038 <= codepoint && codepoint <= 983039) || (1048574 <= codepoint && codepoint <= 1048575) || (1114110 <= codepoint && codepoint <= 1114111);
    }
    
    private static boolean privateUse(final int codepoint) {
        return (57344 <= codepoint && codepoint <= 63743) || (983040 <= codepoint && codepoint <= 1048573) || (1048576 <= codepoint && codepoint <= 1114109);
    }
    
    private static boolean nonAsciiControl(final int codepoint) {
        return (128 <= codepoint && codepoint <= 159) || codepoint == 1757 || codepoint == 1807 || codepoint == 6158 || codepoint == 8204 || codepoint == 8205 || codepoint == 8232 || codepoint == 8233 || codepoint == 8288 || codepoint == 8289 || codepoint == 8290 || codepoint == 8291 || (8298 <= codepoint && codepoint <= 8303) || codepoint == 65279 || (65529 <= codepoint && codepoint <= 65532) || (119155 <= codepoint && codepoint <= 119162);
    }
    
    private static boolean asciiControl(final char ch) {
        return ('\0' <= ch && ch <= '\u001f') || ch == '\u007f';
    }
    
    private static boolean nonAsciiSpace(final char ch) {
        return ch == ' ' || ch == '\u1680' || ('\u2000' <= ch && ch <= '\u200b') || ch == '\u202f' || ch == '\u205f' || ch == '\u3000';
    }
    
    private static boolean mappedToNothing(final char ch) {
        return ch == '\u00ad' || ch == '\u034f' || ch == '\u1806' || ch == '\u180b' || ch == '\u180c' || ch == '\u180d' || ch == '\u200b' || ch == '\u200c' || ch == '\u200d' || ch == '\u2060' || ('\ufe00' <= ch && ch <= '\ufe0f') || ch == '\ufeff';
    }
}
