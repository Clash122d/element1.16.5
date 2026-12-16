// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.title;

import java.time.Duration;
import net.kyori.adventure.util.Ticks;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.ApiStatus;
import net.kyori.examination.Examinable;

@ApiStatus.NonExtendable
public interface Title extends Examinable
{
    public static final Times DEFAULT_TIMES = Times.of(Ticks.duration(10L), Ticks.duration(70L), Ticks.duration(20L));
    
    default Title title(final Component title, final Component subtitle) {
        return title(title, subtitle, Title.DEFAULT_TIMES);
    }
    
    default Title title(final Component title, final Component subtitle, final Times times) {
        return new TitleImpl(title, subtitle, times);
    }
    
    Component title();
    
    Component subtitle();
    
    Times times();
    
    public interface Times extends Examinable
    {
        default Times of(final Duration fadeIn, final Duration stay, final Duration fadeOut) {
            return new TitleImpl.TimesImpl(fadeIn, stay, fadeOut);
        }
        
        Duration fadeIn();
        
        Duration stay();
        
        Duration fadeOut();
    }
}
