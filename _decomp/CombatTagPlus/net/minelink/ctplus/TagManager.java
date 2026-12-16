// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus;

import java.util.Collection;
import net.minelink.ctplus.event.PlayerCombatTagEndEvent;
import net.minelink.ctplus.compat.api.NpcPlayerHelper;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.minelink.ctplus.event.PlayerCombatTagEvent;
import java.util.Set;
import java.util.EnumSet;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.UUID;
import java.util.Map;

public final class TagManager
{
    private final CombatTagPlus plugin;
    private final Map<UUID, Tag> tags;
    
    TagManager(final CombatTagPlus plugin) {
        this.tags = new HashMap<UUID, Tag>();
        this.plugin = plugin;
    }
    
    void purgeExpired() {
        this.tags.values().removeIf(Tag::isExpired);
    }
    
    public void tag(final Player victim, final Player attacker) {
        this.tag(victim, attacker, EnumSet.of(Flag.TAG_VICTIM, Flag.TAG_ATTACKER));
    }
    
    public void tag(Player victim, Player attacker, final Set<Flag> flags) {
        final NpcPlayerHelper helper = this.plugin.getNpcPlayerHelper();
        UUID victimId = null;
        if (victim != null) {
            if (victim.getHealth() <= 0.0 || victim.isDead()) {
                victim = null;
            }
            else if (helper.isNpc(victim)) {
                victimId = helper.getIdentity(victim).getId();
            }
            else if (!victim.hasPermission("ctplus.bypass.tag")) {
                victimId = victim.getUniqueId();
            }
            else {
                victim = null;
            }
        }
        UUID attackerId = null;
        if (attacker != null) {
            if (attacker.getHealth() <= 0.0 || attacker.isDead() || attacker == victim) {
                attacker = null;
            }
            else if (helper.isNpc(attacker)) {
                attackerId = helper.getIdentity(attacker).getId();
            }
            else if (!attacker.hasPermission("ctplus.bypass.tag")) {
                attackerId = attacker.getUniqueId();
            }
            else {
                attacker = null;
            }
        }
        if (victim == null && attacker == null) {
            return;
        }
        final int tagDuration = this.plugin.getSettings().getTagDuration();
        final PlayerCombatTagEvent event = new PlayerCombatTagEvent(victim, attacker, tagDuration);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        final long expireTime = System.currentTimeMillis() + event.getTagDuration() * 1000L;
        final Tag tag = new Tag(helper, expireTime, victim, attacker);
        if (victim != null && flags.contains(Flag.TAG_VICTIM)) {
            this.tags.put(victimId, tag);
        }
        if (attacker != null && flags.contains(Flag.TAG_ATTACKER)) {
            this.tags.put(attackerId, tag);
        }
    }
    
    public boolean untag(final UUID playerId) {
        final Tag tag = this.tags.remove(playerId);
        if (tag != null) {
            new PlayerCombatTagEndEvent(playerId, tag).callEvent();
        }
        return tag != null && !tag.isExpired();
    }
    
    public Tag getTag(final UUID playerId) {
        return this.getTag(playerId, false);
    }
    
    public Tag getTag(final UUID playerId, final boolean includeHidden) {
        final Tag tag = this.tags.get(playerId);
        if (tag == null || tag.isExpired() || (!includeHidden && this.plugin.getSettings().onlyTagAttacker() && tag.getVictimId().equals(playerId))) {
            return null;
        }
        return tag;
    }
    
    public boolean isTagged(final UUID playerId) {
        final Tag tag = this.tags.get(playerId);
        final boolean tagged = tag != null && !tag.isExpired();
        if (tagged && this.plugin.getSettings().onlyTagAttacker()) {
            return !tag.getVictimId().equals(playerId);
        }
        return tagged;
    }
    
    public Collection<Tag> getAllTags() {
        return this.tags.values();
    }
    
    public enum Flag
    {
        TAG_VICTIM, 
        TAG_ATTACKER;
    }
}
