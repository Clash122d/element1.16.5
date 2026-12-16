// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.holograms;

import lombok.Generated;
import eu.decentsoftware.holograms.api.nms.NMS;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import eu.decentsoftware.holograms.api.holograms.enums.HologramLineType;
import java.util.Set;
import java.util.Objects;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.api.holograms.enums.EnumFlag;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.LinkedHashMap;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.EnumMap;
import java.util.ArrayList;
import lombok.NonNull;
import eu.decentsoftware.holograms.api.actions.Action;
import eu.decentsoftware.holograms.api.actions.ClickType;
import java.util.Map;
import java.util.List;
import eu.decentsoftware.holograms.api.holograms.objects.FlagHolder;

public class HologramPage extends FlagHolder
{
    private int index;
    private final Hologram parent;
    private final List<Integer> clickableEntityIds;
    private final List<HologramLine> lines;
    private final Map<ClickType, List<Action>> actions;
    
    public HologramPage(@NonNull final Hologram parent, final int index) {
        this.clickableEntityIds = new ArrayList<Integer>();
        this.lines = new ArrayList<HologramLine>();
        this.actions = new EnumMap<ClickType, List<Action>>(ClickType.class);
        if (parent == null) {
            throw new NullPointerException("parent is marked non-null but is null");
        }
        this.parent = parent;
        this.index = index;
    }
    
    @NonNull
    public Hologram getParent() {
        return this.parent;
    }
    
    public double getHeight() {
        double height = 0.0;
        for (final HologramLine hologramLine : this.lines) {
            height += hologramLine.getHeight();
        }
        return height;
    }
    
    @NonNull
    public Location getCenter() {
        final Location center = this.parent.getLocation().clone();
        if (this.parent.isDownOrigin()) {
            center.add(0.0, this.getHeight() / 2.0, 0.0);
        }
        else {
            center.subtract(0.0, this.getHeight() / 2.0, 0.0);
        }
        return center;
    }
    
    public int size() {
        return this.lines.size();
    }
    
    @NonNull
    public Map<String, Object> serializeToMap() {
        final Map<String, Object> map = new LinkedHashMap<String, Object>();
        final List<Map<String, Object>> linesMap = new ArrayList<Map<String, Object>>();
        for (int i = 1; i <= this.lines.size(); ++i) {
            final HologramLine line = this.lines.get(i - 1);
            linesMap.add(line.serializeToMap());
        }
        map.put("lines", linesMap);
        final Map<String, List<String>> actionsMap = new LinkedHashMap<String, List<String>>();
        for (final Map.Entry<ClickType, List<Action>> entry : this.getActions().entrySet()) {
            actionsMap.put(entry.getKey().name(), (List)entry.getValue().stream().map(Action::toString).collect(Collectors.toList()));
        }
        map.put("actions", actionsMap);
        return map;
    }
    
    @NonNull
    public HologramPage clone(@NonNull final Hologram parent, final int index) {
        if (parent == null) {
            throw new NullPointerException("parent is marked non-null but is null");
        }
        final HologramPage page = new HologramPage(parent, index);
        for (final HologramLine line : this.getLines()) {
            page.addLine(line.clone(page, page.getNextLineLocation()));
        }
        for (final Map.Entry<ClickType, List<Action>> entry : this.getActions().entrySet()) {
            for (final Action action : entry.getValue()) {
                page.addAction(entry.getKey(), action);
            }
        }
        page.addFlags((EnumFlag[])this.getFlags().toArray(new EnumFlag[0]));
        return page;
    }
    
    public void realignLines() {
        final Location currentLocation = this.parent.getLocation().clone();
        if (this.parent.isDownOrigin()) {
            currentLocation.add(0.0, this.getHeight(), 0.0);
        }
        for (final HologramLine line : this.lines) {
            final Location lineLocation = line.getLocation();
            lineLocation.setX(currentLocation.getX() + line.getOffsetX());
            lineLocation.setY(currentLocation.getY() + line.getOffsetY());
            lineLocation.setZ(currentLocation.getZ() + line.getOffsetZ());
            line.setLocation(lineLocation);
            line.updateLocation(true, new Player[0]);
            currentLocation.subtract(0.0, line.getHeight(), 0.0);
        }
    }
    
    public boolean addLine(@NonNull final HologramLine line) {
        if (line == null) {
            throw new NullPointerException("line is marked non-null but is null");
        }
        this.lines.add(line);
        final Set<Player> viewerPlayers = this.parent.getViewerPlayers(this.index);
        Objects.requireNonNull(line);
        viewerPlayers.forEach(xva$0 -> rec$.show(xva$0));
        this.realignLines();
        return true;
    }
    
    public boolean insertLine(final int index, @NonNull final HologramLine line) {
        if (line == null) {
            throw new NullPointerException("line is marked non-null but is null");
        }
        if (index < 0 || index >= this.size()) {
            return false;
        }
        this.lines.add(index, line);
        final Set<Player> viewerPlayers = this.parent.getViewerPlayers(this.index);
        Objects.requireNonNull(line);
        viewerPlayers.forEach(xva$0 -> rec$.show(xva$0));
        this.realignLines();
        return true;
    }
    
    public boolean setLine(final int index, @NonNull final String content) {
        if (content == null) {
            throw new NullPointerException("content is marked non-null but is null");
        }
        final HologramLine line = this.getLine(index);
        if (line == null) {
            return false;
        }
        final HologramLineType previousType = line.getType();
        line.setContent(content);
        if (line.getType() != previousType || line.getType() == HologramLineType.ENTITY) {
            line.hide(new Player[0]);
            line.show(new Player[0]);
            this.realignLines();
        }
        return true;
    }
    
    public HologramLine getLine(final int index) {
        if (index < 0 || index >= this.size()) {
            return null;
        }
        return this.lines.get(index);
    }
    
    public HologramLine removeLine(final int index) {
        if (index < 0 || index >= this.size()) {
            return null;
        }
        final HologramLine line = this.lines.remove(index);
        if (line != null) {
            line.destroy();
            this.realignLines();
        }
        return line;
    }
    
    public boolean swapLines(final int index1, final int index2) {
        if (index1 < 0 || index1 >= this.size() || index2 < 0 || index2 >= this.size()) {
            return false;
        }
        Collections.swap(this.lines, index1, index2);
        this.realignLines();
        return true;
    }
    
    @NonNull
    public Location getNextLineLocation() {
        if (this.size() == 0) {
            return this.parent.getLocation().clone();
        }
        final HologramLine line = this.lines.get(this.lines.size() - 1);
        return line.getLocation().clone().subtract(0.0, line.getHeight(), 0.0);
    }
    
    @NonNull
    public List<HologramLine> getLines() {
        return (List<HologramLine>)ImmutableList.copyOf((Collection)this.lines);
    }
    
    public boolean isClickable() {
        return !this.parent.hasFlag(EnumFlag.DISABLE_ACTIONS) && this.hasActions();
    }
    
    public int getClickableEntityId(final int index) {
        if (index >= this.clickableEntityIds.size()) {
            this.clickableEntityIds.add(NMS.getInstance().getFreeEntityId());
        }
        return this.clickableEntityIds.get(index);
    }
    
    public boolean hasEntity(final int eid) {
        return this.clickableEntityIds.contains(eid) || this.lines.stream().anyMatch(line -> {
            line.getEntityIds();
            final int[] array;
            final int length = array.length;
            int i = 0;
            while (i < length) {
                final int entityId = array[i];
                if (entityId == eid) {
                    return true;
                }
                else {
                    ++i;
                }
            }
            return false;
        });
    }
    
    public void addAction(@NonNull final ClickType clickType, @NonNull final Action action) {
        if (clickType == null) {
            throw new NullPointerException("clickType is marked non-null but is null");
        }
        if (action == null) {
            throw new NullPointerException("action is marked non-null but is null");
        }
        this.actions.computeIfAbsent(clickType, k -> new ArrayList()).add(action);
    }
    
    public void executeActions(@NonNull final Player player, @NonNull final ClickType clickType) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (clickType == null) {
            throw new NullPointerException("clickType is marked non-null but is null");
        }
        if (!this.actions.containsKey(clickType)) {
            return;
        }
        for (final Action action : this.actions.get(clickType)) {
            final String actionName = action.getType().getName();
            final String actionData = action.getData();
            if (actionName.contains("_PAGE") && actionData == null) {
                action.setData(this.getParent().getName());
            }
            else if (actionName.equals("PAGE") && actionData != null && actionData.matches("\\d+")) {
                action.setData(this.getParent().getName() + ":" + actionData);
            }
            if (!action.execute(player)) {
                action.setData(actionData);
                return;
            }
            action.setData(actionData);
        }
    }
    
    public void clearActions(@NonNull final ClickType clickType) {
        if (clickType == null) {
            throw new NullPointerException("clickType is marked non-null but is null");
        }
        this.actions.remove(clickType);
    }
    
    public void removeAction(@NonNull final ClickType clickType, final int index) {
        if (clickType == null) {
            throw new NullPointerException("clickType is marked non-null but is null");
        }
        this.actions.get(clickType).remove(index);
    }
    
    public List<Action> getActions(@NonNull final ClickType clickType) {
        if (clickType == null) {
            throw new NullPointerException("clickType is marked non-null but is null");
        }
        if (!this.actions.containsKey(clickType)) {
            return new ArrayList<Action>();
        }
        return this.actions.get(clickType);
    }
    
    public boolean hasActions() {
        for (final ClickType value : ClickType.values()) {
            final List<Action> list = this.actions.get(value);
            if (list != null && !list.isEmpty()) {
                return true;
            }
        }
        return false;
    }
    
    @Generated
    public int getIndex() {
        return this.index;
    }
    
    @Generated
    public List<Integer> getClickableEntityIds() {
        return this.clickableEntityIds;
    }
    
    @Generated
    public Map<ClickType, List<Action>> getActions() {
        return this.actions;
    }
    
    @Generated
    public void setIndex(final int index) {
        this.index = index;
    }
}
