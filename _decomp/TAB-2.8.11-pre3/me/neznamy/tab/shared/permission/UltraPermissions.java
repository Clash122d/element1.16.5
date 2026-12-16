// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.permission;

import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import java.util.Optional;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.api.TabPlayer;

public class UltraPermissions implements PermissionPlugin
{
    private String version;
    
    public UltraPermissions(final String version) {
        this.version = version;
    }
    
    @Override
    public String getPrimaryGroup(final TabPlayer p) throws Exception {
        final String[] groups = this.getAllGroups(p);
        if (groups.length == 0) {
            return "<null>";
        }
        return groups[0];
    }
    
    @Override
    public String[] getAllGroups(final TabPlayer p) throws Exception {
        Object api = null;
        if (TAB.getInstance().getPlatform().getSeparatorType().equals("server")) {
            api = Class.forName("me.TechsCode.UltraPermissions.bungee.UltraPermissionsBungee").getMethod("getAPI", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        }
        else {
            api = Class.forName("me.TechsCode.UltraPermissions.UltraPermissions").getMethod("getAPI", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        }
        if (api == null) {
            TAB.getInstance().getErrorManager().printError("UltraPermissions v" + this.version + " returned null API");
            return new String[] { "<null>" };
        }
        final Object users = api.getClass().getMethod("getUsers", (Class<?>[])new Class[0]).invoke(api, new Object[0]);
        final Optional<Object> optUser = (Optional<Object>)users.getClass().getMethod("name", String.class).invoke(users, p.getName());
        if (optUser == null || !optUser.isPresent()) {
            TAB.getInstance().getErrorManager().printError("UltraPermissions v" + this.version + " returned null user for " + p.getName() + " (" + p.getUniqueId() + ")");
            return new String[] { "<null>" };
        }
        final Set<String> groups = new HashSet<String>();
        final Object user = optUser.get();
        final Object activeGroups = user.getClass().getMethod("getActiveGroups", (Class<?>[])new Class[0]).invoke(user, new Object[0]);
        final Iterable<Object> bestToWorst = (Iterable<Object>)activeGroups.getClass().getMethod("bestToWorst", (Class<?>[])new Class[0]).invoke(activeGroups, new Object[0]);
        for (final Object group : bestToWorst) {
            groups.add((String)group.getClass().getMethod("getName", (Class<?>[])new Class[0]).invoke(group, new Object[0]));
        }
        return groups.toArray(new String[0]);
    }
    
    @Override
    public String getVersion() {
        return this.version;
    }
}
