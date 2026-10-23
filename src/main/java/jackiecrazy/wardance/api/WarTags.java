package jackiecrazy.wardance.api;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITag;

public class WarTags {
    public static final TagKey<DamageType> NO_DARKTIDE_DMG = TagKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("wardance", "no_composure"));
    public static final TagKey<DamageType> NO_SPIRIT_COST = TagKey.create(Registries.DAMAGE_TYPE, new ResourceLocation("wardance", "no_spirit_cost"));

    public static final ResourceLocation COMFORT = new ResourceLocation("wardance", "comfort");
    public static final ITag<MobEffect> C = ForgeRegistries.MOB_EFFECTS.tags().getTag(ForgeRegistries.MOB_EFFECTS.tags().createTagKey(COMFORT));
}
