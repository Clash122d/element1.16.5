// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.schematic;

import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ArgumentExecutor;
import java.util.Optional;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;

public interface SchematicContext<SENDER>
{
    Invocation<SENDER> getInvocation();
    
    List<CommandSection<SENDER>> getSections();
    
    Optional<ArgumentExecutor<SENDER>> getExecutor();
    
    List<AnnotatedParameter<SENDER, ?>> getAllArguments();
}
