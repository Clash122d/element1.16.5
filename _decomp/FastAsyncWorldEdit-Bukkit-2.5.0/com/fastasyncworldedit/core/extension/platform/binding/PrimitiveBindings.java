// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.platform.binding;

import javax.annotation.Nullable;
import com.sk89q.worldedit.math.BlockVector2;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import java.util.Locale;
import com.sk89q.worldedit.internal.expression.ExpressionException;
import com.sk89q.worldedit.internal.expression.EvaluationException;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.internal.expression.Expression;
import com.sk89q.worldedit.WorldEdit;

public class PrimitiveBindings extends Bindings
{
    public PrimitiveBindings(final WorldEdit worldEdit) {
        super(worldEdit);
    }
    
    @Binding
    public Expression getExpression(final String argument) throws ExpressionException {
        try {
            final Expression expression = Expression.compile(argument, new String[0]);
            expression.optimize();
            return expression;
        }
        catch (final EvaluationException e) {
            throw new InputParseException(String.format("Expected '%s' to be a valid number (or a valid mathematical expression)", argument));
        }
        catch (final ExpressionException e2) {
            throw new InputParseException(String.format("Expected '%s' to be a number or valid math expression (error: %s)", argument, e2.getMessage()));
        }
    }
    
    @Binding
    public Boolean getBoolean(final String argument) {
        final String lowerCase = argument.toLowerCase(Locale.ROOT);
        return switch (lowerCase) {
            case "" -> throw new InputParseException(Caption.of("fawe.error.input-parser-exception", new Object[0]));
            case "true",  "yes",  "on",  "y",  "1",  "t" -> true;
            case "false",  "no",  "off",  "f",  "n",  "0" -> false;
            default -> throw new InputParseException(Caption.of("fawe.error.invalid-boolean", TextComponent.of(argument)));
        };
    }
    
    @Binding
    public Vector3 getVector3(final String argument) {
        final String[] radii = argument.split(",");
        double radiusZ = 0.0;
        double radiusX = 0.0;
        double radiusY = 0.0;
        switch (radii.length) {
            case 1: {
                radiusY = (radiusX = (radiusZ = parseNumericInput(radii[0])));
                break;
            }
            case 3: {
                radiusX = parseNumericInput(radii[0]);
                radiusY = parseNumericInput(radii[1]);
                radiusZ = parseNumericInput(radii[2]);
                break;
            }
            default: {
                throw new InputParseException("You must either specify 1 or 3 radius values.");
            }
        }
        return Vector3.at(radiusX, radiusY, radiusZ);
    }
    
    @Binding
    public Vector2 getVector2(final String argument) {
        final String radiusString = argument;
        final String[] radii = radiusString.split(",");
        double radiusX = 0.0;
        double radiusZ = 0.0;
        switch (radii.length) {
            case 1: {
                radiusZ = (radiusX = parseNumericInput(radii[0]));
                break;
            }
            case 2: {
                radiusX = parseNumericInput(radii[0]);
                radiusZ = parseNumericInput(radii[1]);
                break;
            }
            default: {
                throw new InputParseException("You must either specify 1 or 2 radius values.");
            }
        }
        return Vector2.at(radiusX, radiusZ);
    }
    
    @Binding
    public BlockVector3 getBlockVector3(final String argument) {
        final String radiusString = argument;
        final String[] radii = radiusString.split(",");
        double radiusZ = 0.0;
        double radiusX = 0.0;
        double radiusY = 0.0;
        switch (radii.length) {
            case 1: {
                radiusY = (radiusX = (radiusZ = parseNumericInput(radii[0])));
                break;
            }
            case 3: {
                radiusX = parseNumericInput(radii[0]);
                radiusY = parseNumericInput(radii[1]);
                radiusZ = parseNumericInput(radii[2]);
                break;
            }
            default: {
                throw new InputParseException("You must either specify 1 or 3 radius values.");
            }
        }
        return BlockVector3.at(radiusX, radiusY, radiusZ);
    }
    
    @Binding
    public BlockVector2 getBlockVector2(final String argument) {
        final String[] radii = argument.split(",");
        double radiusX = 0.0;
        double radiusZ = 0.0;
        switch (radii.length) {
            case 1: {
                radiusZ = (radiusX = parseNumericInput(radii[0]));
                break;
            }
            case 2: {
                radiusX = parseNumericInput(radii[0]);
                radiusZ = parseNumericInput(radii[1]);
                break;
            }
            default: {
                throw new InputParseException("You must either specify 1 or 2 radius values.");
            }
        }
        return BlockVector2.at(radiusX, radiusZ);
    }
    
    @Nullable
    public static Double parseNumericInput(@Nullable final String input) {
        if (input == null) {
            return null;
        }
        try {
            return Double.parseDouble(input);
        }
        catch (final NumberFormatException e1) {
            try {
                final Expression expression = Expression.compile(input, new String[0]);
                return expression.evaluate(new double[0]);
            }
            catch (final EvaluationException e2) {
                throw new InputParseException(String.format("Expected '%s' to be a valid number (or a valid mathematical expression)", input));
            }
            catch (final ExpressionException e3) {
                throw new InputParseException(String.format("Expected '%s' to be a number or valid math expression (error: %s)", input, e3.getMessage()));
            }
        }
    }
}
