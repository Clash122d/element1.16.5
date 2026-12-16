// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

import ru.elementcraft.commons.__libraries__.panda_std.Option;

public class CharacterArgument extends AbstractBasicTypeArgument<Character>
{
    public CharacterArgument() {
        super(CharacterArgument::parse, () -> TypeUtils.CHARACTER_SUGGESTION);
    }
    
    private static char parse(final String argument) {
        return Option.of(argument).filter(arg -> arg.length() == 1).map(arg -> Character.valueOf(arg.charAt(0))).orThrow(() -> new IllegalArgumentException("Argument is not character"));
    }
}
