package team.lodestar.helcraft_things;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(HelcraftThings.MODID)
public class HelcraftThings
{
    public static final String MODID = "helcraft_things";
    public static final Logger LOGGER = LogUtils.getLogger();

    public HelcraftThings(IEventBus modEventBus, ModContainer modContainer) {

        modContainer.registerConfig(ModConfig.Type.COMMON, EgshelsStenchConfig.SPEC);
    }

    public static ResourceLocation path(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}
