// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils.blockedWords;

import java.util.Iterator;
import java.util.regex.PatternSyntaxException;
import de.jeter.chatex.ChatEx;
import java.util.regex.Pattern;
import de.jeter.chatex.utils.Config;
import java.util.LinkedList;

public class BlockedWords
{
    public static final String REGEX_PREFIX = "%reg:";
    private final LinkedList<Blocker> blockers;
    
    public BlockedWords() {
        this.blockers = new LinkedList<Blocker>();
        for (String word : Config.BLOCKED_WORDS.getStringList()) {
            if (word.startsWith("%reg:")) {
                final String stringPattern = word.substring("%reg:".length());
                try {
                    final Pattern pattern = Pattern.compile(stringPattern);
                    this.blockers.add(new RegexBlocker(pattern));
                }
                catch (final PatternSyntaxException exception) {
                    ChatEx.getInstance().getLogger().warning("Failed to compile regex pattern " + stringPattern);
                }
            }
            else {
                this.blockers.add(new StringBlocker(word));
            }
        }
    }
    
    public boolean isBlocked(final String string) {
        return this.blockers.stream().anyMatch(b -> b.test(string));
    }
}
