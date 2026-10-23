package jackiecrazy.wardance.registries;

import jackiecrazy.wardance.WarDance;
import jackiecrazy.wardance.entity.GrappleAction;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class WarSerializers {
    public static final DeferredRegister<EntityDataSerializer<?>> DEF_REG = DeferredRegister.create(ForgeRegistries.Keys.ENTITY_DATA_SERIALIZERS, WarDance.MODID);
    public static final RegistryObject<EntityDataSerializer<GrappleAction>> ACTION = DEF_REG.register("grapple_action", () -> EntityDataSerializer.simpleEnum(GrappleAction.class));
}
