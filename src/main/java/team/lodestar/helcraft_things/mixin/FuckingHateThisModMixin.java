package team.lodestar.helcraft_things.mixin;

import com.adonis.fluid.handler.FluidContactEffectHandler;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FluidContactEffectHandler.class)
public class FuckingHateThisModMixin {

    /**
     * @author SammySemicolon
     * @reason 20% of our server's cpu
     */
    @Overwrite
    public static void onEntityTick(EntityTickEvent.Pre event) {
    }
}
