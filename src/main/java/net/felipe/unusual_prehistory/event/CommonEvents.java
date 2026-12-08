package net.felipe.unusual_prehistory.event;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.entity.stone_fossil.Ammonite;
import net.felipe.unusual_prehistory.entity.stone_fossil.Leedsichthys;
import net.felipe.unusual_prehistory.registry.UP2Entities;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;

@Mod.EventBusSubscriber(modid = UnusualPrehistory2.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonEvents {

    @SubscribeEvent
    public static void registerEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(UP2Entities.AMMONITE.get(), Ammonite.registerAttributes().build());
        event.put(UP2Entities.LEEDSICHTHYS.get(), Leedsichthys.registerAttributes().build());
    }
}
