// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Contract;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.DurationFormat;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.impl.MediumLenghtRussianDurationFormat;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.impl.ShortRussianDurationFormat;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.impl.FullWordEnglishDurationFormat;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.impl.MediumLengthEnglishDurationFormat;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.durationserializer.format.impl.ShortEnglishDurationFormat;

public final class DurationFormats
{
    private static final ShortEnglishDurationFormat shortEnglish;
    private static final MediumLengthEnglishDurationFormat mediumEnglish;
    private static final FullWordEnglishDurationFormat fullEnglish;
    private static final ShortRussianDurationFormat shortRussian;
    private static final MediumLenghtRussianDurationFormat mediumRussian;
    
    @Contract(pure = true)
    @NotNull
    public static DurationFormat shortEnglish() {
        return DurationFormats.shortEnglish;
    }
    
    @Contract(pure = true)
    @NotNull
    public static DurationFormat mediumLengthEnglish() {
        return DurationFormats.mediumEnglish;
    }
    
    @Contract(pure = true)
    @NotNull
    public static DurationFormat fullWordEnglish() {
        return DurationFormats.fullEnglish;
    }
    
    @Contract(pure = true)
    @NotNull
    public static ShortRussianDurationFormat shortRussian() {
        return DurationFormats.shortRussian;
    }
    
    @Contract(pure = true)
    @NotNull
    public static DurationFormat mediumLengthRussian() {
        return DurationFormats.mediumRussian;
    }
    
    @Contract(value = "-> new", pure = true)
    @NotNull
    public static DurationFormat[] allBundled() {
        return new DurationFormat[] { DurationFormats.shortEnglish, DurationFormats.mediumEnglish, DurationFormats.fullEnglish, DurationFormats.shortRussian, DurationFormats.mediumRussian };
    }
    
    private DurationFormats() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        shortEnglish = new ShortEnglishDurationFormat();
        mediumEnglish = new MediumLengthEnglishDurationFormat();
        fullEnglish = new FullWordEnglishDurationFormat();
        shortRussian = new ShortRussianDurationFormat();
        mediumRussian = new MediumLenghtRussianDurationFormat();
    }
}
