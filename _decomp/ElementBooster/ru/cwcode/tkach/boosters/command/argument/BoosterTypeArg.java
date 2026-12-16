// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.command.argument;

import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.tkach.boosters.service.BoosterService;
import ru.cwcode.commands.Argument;

public class BoosterTypeArg extends Argument
{
    private static BoosterService boosterService;
    
    public boolean valid(final String s) {
        return BoosterTypeArg.boosterService.getBooster(s).isPresent();
    }
    
    public Collection<String> completions(final Sender sender) {
        return BoosterTypeArg.boosterService.boosterKeys();
    }
    
    public String argumentName() {
        return "booster type";
    }
    
    public Object map() {
        return BoosterTypeArg.boosterService.getBooster(this.raw).orElseThrow();
    }
}
