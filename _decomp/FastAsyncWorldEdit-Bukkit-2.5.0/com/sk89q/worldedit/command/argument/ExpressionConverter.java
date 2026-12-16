// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import org.enginehub.piston.converter.FailedConversion;
import org.enginehub.piston.converter.SuccessfulConversion;
import org.enginehub.piston.converter.ConversionResult;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.internal.expression.Expression;
import org.enginehub.piston.converter.ArgumentConverter;

public class ExpressionConverter implements ArgumentConverter<Expression>
{
    public static void register(final CommandManager commandManager) {
        commandManager.registerConverter(Key.of(Expression.class), new ExpressionConverter());
    }
    
    @Override
    public Component describeAcceptableArguments() {
        return TextComponent.of("TODO");
    }
    
    @Override
    public ConversionResult<Expression> convert(final String s, final InjectedValueAccess injectedValueAccess) {
        try {
            final Expression expression = Expression.compile(s, new String[0]);
            expression.optimize();
            return SuccessfulConversion.fromSingle(expression);
        }
        catch (final Exception e) {
            return (ConversionResult<Expression>)FailedConversion.from(e);
        }
    }
}
