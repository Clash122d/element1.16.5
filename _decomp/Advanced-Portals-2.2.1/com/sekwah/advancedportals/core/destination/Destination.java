// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.destination;

import com.sekwah.advancedportals.core.warphandler.ActivationData;
import com.sekwah.advancedportals.core.warphandler.TriggerType;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import java.util.Iterator;
import java.util.Comparator;
import com.sekwah.advancedportals.core.warphandler.Tag;
import java.util.Map;
import java.util.ArrayList;
import com.sekwah.advancedportals.core.serializeddata.DataTag;
import java.util.List;
import java.util.HashMap;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;
import com.sekwah.advancedportals.shadowed.inject.Inject;
import com.sekwah.advancedportals.core.registry.TagRegistry;
import com.sekwah.advancedportals.core.registry.TagTarget;

public class Destination implements TagTarget
{
    @Inject
    transient TagRegistry tagRegistry;
    private PlayerLocation loc;
    private HashMap<String, String[]> args;
    private transient List<DataTag> destiTags;
    private transient boolean isSorted;
    
    public Destination() {
        this.args = new HashMap<String, String[]>();
        this.destiTags = new ArrayList<DataTag>();
        this.isSorted = false;
        this.loc = new PlayerLocation();
    }
    
    public Destination(final PlayerLocation loc) {
        this.args = new HashMap<String, String[]>();
        this.destiTags = new ArrayList<DataTag>();
        this.isSorted = false;
        this.loc = loc;
    }
    
    @Override
    public String[] getArgValues(final String argName) {
        return this.args.get(argName);
    }
    
    @Override
    public void setArgValues(final String argName, final String[] argValue) {
        this.isSorted = false;
        this.args.put(argName, argValue);
    }
    
    @Override
    public void addArg(final String argName, final String argValues) {
        this.isSorted = false;
    }
    
    public void setArgValues(final DataTag portalTag) {
        this.isSorted = false;
        this.setArgValues(portalTag.NAME, portalTag.VALUES);
    }
    
    @Override
    public void removeArg(final String arg) {
        this.isSorted = false;
        this.args.remove(arg);
    }
    
    private void updateDestiTagList() {
        this.destiTags.clear();
        for (final Map.Entry<String, String[]> entry : this.args.entrySet()) {
            this.destiTags.add(new DataTag(entry.getKey(), (String[])entry.getValue()));
        }
        this.destiTags.sort(Comparator.comparingInt(o -> {
            final Tag tagPriority$temp;
            final Tag tag = tagPriority$temp = this.tagRegistry.getTag(o.NAME);
            if (tagPriority$temp instanceof final Tag.OrderPriority tagPriority) {
                return tagPriority.getPriority().ordinal();
            }
            else {
                return Tag.Priority.NORMAL.ordinal();
            }
        }));
        this.isSorted = true;
    }
    
    public boolean activate(final PlayerContainer player) {
        final ActivationData data = new ActivationData(TriggerType.MANUAL);
        if (this.portalActivate(player, data)) {
            this.postActivate(player, data);
            return true;
        }
        return false;
    }
    
    public boolean portalActivate(final PlayerContainer player, final ActivationData data) {
        if (!this.isSorted) {
            this.updateDestiTagList();
        }
        final DataTag[] destiTags = new DataTag[this.args.size()];
        int i = 0;
        for (final Map.Entry<String, String[]> entry : this.args.entrySet()) {
            destiTags[i++] = new DataTag(entry.getKey(), (String[])entry.getValue());
        }
        for (final DataTag destiTag : destiTags) {
            final Tag.Activation activationHandler = this.tagRegistry.getActivationHandler(destiTag.NAME, Tag.TagType.DESTINATION);
            if (activationHandler != null && !activationHandler.preActivated(this, player, data, this.getArgValues(destiTag.NAME))) {
                return false;
            }
        }
        for (final DataTag destiTag : destiTags) {
            final Tag.Activation activationHandler = this.tagRegistry.getActivationHandler(destiTag.NAME, Tag.TagType.DESTINATION);
            if (activationHandler != null) {
                activationHandler.activated(this, player, data, this.getArgValues(destiTag.NAME));
            }
        }
        return true;
    }
    
    public void postActivate(final PlayerContainer player, final ActivationData data) {
        final DataTag[] destiTags = new DataTag[this.args.size()];
        int i = 0;
        for (final Map.Entry<String, String[]> entry : this.args.entrySet()) {
            destiTags[i++] = new DataTag(entry.getKey(), (String[])entry.getValue());
        }
        for (final DataTag destiTag : destiTags) {
            final Tag.Activation activationHandler = this.tagRegistry.getActivationHandler(destiTag.NAME, Tag.TagType.DESTINATION);
            if (activationHandler != null) {
                activationHandler.postActivated(this, player, data, this.getArgValues(destiTag.NAME));
            }
        }
    }
    
    public ArrayList<DataTag> getArgs() {
        final ArrayList<DataTag> tagList = new ArrayList<DataTag>();
        for (final Map.Entry<String, String[]> entry : this.args.entrySet()) {
            tagList.add(new DataTag(entry.getKey(), (String[])entry.getValue()));
        }
        return tagList;
    }
    
    public String getName() {
        return this.getArgValues("name")[0];
    }
    
    public PlayerLocation getLoc() {
        return this.loc;
    }
    
    public void setLoc(final PlayerLocation loc) {
        this.loc = loc;
    }
}
