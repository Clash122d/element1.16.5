// 
// Decompiled by Procyon v0.6.0
// 

package com.froobworld.saml.group.entity;

import com.froobworld.saml.group.entity.groups.SingularGroup;
import com.froobworld.saml.group.entity.groups.DefaultGroup;
import com.froobworld.saml.group.entity.groups.helpers.BoundedCoordsGroup;
import com.froobworld.saml.group.entity.groups.helpers.SpecificCentreTypeGroup;
import com.froobworld.saml.group.entity.groups.helpers.ChunkGroup;
import com.froobworld.saml.group.entity.groups.helpers.SameTypeGroup;
import com.froobworld.saml.group.entity.groups.helpers.SpecificTypeGroup;
import com.froobworld.saml.group.entity.groups.helpers.TypeCountGroup;
import com.froobworld.saml.group.entity.groups.helpers.TotalCountGroup;
import com.froobworld.saml.group.entity.groups.helpers.DistanceGroup;
import java.text.ParseException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.HashMap;
import com.froobworld.saml.group.entity.custom.CustomGroupParser;
import java.util.Map;
import com.froobworld.saml.Saml;

public class EntityGroupStore
{
    private Saml saml;
    private Map<String, EntityGroupParser> parsers;
    private Map<String, EntityGroupParser> helperParsers;
    private CustomGroupParser customGroupParser;
    
    public EntityGroupStore(final Saml saml) {
        this.saml = saml;
        this.parsers = new HashMap<String, EntityGroupParser>();
        this.helperParsers = new HashMap<String, EntityGroupParser>();
        this.customGroupParser = new CustomGroupParser(this);
        this.addHelpers(saml);
        this.addDefaults(saml);
    }
    
    public EntityGroup getGroup(final String group, final boolean includeHelpers) throws ParseException {
        final String[] split = group.split("\\{", 2);
        final String groupPart = split[0].toLowerCase();
        final JsonObject jsonPart = new JsonParser().parse("{" + ((split.length == 1) ? "}" : split[1])).getAsJsonObject();
        if (this.parsers.containsKey(groupPart)) {
            final EntityGroup entityGroup = this.parsers.get(groupPart).fromJson(jsonPart);
            return entityGroup;
        }
        if (includeHelpers && this.helperParsers.containsKey(groupPart)) {
            final EntityGroup entityGroup = this.helperParsers.get(groupPart).fromJson(jsonPart);
            return entityGroup;
        }
        if (this.isNameAcceptable(groupPart) && this.saml.getCustomGroups() != null && this.saml.getCustomGroups().keyExists("group." + groupPart)) {
            final EntityGroup entityGroup = this.customGroupParser.parse(groupPart, this.saml.getCustomGroups().getString("group." + groupPart + ".definition"), jsonPart, this.saml.getCustomGroups().getSection("group." + groupPart + ".arguments"));
            return entityGroup;
        }
        if (this.isNameAcceptable(groupPart) && includeHelpers && this.saml.getCustomGroups() != null && this.saml.getCustomGroups().keyExists("helper." + groupPart)) {
            final EntityGroup entityGroup = this.customGroupParser.parse(groupPart, this.saml.getCustomGroups().getString("helper." + groupPart + ".definition"), jsonPart, this.saml.getCustomGroups().getSection("helper." + groupPart + ".arguments"));
            return entityGroup;
        }
        return null;
    }
    
    public boolean addParser(final String groupName, final EntityGroupParser parser) {
        if (!this.isNameAcceptable(groupName)) {
            return false;
        }
        if (this.parsers.containsKey(groupName)) {
            return false;
        }
        if (this.helperParsers.containsKey(groupName)) {
            return false;
        }
        this.parsers.put(groupName, parser);
        return true;
    }
    
    public boolean addHelperParser(final String groupName, final EntityGroupParser parser) {
        if (!this.isNameAcceptable(groupName)) {
            return false;
        }
        if (this.parsers.containsKey(groupName)) {
            return false;
        }
        if (this.helperParsers.containsKey(groupName)) {
            return false;
        }
        this.helperParsers.put(groupName, parser);
        return true;
    }
    
    private void addHelpers(final Saml saml) {
        this.helperParsers.put("default_distance", DistanceGroup.parser());
        this.helperParsers.put("default_total_count", TotalCountGroup.parser());
        this.helperParsers.put("default_type_count", TypeCountGroup.parser());
        this.helperParsers.put("default_specific_type", SpecificTypeGroup.parser());
        this.helperParsers.put("default_same_type", SameTypeGroup.parser());
        this.helperParsers.put("default_chunk", ChunkGroup.parser());
        this.helperParsers.put("default_specific_center_type", SpecificCentreTypeGroup.parser());
        this.helperParsers.put("default_bounded_coords", BoundedCoordsGroup.parser());
    }
    
    private void addDefaults(final Saml saml) {
        this.parsers.put("default_group", DefaultGroup.parser(saml));
        this.parsers.put("default_singular", SingularGroup.parser());
    }
    
    private boolean isNameAcceptable(final String name) {
        return name.length() != 0 && !name.startsWith("default_") && name.matches("[_0-9a-z]*");
    }
}
