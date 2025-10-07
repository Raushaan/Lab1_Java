package edu.neu.mgen.lab1;

import java.util.ArrayList;

public class arraylist {
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();
        names.add("Alice");
        names.add("Brian");
        names.add("Clara");
        names.add("David");
        names.add("Emily");

        ArrayList<String> switchedNames = new ArrayList<>();
        for (String name : names) {
            switchedNames.add(switchLetters(name));
        }

        System.out.println("Names = " + listToString(names));
        System.out.println("Names (switched) = " + listToString(switchedNames));
    }

    private static String switchLetters(String name) {
        if (name.length() <= 1) return name; 

        char first = name.charAt(0);
        char last = name.charAt(name.length() - 1);
        String middle = name.substring(1, name.length() - 1);

        String switched = Character.toUpperCase(last) + middle.toLowerCase() + Character.toLowerCase(first);
        return switched;
    }

    private static String listToString(ArrayList<String> list) {
        StringBuilder sb = new StringBuilder("{ ");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i < list.size() - 1) sb.append(", ");
        }
        sb.append(" }");
        return sb.toString();
    }
}
    