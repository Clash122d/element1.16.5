// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.util;

import org.enginehub.piston.Command;
import java.util.Iterator;
import java.util.SortedSet;
import org.enginehub.piston.config.ColorConfig;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Optional;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.SubCommandPart;
import com.google.common.base.Preconditions;
import org.enginehub.piston.part.NoArgCommandFlag;
import java.util.TreeSet;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.part.CommandPart;
import java.util.stream.Stream;

public class PartHelper
{
    public static void appendUsage(final Stream<CommandPart> parts, final TextComponent.Builder output) {
        final Stream.Builder<Component> other = Stream.builder();
        final SortedSet<Character> flags = new TreeSet<Character>();
        final Iterator<CommandPart> iterator = parts.iterator();
        final Stream.Builder<Component> postOSC = Stream.builder();
        SubCommandPart optionalSubCommand = null;
        while (iterator.hasNext()) {
            final CommandPart part = iterator.next();
            if (part instanceof NoArgCommandFlag) {
                Preconditions.checkState(optionalSubCommand == null, (Object)"All flags should come before sub-commands.");
                flags.add(((NoArgCommandFlag)part).getName());
            }
            else if (part instanceof SubCommandPart && !part.isRequired()) {
                optionalSubCommand = (SubCommandPart)part;
            }
            else {
                ((optionalSubCommand == null) ? other : postOSC).add(part.getTextRepresentation());
            }
        }
        final Stream<Component> flagsString = Optional.of(flags).filter(x -> !x.isEmpty()).map(f -> f.stream().map(String::valueOf).collect(Collectors.joining(""))).map(text -> ColorConfig.partWrapping().wrap(TextComponent.of("["), ColorConfig.mainText().wrap("-" + text), TextComponent.of("]"))).map((Function<? super Object, ? extends Stream<Component>>)Stream::of).orElse(Stream.empty());
        final Stream<Component> afterFlags = (optionalSubCommand == null) ? other.build() : Stream.concat((Stream<? extends Component>)other.build(), (Stream<? extends Component>)buildOptionalMerging(optionalSubCommand, postOSC.build()));
        final Iterator<Component> usages = Stream.concat((Stream<?>)flagsString, (Stream<?>)afterFlags).iterator();
        while (usages.hasNext()) {
            output.append(usages.next());
            if (usages.hasNext()) {
                output.append(TextComponent.of(" "));
            }
        }
    }
    
    private static Stream<Component> buildOptionalMerging(final SubCommandPart optionalSubCommand, final Stream<Component> postComponents) {
        return Stream.of(ColorConfig.partWrapping().wrap(TextComponent.of("<"), optionalSubCommand.getCommands().stream().map(Command::getName).map((Function<? super Object, ?>)ColorConfig.mainText()::wrap).collect((Collector<? super Object, ?, Component>)ComponentHelper.joiningWithBar()), TextComponent.of("|"), postComponents.collect(ComponentHelper.joiningTexts(TextComponent.empty(), TextComponent.of(" "), TextComponent.empty())), TextComponent.of(">")));
    }
}
