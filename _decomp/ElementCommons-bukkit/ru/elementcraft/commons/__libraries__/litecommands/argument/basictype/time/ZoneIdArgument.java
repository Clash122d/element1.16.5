// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype.time;

import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.InvalidUsage;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.time.ZoneId;
import ru.elementcraft.commons.__libraries__.litecommands.argument.simple.OneArgument;

public class ZoneIdArgument implements OneArgument<ZoneId>
{
    @Override
    public Result<ZoneId, InvalidUsage> parse(final LiteInvocation invocation, final String argument) {
        return Result.supplyThrowing(() -> ZoneId.of(argument)).mapErr(exception -> InvalidUsage.INSTANCE);
    }
    
    @Override
    public List<Suggestion> suggest(final LiteInvocation invocation) {
        return Suggestion.of(ZoneId.getAvailableZoneIds());
    }
}
