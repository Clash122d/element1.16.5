// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

public enum Vulcan_sn
{
    public static final Vulcan_sn NotSpecified;
    public static final Vulcan_sn Title;
    public static final Vulcan_sn Sentence;
    private static final Vulcan_sn[] Vulcan_Z;
    
    private Vulcan_sn(final String name, final int ordinal) {
    }
    
    static {
        final String[] array = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "Z\"\u001b?O\f@$\u001b\u0000Z\u001cqg-\u00066N\b].\u0001'O\u0017qk").length();
        int char1 = 5;
        int index = -1;
        Label_0022: {
            break Label_0022;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 69);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0192: {
                        if (length2 > 1) {
                            break Label_0192;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 75;
                                case 1 -> 14;
                                case 2 -> 42;
                                case 3 -> 22;
                                case 4 -> 111;
                                case 5 -> 60;
                                default -> 87;
                            }));
                            ++n5;
                        } while (n2 == 0);
                    }
                    if (length2 > n5) {
                        continue;
                    }
                    break;
                }
                array[n++] = new String(charArray).intern();
            } while ((index += char1) < length);
        }
        final String[] array2 = array;
        NotSpecified = new Vulcan_sn(array2[1], 0);
        Title = new Vulcan_sn(array2[0], 1);
        Sentence = new Vulcan_sn(array2[2], 2);
        Vulcan_Z = new Vulcan_sn[] { Vulcan_sn.NotSpecified, Vulcan_sn.Title, Vulcan_sn.Sentence };
    }
}
