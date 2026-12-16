// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.commands.base;

import java.util.List;

public abstract class SubCommand extends BaseCommand
{
    public SubCommand(final String name, final List<String> aliases, final String permission, final String description) {
        super(name, aliases, permission, description);
    }
}
