package com.example.escudo;

public class EscudoSizeManager {
    private static int currentSize = 1;

    public static void cycleSize() {
        currentSize = switch (currentSize) {
            case 1 -> 3;
            case 3 -> 5;
            case 5 -> 7;
            default -> 1;
        };
    }

    public static int getCurrentSize() {
        return currentSize;
    }

    public static int getXpCost() {
        return switch (currentSize) {
            case 1 -> 20;
            case 3 -> 60;
            case 5 -> 140;
            case 7 -> 260;
            default -> 9999;
        };
    }
}
