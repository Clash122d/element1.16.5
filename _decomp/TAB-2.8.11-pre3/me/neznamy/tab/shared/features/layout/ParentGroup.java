// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.layout;

import java.util.Iterator;
import java.util.HashMap;
import java.util.Collection;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.Playerlist;
import me.neznamy.tab.shared.Property;
import java.util.ArrayList;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import java.util.Map;
import me.neznamy.tab.api.TabPlayer;
import java.util.List;
import me.neznamy.tab.shared.placeholders.conditions.Condition;

public class ParentGroup
{
    private Condition condition;
    private List<Integer> slots;
    private List<ChildGroup> childGroups;
    
    public ParentGroup(final Condition condition, final List<Integer> slots, final List<ChildGroup> childGroups) {
        this.condition = condition;
        this.slots = slots;
        this.childGroups = childGroups;
    }
    
    public Map<Integer, IChatBaseComponent> createLayout(final TabPlayer viewer, final List<TabPlayer> playersMeetingCondition) {
        final List<IChatBaseComponent> texts = new ArrayList<IChatBaseComponent>();
        for (final ChildGroup child : this.childGroups) {
            final List<TabPlayer> selected = child.selectPlayers(playersMeetingCondition);
            if (child.getTitle() != null) {
                final String[] split;
                final String[] title = split = child.getTitle().split("\\n");
                for (final String line : split) {
                    texts.add(IChatBaseComponent.optimizedComponent(new Property(viewer, line).get()));
                }
            }
            for (final TabPlayer selectedPlayer : selected) {
                texts.add(((Playerlist)TAB.getInstance().getFeatureManager().getFeature("playerlist")).getTabFormat(selectedPlayer, viewer));
            }
            playersMeetingCondition.removeAll(selected);
        }
        final Map<Integer, IChatBaseComponent> map = new HashMap<Integer, IChatBaseComponent>();
        int index = 0;
        for (final Integer slot : this.slots) {
            if (texts.size() > index) {
                map.put(slot, texts.get(index));
            }
            else {
                map.put(slot, new IChatBaseComponent(""));
            }
            ++index;
        }
        return map;
    }
    
    public Condition getCondition() {
        return this.condition;
    }
}
