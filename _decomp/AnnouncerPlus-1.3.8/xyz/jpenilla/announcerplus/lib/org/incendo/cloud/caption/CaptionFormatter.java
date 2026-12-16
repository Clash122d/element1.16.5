// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

import java.util.regex.Matcher;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Arrays;
import java.util.regex.Pattern;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface CaptionFormatter<C, T>
{
    default <C> CaptionFormatter<C, String> patternReplacing(final Pattern pattern) {
        return new PatternReplacingCaptionFormatter<C>(pattern);
    }
    
    default <C> CaptionFormatter<C, String> placeholderReplacing() {
        return new PatternReplacingCaptionFormatter<C>(placeholderPattern());
    }
    
    default Pattern placeholderPattern() {
        return Pattern.compile("<(\\S+)>");
    }
    
    default T formatCaption(final Caption captionKey, final C recipient, final String caption, final CaptionVariable... variables) {
        return this.formatCaption(captionKey, recipient, caption, Arrays.asList(variables));
    }
    
    T formatCaption(final Caption captionKey, final C recipient, final String caption, final List<CaptionVariable> variables);
    
    public static final class PatternReplacingCaptionFormatter<C> implements CaptionFormatter<C, String>
    {
        private final Pattern pattern;
        
        private PatternReplacingCaptionFormatter(final Pattern pattern) {
            this.pattern = pattern;
        }
        
        @Override
        public String formatCaption(final Caption captionKey, final C recipient, final String caption, final List<CaptionVariable> variables) {
            final Map<String, String> replacements = new HashMap<String, String>();
            for (final CaptionVariable variable : variables) {
                replacements.put(variable.key(), variable.value());
            }
            final Matcher matcher = this.pattern.matcher(caption);
            final StringBuffer stringBuffer = new StringBuffer();
            while (matcher.find()) {
                final String replacement = replacements.get(matcher.group(1));
                matcher.appendReplacement(stringBuffer, (replacement == null) ? "$0" : replacement);
            }
            matcher.appendTail(stringBuffer);
            return stringBuffer.toString();
        }
    }
}
