// 
// Decompiled by Procyon v0.6.0
// 

package a4.papers.chatfilter.chatfilter.shared;

public class LowerCaseReplace
{
    public static String replace(final String source, final String target, final String replacement) {
        final StringBuilder sbSource = new StringBuilder(source);
        StringBuilder sbSourceLower = new StringBuilder(source.toLowerCase());
        final String searchString = target.toLowerCase();
        for (int idx = 0; (idx = sbSourceLower.indexOf(searchString, idx)) != -1; idx += replacement.length()) {
            sbSource.replace(idx, idx + searchString.length(), replacement);
            sbSourceLower.replace(idx, idx + searchString.length(), replacement);
        }
        sbSourceLower.setLength();
        sbSourceLower.trimToSize();
        sbSourceLower = null;
        return sbSource.toString();
    }
}
