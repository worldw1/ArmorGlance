package dev.worldw1.armorglance;

final class Durability {
    static int percent(int remaining, int max) {
        return max <= 0 ? 100 : Math.clamp(100L * remaining / max, 0, 100);
    }
    static int color(int percent, int critical, int warning) {
        if (percent <= critical) return 0xffff6868;
        return percent <= warning ? 0xffffc05a : 0xff70e8bf;
    }
}
