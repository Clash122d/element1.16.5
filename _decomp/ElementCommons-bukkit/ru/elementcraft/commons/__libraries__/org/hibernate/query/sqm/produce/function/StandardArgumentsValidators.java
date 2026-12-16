// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;

public final class StandardArgumentsValidators
{
    public static final ArgumentsValidator NONE;
    public static final ArgumentsValidator NO_ARGS;
    
    private StandardArgumentsValidators() {
    }
    
    public static ArgumentsValidator min(final int minNumOfArgs) {
        if (minNumOfArgs < 1) {
            throw new IllegalArgumentException();
        }
        return new ArgumentsValidator() {
            @Override
            public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
                if (arguments.size() < minNumOfArgs) {
                    throw new FunctionArgumentException(String.format(Locale.ROOT, "Function %s() requires at least %d arguments, but only %d arguments given", functionName, minNumOfArgs, arguments.size()));
                }
            }
            
            @Override
            public String getSignature() {
                final StringBuilder sig = new StringBuilder("(");
                for (int i = 0; i < minNumOfArgs; ++i) {
                    if (i != 0) {
                        sig.append(", ");
                    }
                    sig.append("arg").append(i);
                }
                sig.append("[, arg");
                sig.append(minNumOfArgs);
                sig.append("[, ...]])");
                return sig.toString();
            }
        };
    }
    
    public static ArgumentsValidator exactly(final int number) {
        return new ArgumentsValidator() {
            @Override
            public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
                if (arguments.size() != number) {
                    throw new FunctionArgumentException(String.format(Locale.ROOT, "Function %s() has %d parameters, but %d arguments given", functionName, number, arguments.size()));
                }
            }
            
            @Override
            public String getSignature() {
                final StringBuilder sig = new StringBuilder("(");
                for (int i = 0; i < number; ++i) {
                    if (i != 0) {
                        sig.append(", ");
                    }
                    sig.append("arg");
                    if (number > 1) {
                        sig.append(i);
                    }
                }
                sig.append(")");
                return sig.toString();
            }
        };
    }
    
    public static ArgumentsValidator max(final int maxNumOfArgs) {
        return new ArgumentsValidator() {
            @Override
            public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
                if (arguments.size() > maxNumOfArgs) {
                    throw new FunctionArgumentException(String.format(Locale.ROOT, "Function %s() allows at most %d arguments, but %d arguments given", functionName, maxNumOfArgs, arguments.size()));
                }
            }
            
            @Override
            public String getSignature() {
                final StringBuilder sig = new StringBuilder("([");
                for (int i = 0; i < maxNumOfArgs; ++i) {
                    if (i != 0) {
                        sig.append(", ");
                    }
                    sig.append("arg").append(i);
                }
                sig.append("])");
                return sig.toString();
            }
        };
    }
    
    public static ArgumentsValidator between(final int minNumOfArgs, final int maxNumOfArgs) {
        return new ArgumentsValidator() {
            @Override
            public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
                if (arguments.size() < minNumOfArgs || arguments.size() > maxNumOfArgs) {
                    throw new FunctionArgumentException(String.format(Locale.ROOT, "Function %s() requires between %d and %d arguments, but %d arguments given", functionName, minNumOfArgs, maxNumOfArgs, arguments.size()));
                }
            }
            
            @Override
            public String getSignature() {
                final StringBuilder sig = new StringBuilder("(");
                for (int i = 0; i < maxNumOfArgs; ++i) {
                    if (i == minNumOfArgs) {
                        sig.append("[");
                    }
                    if (i != 0) {
                        sig.append(", ");
                    }
                    sig.append("arg").append(i);
                }
                sig.append("])");
                return sig.toString();
            }
        };
    }
    
    public static ArgumentsValidator of(final Class<?> javaType) {
        return new ArgumentsValidator() {
            @Override
            public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
                for (final SqmTypedNode<?> argument : arguments) {
                    final Class<?> argType = argument.getNodeJavaType().getJavaTypeClass();
                    if (!javaType.isAssignableFrom(argType)) {
                        throw new FunctionArgumentException(String.format(Locale.ROOT, "Function %s() has parameters of type %s, but argument of type %s given", functionName, javaType.getName(), argType.getName()));
                    }
                }
            }
        };
    }
    
    public static ArgumentsValidator composite(final ArgumentsValidator... validators) {
        return composite(Arrays.asList(validators));
    }
    
    public static ArgumentsValidator composite(final List<ArgumentsValidator> validators) {
        return new ArgumentsValidator() {
            @Override
            public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
                validators.forEach(individualValidator -> individualValidator.validate(arguments, functionName, typeConfiguration));
            }
        };
    }
    
    static {
        NONE = new ArgumentsValidator() {
            @Override
            public String getSignature() {
                return "([arg0[, ...]])";
            }
        };
        NO_ARGS = new ArgumentsValidator() {
            @Override
            public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
                if (!arguments.isEmpty()) {
                    throw new FunctionArgumentException(String.format(Locale.ROOT, "Function %s has no parameters, but %d arguments given", functionName, arguments.size()));
                }
            }
            
            @Override
            public String getSignature() {
                return "()";
            }
        };
    }
}
