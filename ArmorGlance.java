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
        var config = new Config("critical","10","warning","30","exact","0");
        boolean exact = config.number("exact",0,0,1)==1;
        int critical = config.number("critical",10,0,100);
        int warning = Math.max(critical,config.number("warning",30,0,100));
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("armorglance","armor"), (gui,time) -> {
            var client = Minecraft.getInstance();
            if (client.player == null || client.screen != null || client.options.hideGui || client.player.isSpectator()) return;
            int x = gui.guiWidth()-72, y = gui.guiHeight()/2-40;
            for (var slot : SLOTS) {
                var stack = client.player.getItemBySlot(slot);
                if (!stack.isEmpty()) {
                    gui.fill(x,y,x+66,y+19,0xb5101520);
                    gui.renderItem(stack,x+2,y+1);
                    int remaining = stack.getMaxDamage()-stack.getDamageValue();
                    boolean wear = stack.isDamageableItem();
                    int percent = wear ? Durability.percent(remaining,stack.getMaxDamage()) : 100;
                    int tint = Durability.color(percent,critical,warning);
                    gui.drawString(client.font,wear ? (exact ? Integer.toString(remaining) : percent+"%") : "—",x+23,y+4,tint,true);
                    if (wear) {
                        gui.fill(x+23,y+14,x+62,y+16,0xff384250);
                        gui.fill(x+23,y+14,x+23+39*percent/100,y+16,tint);
                    }
                    y+=21;
                }
            }
        });
    }
}
