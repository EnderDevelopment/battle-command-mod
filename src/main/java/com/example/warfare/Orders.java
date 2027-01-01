package com.example.warfare;

import java.util.List;

public final class Orders {
    private Orders() {
    }

    public static final class Order {
        public final String id;
        public final String name;
        public final String description;
        public final int durationTicks;
        public final int amplifier;

        Order(String id, String name, String description, int durationTicks, int amplifier) {
            this.id = id;
            this.name = name;
            this.description = description;
            this.durationTicks = durationTicks;
            this.amplifier = amplifier;
        }
    }

    public static final Order ASSAULT = new Order("assault", "Assault", "Speed and Strength for the strike team.", 20 * 60, 1);
    public static final Order TRENCH = new Order("trench", "Dig Trench", "Haste for digging fortifications.", 20 * 120, 2);
    public static final Order DEFENSE = new Order("defense", "Hold Defense", "Resistance and Slowness to hold the line.", 20 * 90, 1);
    public static final Order RECON = new Order("recon", "Recon", "Night vision and glowing marks for scouts.", 20 * 90, 0);
    public static final Order RETREAT = new Order("retreat", "Retreat", "Speed and Regeneration for withdrawal.", 20 * 45, 1);

    public static final List<Order> ALL = List.of(ASSAULT, TRENCH, DEFENSE, RECON, RETREAT);

    public static Order byId(String id) {
        for (Order o : ALL) {
            if (o.id.equals(id)) {
                return o;
            }
        }
        return null;
    }
}
