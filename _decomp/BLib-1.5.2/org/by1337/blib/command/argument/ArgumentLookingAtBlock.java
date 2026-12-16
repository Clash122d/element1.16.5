// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import javax.annotation.Nullable;
import org.bukkit.util.RayTraceResult;
import org.bukkit.entity.Player;
import java.util.ArrayList;
import java.util.Objects;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import org.by1337.blib.geom.Vec3i;
import org.by1337.blib.command.CommandSyntaxError;
import com.google.common.base.Joiner;
import org.by1337.blib.lang.Lang;
import org.by1337.blib.command.StringReader;
import java.util.List;
import org.bukkit.command.CommandSender;

public class ArgumentLookingAtBlock<T extends CommandSender> extends Argument<T>
{
    private static final List<String> ZERO;
    private static final ArgumentIntegerAllowedMath<CommandSender> MATH;
    
    public ArgumentLookingAtBlock(final String name) {
        super(name);
    }
    
    @Override
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        final List<String> read = this.read(reader);
        if (read.size() != 3) {
            throw new CommandSyntaxError(Lang.getMessage("arg-looking-at-block-expected-3-pos"), new Object[] { Joiner.on(" ").join((Iterable)read) });
        }
        final Integer x = (Integer)ArgumentLookingAtBlock.MATH.process(sender, read.get(0));
        final Integer y = (Integer)ArgumentLookingAtBlock.MATH.process(sender, read.get(1));
        final Integer z = (Integer)ArgumentLookingAtBlock.MATH.process(sender, read.get(2));
        argumentMap.put(this.name, new Vec3i(x, y, z));
    }
    
    @Override
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        final Vec3i block = Objects.requireNonNullElse(this.getBlock(sender), Vec3i.ZERO);
        reader.setCursor(builder.getStart());
        SuggestionsBuilder builder2 = builder.restart();
        ArgumentLookingAtBlock.MATH.tabCompleter(sender, reader, new ArgumentMap<String, Object>(), builder2);
        builder2.suggest(Integer.toString(block.x));
        if (reader.hasNext()) {
            reader.skipSpace();
            builder2 = builder.createOffset(reader.getCursor());
            ArgumentLookingAtBlock.MATH.tabCompleter(sender, reader, new ArgumentMap<String, Object>(), builder2);
            builder2.suggest(Integer.toString(block.y));
        }
        if (reader.hasNext()) {
            reader.skipSpace();
            builder2 = builder.createOffset(reader.getCursor());
            ArgumentLookingAtBlock.MATH.tabCompleter(sender, reader, new ArgumentMap<String, Object>(), builder2);
            builder2.suggest(Integer.toString(block.z));
        }
        builder.add(builder2);
    }
    
    private List<String> read(final StringReader reader) {
        final List<String> list = new ArrayList<String>();
        while (reader.hasNext()) {
            final String str = ArgumentUtils.readString(reader);
            if (str.isBlank()) {
                break;
            }
            list.add(str);
            if (list.size() == 3) {
                break;
            }
            reader.skip();
        }
        return list;
    }
    
    @Nullable
    private Vec3i getBlock(final CommandSender sender) {
        if (!(sender instanceof Player)) {
            return null;
        }
        final Player player = (Player)sender;
        final RayTraceResult result = player.rayTraceBlocks(10.0);
        if (result == null) {
            return null;
        }
        return (result.getHitBlock() == null) ? null : new Vec3i(result.getHitBlock());
    }
    
    @Override
    public boolean allowAsync() {
        return false;
    }
    
    static {
        ZERO = List.of("0");
        MATH = new ArgumentIntegerAllowedMath<CommandSender>("123", List.of("0"));
    }
}
