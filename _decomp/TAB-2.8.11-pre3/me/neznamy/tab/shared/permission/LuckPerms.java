// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.permission;

import java.util.Optional;
import net.luckperms.api.query.QueryOptions;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.luckperms.api.node.types.InheritanceNode;
import java.util.function.Function;
import java.util.function.Predicate;
import net.luckperms.api.node.NodeType;
import java.util.Set;
import net.luckperms.api.model.user.User;
import me.neznamy.tab.shared.TAB;
import net.luckperms.api.LuckPermsProvider;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.placeholders.PrefixSuffixProvider;

public class LuckPerms implements PermissionPlugin, PrefixSuffixProvider
{
    private String version;
    
    public LuckPerms(final String version) {
        this.version = version;
    }
    
    @Override
    public String getPrimaryGroup(final TabPlayer p) {
        if (this.version.startsWith("4")) {
            return "Upgrade to LuckPerms 5";
        }
        final User user = LuckPermsProvider.get().getUserManager().getUser(p.getUniqueId());
        if (user == null) {
            TAB.getInstance().getErrorManager().printError("LuckPerms v" + this.version + " returned null user for " + p.getName() + " (" + p.getUniqueId() + ") (func: getPrimaryGroup)");
            return "<null>";
        }
        return user.getPrimaryGroup();
    }
    
    @Override
    public String[] getAllGroups(final TabPlayer p) {
        if (this.version.startsWith("4")) {
            return new String[] { "Upgrade to LuckPerms 5" };
        }
        final User user = LuckPermsProvider.get().getUserManager().getUser(p.getUniqueId());
        if (user == null) {
            TAB.getInstance().getErrorManager().printError("LuckPerms v" + this.version + " returned null user for " + p.getName() + " (" + p.getUniqueId() + ") (func: getAllGroups)");
            return new String[] { "<null>" };
        }
        return user.getNodes().stream().filter((Predicate<? super Object>)NodeType.INHERITANCE::matches).map((Function<? super Object, ?>)NodeType.INHERITANCE::cast).map((Function<? super Object, ?>)InheritanceNode::getGroupName).collect((Collector<? super Object, ?, Set<Object>>)Collectors.toSet()).toArray(new String[0]);
    }
    
    @Override
    public String getPrefix(final TabPlayer p) {
        if (this.version.startsWith("4")) {
            return "Upgrade to LuckPerms 5";
        }
        final User user = LuckPermsProvider.get().getUserManager().getUser(p.getUniqueId());
        if (user == null) {
            TAB.getInstance().getErrorManager().printError("LuckPerms v" + this.version + " returned null user for " + p.getName() + " (" + p.getUniqueId() + ") (func: getPrefix)");
            return "";
        }
        final Optional<QueryOptions> options = LuckPermsProvider.get().getContextManager().getQueryOptions(user);
        if (!options.isPresent()) {
            return "";
        }
        final String prefix = user.getCachedData().getMetaData((QueryOptions)options.get()).getPrefix();
        return (prefix == null) ? "" : prefix;
    }
    
    @Override
    public String getSuffix(final TabPlayer p) {
        if (this.version.startsWith("4")) {
            return "Upgrade to LuckPerms 5";
        }
        final User user = LuckPermsProvider.get().getUserManager().getUser(p.getUniqueId());
        if (user == null) {
            TAB.getInstance().getErrorManager().printError("LuckPerms v" + this.version + " returned null user for " + p.getName() + " (" + p.getUniqueId() + ") (func: getSuffix)");
            return "";
        }
        final Optional<QueryOptions> options = LuckPermsProvider.get().getContextManager().getQueryOptions(user);
        if (!options.isPresent()) {
            return "";
        }
        final String suffix = user.getCachedData().getMetaData((QueryOptions)options.get()).getSuffix();
        return (suffix == null) ? "" : suffix;
    }
    
    @Override
    public String getVersion() {
        return this.version;
    }
}
