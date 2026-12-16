// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.requirement;

import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.util.ArrayList;
import org.by1337.blib.util.collection.ImmutableArrayList;
import org.by1337.blib.nbt.impl.CompoundTag;
import org.by1337.blib.configuration.YamlContext;
import java.util.function.Function;

public enum RequirementType
{
    MATH("math", (Function<YamlContext, Requirement>)MathRequirement::new, (Function<CompoundTag, Requirement>)MathRequirement::new, List.of("m")), 
    STRING_EQUALS("string equals", (Function<YamlContext, Requirement>)StringEqualsRequirement::new, (Function<CompoundTag, Requirement>)StringEqualsRequirement::new, List.of("se")), 
    STRING_EQUALS_IGNORE_CASE("string equals ignorecase", (Function<YamlContext, Requirement>)StringEqualsIgnoreCaseRequirement::new, (Function<CompoundTag, Requirement>)StringEqualsIgnoreCaseRequirement::new, List.of("sei")), 
    STRING_CONTAINS("string contains", (Function<YamlContext, Requirement>)StringContainsRequirement::new, (Function<CompoundTag, Requirement>)StringContainsRequirement::new, List.of("sc")), 
    REGEX_MATCHES_REQUIREMENT("regex matches", (Function<YamlContext, Requirement>)RegexMatchesRequirement::new, (Function<CompoundTag, Requirement>)RegexMatchesRequirement::new, List.of("rm")), 
    HAS_PERMISSION("has permission", (Function<YamlContext, Requirement>)HasPermisionRequirement::new, (Function<CompoundTag, Requirement>)HasPermisionRequirement::new, List.of("hp"));
    
    public final String id;
    public final Function<YamlContext, Requirement> fromYaml;
    public final Function<CompoundTag, Requirement> fromNbt;
    public final ImmutableArrayList<String> aliases;
    
    private RequirementType(final String id, final Function<YamlContext, Requirement> fromYaml, final Function<CompoundTag, Requirement> fromNbt) {
        this.id = id;
        this.fromYaml = fromYaml;
        this.fromNbt = fromNbt;
        this.aliases = (ImmutableArrayList<String>)new ImmutableArrayList((List)new ArrayList());
    }
    
    private RequirementType(final String id, final Function<YamlContext, Requirement> fromYaml, final Function<CompoundTag, Requirement> fromNbt, final List<String> aliases) {
        this.id = id;
        this.fromYaml = fromYaml;
        this.fromNbt = fromNbt;
        this.aliases = (ImmutableArrayList<String>)new ImmutableArrayList((List)aliases);
    }
    
    @Nullable
    public static RequirementType byName(final String name) {
        String id;
        if (name.charAt(0) == '!') {
            id = name.substring(1);
        }
        else {
            id = name;
        }
        for (final RequirementType type : values()) {
            if (type.id.equals(id) || type.aliases.contains((Object)id)) {
                return type;
            }
        }
        return null;
    }
}
