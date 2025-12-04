package com.jspiders.practise;

public class practise3 {
    public static void main(String[] args) {
        String s1 = "hello how are you";
        s1 = s1.toLowerCase();
        String res = "";
        String[] s2 = s1.split("\\s+");

        for (int i = 0; i < s2.length; i++) {
            char[] ch = s2[i].toCharArray();

            for (int j = 0; j < ch.length; j++) {
                if (ch[j] == 'a' || ch[j] == 'e' || ch[j] == 'i' || ch[j] == 'o' || ch[j] == 'u') {
                    if (ch.length > 1) {
                        ch[j] = ch[ch.length - 2];
                    }
                }
                if (ch.length > 1 && (ch[ch.length - 1] == 'a' || ch[ch.length - 1] == 'e' || ch[ch.length - 1] == 'i' || ch[ch.length - 1] == 'o' || ch[ch.length - 1] == 'u')) {

                    ch[j] = ch[1];
                }
            }

            res += new String(ch) + " ";
        }

        System.out.println(res.trim());
    }
}
