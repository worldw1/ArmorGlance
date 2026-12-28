package dev.worldw1.armorglance;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;

public final class ArmorGlance implements ClientModInitializer {
    private static final EquipmentSlot[] SLOTS = { EquipmentSlot.HEAD, EquipmentSlot.CHEST,
            EquipmentSlot.LEGS, EquipmentSlot.FEET };
    public void onInitializeClient() {
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("armorglance","armor"), (gui,time) -> {
            var client = Minecraft.getInstance();
            if (client.player == null || client.options.hideGui || client.player.isSpectator()) return;
            int x = gui.guiWidth()-72, y = gui.guiHeight()/2-40;
            for (var slot : SLOTS) {
                var stack = client.player.getItemBySlot(slot);
                if (!stack.isEmpty()) {
                    gui.fill(x,y,x+66,y+19,0xb5101520);
                    gui.renderItem(stack,x+2,y+1);
                    int remaining = stack.getMaxDamage()-stack.getDamageValue();
                    boolean wear = stack.isDamageableItem();
                    int percent = wear ? Math.clamp(100L*remaining/stack.getMaxDamage(),0,100) : 100;
                    int tint = percent <= 10 ? 0xffff6868 : percent <= 30 ? 0xffffc05a : 0xff70e8bf;
                    gui.drawString(client.font,wear ? percent+"%" : "—",x+23,y+4,tint,true);
                    if (wear) {
                        gui.fill(x+23,y+14,x+62,y+16,0xff384250);
                        gui.fill(x+23,y+14,x+23+39*percent/100,y+16,tint);
                    }
                }
                y+=21;
            }
        });
    }
}
