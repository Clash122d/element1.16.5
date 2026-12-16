// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.regexp;

public class recompile
{
    public static void main(final String[] array) {
        final RECompiler reCompiler = new RECompiler();
        if (array.length <= 0 || array.length % 2 != 0) {
            System.out.println("Usage: recompile <patternname> <pattern>");
            System.exit(0);
        }
        for (int i = 0; i < array.length; i += 2) {
            try {
                final String s = array[i];
                final String str = array[i + 1];
                final String string = String.valueOf(s) + "PatternInstructions";
                System.out.print("\n    // Pre-compiled regular expression '" + str + "'\n" + "    private static char[] " + string + " = \n    {");
                final REProgram compile = reCompiler.compile(str);
                final int n = 7;
                final char[] instructions = compile.getInstructions();
                for (int j = 0; j < instructions.length; ++j) {
                    if (j % n == 0) {
                        System.out.print("\n        ");
                    }
                    String s2;
                    for (s2 = Integer.toHexString(instructions[j]); s2.length() < 4; s2 = "0" + s2) {}
                    System.out.print("0x" + s2 + ", ");
                }
                System.out.println("\n    };");
                System.out.println("\n    private static RE " + s + "Pattern = new RE(new REProgram(" + string + "));");
            }
            catch (final RESyntaxException ex) {
                System.out.println("Syntax error in expression \"" + array[i] + "\": " + ex.toString());
            }
            catch (final Exception ex2) {
                System.out.println("Unexpected exception: " + ex2.toString());
            }
            catch (final Error error) {
                System.out.println("Internal error: " + error.toString());
            }
        }
    }
}
