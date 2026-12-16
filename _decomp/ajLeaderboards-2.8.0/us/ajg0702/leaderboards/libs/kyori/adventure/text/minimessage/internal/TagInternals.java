// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.text.minimessage.internal;

import java.util.Locale;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import java.util.regex.Pattern;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class TagInternals
{
    private static final Pattern TAG_NAME_PATTERN;
    
    private TagInternals() {
    }
    
    public static void assertValidTagName(@NotNull final String tagName) {
        if (!TagInternals.TAG_NAME_PATTERN.matcher(Objects.requireNonNull(tagName)).matches()) {
            throw new IllegalArgumentException("Tag name must match pattern " + TagInternals.TAG_NAME_PATTERN.pattern() + ", was " + tagName);
        }
    }
    
    public static boolean sanitizeAndCheckValidTagName(@NotNull final String tagName) {
        return TagInternals.TAG_NAME_PATTERN.matcher(Objects.requireNonNull(tagName).toLowerCase(Locale.ROOT)).matches();
    }
    
    public static void sanitizeAndAssertValidTagName(@NotNull final String tagName) {
        assertValidTagName(Objects.requireNonNull(tagName).toLowerCase(Locale.ROOT));
    }
    
    static {
        TAG_NAME_PATTERN = Pattern.compile("[!?#]?[a-z0-9_-]*");
    }
}
