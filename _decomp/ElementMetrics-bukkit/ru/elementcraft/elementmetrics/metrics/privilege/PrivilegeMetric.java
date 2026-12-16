// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.metrics.privilege;

import net.luckperms.api.model.group.GroupManager;
import net.md_5.bungee.api.ChatColor;
import java.util.concurrent.ExecutionException;
import net.luckperms.api.model.group.Group;
import java.util.Optional;
import net.luckperms.api.LuckPermsProvider;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerPrivilegeEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class PrivilegeMetric extends CountMetric<PlayerPrivilegeEntity>
{
    private final String groupName;
    private final int days;
    private final boolean subscribe;
    
    public PrivilegeMetric(final List<PlayerPrivilegeEntity> statisticsEntityList, final String groupName, final int days, final boolean subscribe) {
        super(statisticsEntityList, statisticsEntity -> {
            if (!subscribe) {
                return statisticsEntity.getDonate().equals(groupName) && statisticsEntity.getDays() == days;
            }
            else {
                return statisticsEntity.getDonate().equals(groupName) && statisticsEntity.getDays() == days && statisticsEntity.getUntil() > System.currentTimeMillis();
            }
        });
        this.groupName = groupName;
        this.days = days;
        this.subscribe = subscribe;
    }
    
    @Override
    public String getName() {
        if (this.days == 0) {
            return getGroupDisplayName(this.groupName) + " \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430, \u043f\u043e\u043a\u0443\u043f\u043e\u043a";
        }
        return getGroupDisplayName(this.groupName) + " " + this.days + " \u0434\u043d\u0435\u0439, " + (this.subscribe ? "\u0430\u043a\u0442\u0438\u0432\u043d\u044b\u0445 \u043f\u043e\u0434\u043f\u0438\u0441\u043e\u043a" : "\u043f\u043e\u043a\u0443\u043f\u043a\u0438");
    }
    
    public static String getGroupDisplayName(final String name) {
        final GroupManager groupManager = LuckPermsProvider.get().getGroupManager();
        final Group tmp = groupManager.getGroup(name);
        if (tmp != null) {
            return name;
        }
        Optional<Group> groupOptional;
        try {
            groupOptional = groupManager.loadGroup(name).get();
        }
        catch (final InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
        String prefix = "";
        final Group group = groupOptional.orElse(null);
        if (group != null) {
            prefix = group.getCachedData().getMetaData().getPrefix();
        }
        return ChatColor.stripColor((prefix != null) ? prefix : "default");
    }
}
