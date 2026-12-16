// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.input;

import java.util.function.IntPredicate;
import java.io.Reader;

public class CharacterFilterReader extends AbstractCharacterFilterReader
{
    public CharacterFilterReader(final Reader reader, final int skip) {
        super(reader, c -> c == skip);
    }
    
    public CharacterFilterReader(final Reader reader, final IntPredicate skip) {
        super(reader, skip);
    }
}
