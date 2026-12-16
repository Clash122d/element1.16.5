// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shared.utils.FluentList;
import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;
import java.util.List;
import net.skinsrestorer.shadow.configme.Comment;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class ProxyConfig implements SettingsHolder
{
    public static final Property<Boolean> NOT_ALLOWED_COMMAND_SERVERS_ENABLED;
    @Comment({ "Whether ONLY servers from the list below are allowed to use SkinsRestorer commands." })
    public static final Property<Boolean> NOT_ALLOWED_COMMAND_SERVERS_ALLOWLIST;
    @Comment({ "Block players from executing SkinsRestorer commands before having joined a server. (RECOMMENDED)" })
    public static final Property<Boolean> NOT_ALLOWED_COMMAND_SERVERS_IF_NONE_BLOCK_COMMAND;
    public static final Property<List<String>> NOT_ALLOWED_COMMAND_SERVERS;
    
    @Override
    public void registerComments(final CommentsConfiguration conf) {
        conf.setComment("proxy", "\n", "\n#########", "\n# Proxy #", "\n#########", "\n", "Change proxy specific settings here.");
        conf.setComment("proxy.notAllowedCommandServers", "Disable all SkinsRestorer commands on specific backend servers.", "[!] This only works & is relevant if you're using proxies like bungee / waterfall");
    }
    
    static {
        NOT_ALLOWED_COMMAND_SERVERS_ENABLED = PropertyInitializer.newProperty("proxy.notAllowedCommandServers.enabled", true);
        NOT_ALLOWED_COMMAND_SERVERS_ALLOWLIST = PropertyInitializer.newProperty("proxy.notAllowedCommandServers.allowList", false);
        NOT_ALLOWED_COMMAND_SERVERS_IF_NONE_BLOCK_COMMAND = PropertyInitializer.newProperty("proxy.notAllowedCommandServers.ifNoServerBlockCommand", false);
        NOT_ALLOWED_COMMAND_SERVERS = PropertyInitializer.newListProperty("proxy.notAllowedCommandServers.list", FluentList.of("auth"));
    }
}
