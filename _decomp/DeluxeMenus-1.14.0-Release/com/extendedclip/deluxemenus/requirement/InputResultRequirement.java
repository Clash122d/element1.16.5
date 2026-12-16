// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import com.extendedclip.deluxemenus.DeluxeMenus;
import com.extendedclip.deluxemenus.menu.MenuHolder;

public class InputResultRequirement extends Requirement
{
    private final String input;
    private final String result;
    private final RequirementType type;
    
    public InputResultRequirement(final RequirementType type, final String input, final String result) {
        this.input = input;
        this.result = result;
        this.type = type;
    }
    
    @Override
    public boolean evaluate(final MenuHolder holder) {
        final String parsedInput = holder.setPlaceholders(this.input);
        final String parsedResult = holder.setPlaceholders(this.result);
        switch (this.type) {
            case STRING_CONTAINS: {
                return parsedInput.contains(parsedResult);
            }
            case STRING_EQUALS: {
                return parsedInput.equals(parsedResult);
            }
            case STRING_EQUALS_IGNORECASE: {
                return parsedInput.equalsIgnoreCase(parsedResult);
            }
            case STRING_DOES_NOT_CONTAIN: {
                return !parsedInput.contains(parsedResult);
            }
            case STRING_DOES_NOT_EQUAL: {
                return !parsedInput.equals(parsedResult);
            }
            case STRING_DOES_NOT_EQUAL_IGNORECASE: {
                return !parsedInput.equalsIgnoreCase(parsedResult);
            }
            default: {
                double in;
                try {
                    in = Double.parseDouble(parsedInput);
                }
                catch (final NumberFormatException exception) {
                    DeluxeMenus.printStacktrace("Input for comparison requirement is an invalid number: " + parsedInput, (Throwable)exception);
                    return false;
                }
                double res;
                try {
                    res = Double.parseDouble(parsedResult);
                }
                catch (final NumberFormatException exception) {
                    DeluxeMenus.printStacktrace("Output for comparison requirement is an invalid number: " + parsedResult, (Throwable)exception);
                    return false;
                }
                switch (this.type) {
                    case GREATER_THAN: {
                        return in > res;
                    }
                    case GREATER_THAN_EQUAL_TO: {
                        return in >= res;
                    }
                    case EQUAL_TO: {
                        return in == res;
                    }
                    case NOT_EQUAL_TO: {
                        return in != res;
                    }
                    case LESS_THAN_EQUAL_TO: {
                        return in <= res;
                    }
                    case LESS_THAN: {
                        return in < res;
                    }
                    default: {
                        return false;
                    }
                }
                break;
            }
        }
    }
}
