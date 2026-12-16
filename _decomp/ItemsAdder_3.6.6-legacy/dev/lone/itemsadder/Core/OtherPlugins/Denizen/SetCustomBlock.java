// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.Core.OtherPlugins.Denizen;

import java.util.Iterator;
import ia.m.eJ;
import com.denizenscript.denizencore.exceptions.InvalidArgumentsRuntimeException;
import ia.m.G;
import com.denizenscript.denizencore.utilities.debugging.Debuggable;
import com.denizenscript.denizencore.utilities.debugging.Debug;
import java.util.List;
import com.denizenscript.denizencore.scripts.ScriptEntry$ArgumentIterator;
import com.denizenscript.denizencore.exceptions.InvalidArgumentsException;
import com.denizenscript.denizencore.objects.core.ElementTag;
import com.denizenscript.denizencore.objects.core.ListTag;
import com.denizenscript.denizen.objects.LocationTag;
import com.denizenscript.denizencore.objects.Argument;
import com.denizenscript.denizencore.scripts.ScriptEntry;
import java.util.Set;
import com.denizenscript.denizen.objects.MaterialTag;
import com.denizenscript.denizencore.objects.properties.PropertyParser;
import com.denizenscript.denizencore.objects.properties.PropertyParser$ClassPropertiesInfo;
import com.denizenscript.denizencore.scripts.commands.AbstractCommand$TabCompletionsBuilder;
import com.denizenscript.denizencore.scripts.commands.AbstractCommand;

public class SetCustomBlock extends AbstractCommand
{
    public SetCustomBlock() {
        this.setName("set_custom_block");
        this.setSyntax("set_custom_block [<location>|...] [<namespaced_id>]");
        this.setRequiredArguments(1, 2);
        this.isProcedural = false;
        this.allowedDynamicPrefixes = true;
    }
    
    public void addCustomTabCompletions(final AbstractCommand$TabCompletionsBuilder abstractCommand$TabCompletionsBuilder) {
        abstractCommand$TabCompletionsBuilder.add((Set)PropertyParser.propertiesByClass.get(MaterialTag.class).propertiesByMechanism.keySet());
    }
    
    public void parseArgs(final ScriptEntry scriptEntry) {
        for (final Argument argument : scriptEntry) {
            if (!scriptEntry.hasObject("locations") && argument.matchesArgumentList((Class)LocationTag.class)) {
                scriptEntry.addObject("locations", (Object)((ListTag)argument.asType((Class)ListTag.class)).filter((Class)LocationTag.class, scriptEntry));
            }
            else if (!scriptEntry.hasObject("namespaced_id")) {
                scriptEntry.addObject("namespaced_id", (Object)new ElementTag(argument.getRawValue()));
            }
            else {
                argument.reportUnhandled();
            }
        }
        if (!scriptEntry.hasObject("locations")) {
            throw new InvalidArgumentsException("You must specify a location!");
        }
        if (!scriptEntry.hasObject("namespaced_id")) {
            throw new InvalidArgumentsException("You must specify a namespaced_id!");
        }
    }
    
    public void execute(final ScriptEntry scriptEntry) {
        final ElementTag element = scriptEntry.getElement("namespaced_id");
        final List list = (List)scriptEntry.getObject("locations");
        if (scriptEntry.dbCallShouldDebug()) {
            Debug.report((Debuggable)scriptEntry, this.getName(), new Object[] { db("locations", (Object)list), element });
        }
        final eJ r = G.k().r(element.asString());
        if (r == null) {
            throw new InvalidArgumentsRuntimeException("Not a custom ItemAdder block: " + element.asString());
        }
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            r.ax(((LocationTag)iterator.next()).getBlock());
        }
    }
}
