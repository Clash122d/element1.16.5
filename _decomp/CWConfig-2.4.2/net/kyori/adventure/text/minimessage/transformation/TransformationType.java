// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.minimessage.transformation;

import java.util.function.Predicate;
import net.kyori.adventure.text.minimessage.transformation.inbuild.PreTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.ResetTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.RainbowTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.GradientTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.FontTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.InsertionTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.TranslatableTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.KeybindTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.ClickTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.HoverTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.DecorationTransformation;
import net.kyori.adventure.text.minimessage.transformation.inbuild.ColorTransformation;

public final class TransformationType<T extends Transformation>
{
    public static final TransformationType<ColorTransformation> COLOR;
    public static final TransformationType<DecorationTransformation> DECORATION;
    public static final TransformationType<HoverTransformation> HOVER_EVENT;
    public static final TransformationType<ClickTransformation> CLICK_EVENT;
    public static final TransformationType<KeybindTransformation> KEYBIND;
    public static final TransformationType<TranslatableTransformation> TRANSLATABLE;
    public static final TransformationType<InsertionTransformation> INSERTION;
    public static final TransformationType<FontTransformation> FONT;
    public static final TransformationType<GradientTransformation> GRADIENT;
    public static final TransformationType<RainbowTransformation> RAINBOW;
    public static final TransformationType<ResetTransformation> RESET;
    public static final TransformationType<PreTransformation> PRE;
    final Predicate<String> canParse;
    final TransformationParser<T> parser;
    
    TransformationType(final Predicate<String> canParse, final TransformationParser<T> parser) {
        this.canParse = canParse;
        this.parser = parser;
    }
    
    static {
        COLOR = new TransformationType<ColorTransformation>(ColorTransformation::canParse, new ColorTransformation.Parser());
        DECORATION = new TransformationType<DecorationTransformation>(DecorationTransformation::canParse, new DecorationTransformation.Parser());
        HOVER_EVENT = new TransformationType<HoverTransformation>(HoverTransformation::canParse, new HoverTransformation.Parser());
        CLICK_EVENT = new TransformationType<ClickTransformation>(ClickTransformation::canParse, new ClickTransformation.Parser());
        KEYBIND = new TransformationType<KeybindTransformation>(KeybindTransformation::canParse, new KeybindTransformation.Parser());
        TRANSLATABLE = new TransformationType<TranslatableTransformation>(TranslatableTransformation::canParse, new TranslatableTransformation.Parser());
        INSERTION = new TransformationType<InsertionTransformation>(InsertionTransformation::canParse, new InsertionTransformation.Parser());
        FONT = new TransformationType<FontTransformation>(FontTransformation::canParse, new FontTransformation.Parser());
        GRADIENT = new TransformationType<GradientTransformation>(GradientTransformation::canParse, new GradientTransformation.Parser());
        RAINBOW = new TransformationType<RainbowTransformation>(RainbowTransformation::canParse, new RainbowTransformation.Parser());
        RESET = new TransformationType<ResetTransformation>(ResetTransformation::canParse, new ResetTransformation.Parser());
        PRE = new TransformationType<PreTransformation>(PreTransformation::canParse, new PreTransformation.Parser());
    }
}
