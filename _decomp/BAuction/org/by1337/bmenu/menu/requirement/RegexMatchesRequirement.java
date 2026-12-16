// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.requirement;

import java.util.regex.Matcher;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.by1337.blib.configuration.YamlContext;
import java.util.regex.Pattern;

public class RegexMatchesRequirement implements Requirement
{
    private final String input;
    private final String regex;
    private final boolean not;
    private final Pattern pattern;
    
    public RegexMatchesRequirement(final YamlContext context) {
        this.input = context.getAsString("input");
        this.regex = context.getAsString("regex");
        this.not = context.getAsString("type").startsWith("!");
        this.pattern = Pattern.compile(this.regex);
    }
    
    public RegexMatchesRequirement(final CompoundTag nbt) {
        this.input = nbt.getAsString("input");
        this.regex = nbt.getAsString("regex");
        this.not = nbt.getAsString("type").startsWith("!");
        this.pattern = Pattern.compile(this.regex);
    }
    
    @Override
    public boolean test(final Placeholderable placeholderable, final Player clicker) {
        final Matcher m = this.pattern.matcher(placeholderable.replace(this.input));
        return this.not ? (!m.find()) : m.find();
    }
    
    @Override
    public RequirementType getType() {
        return RequirementType.REGEX_MATCHES_REQUIREMENT;
    }
}
