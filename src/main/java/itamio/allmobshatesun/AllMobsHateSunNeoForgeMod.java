package itamio.allmobshatesun;

import net.minecraft.world.entity.monster.Monster;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@Mod(AllMobsHateSunNeoForgeMod.MOD_ID)
public class AllMobsHateSunNeoForgeMod {
    public static final String MOD_ID = "allmobshatesun263";

    public AllMobsHateSunNeoForgeMod(IEventBus eventBus) {
        NeoForge.EVENT_BUS.addListener(this::onEntityTick);
    }

    private void onEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof Monster monster)) return;
        if (monster.level().isClientSide()) return;
        if (!monster.level().isBrightOutside()) return;
        if (monster.isInWaterOrRain() || monster.isInPowderSnow || monster.wasInPowderSnow) return;
        if (monster.isOnFire()) return;
        var pos = monster.blockPosition();
        if (monster.level().canSeeSky(pos)) {
            monster.igniteForSeconds(8.0f);
        }
    }
}
