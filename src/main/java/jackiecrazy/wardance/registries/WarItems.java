package jackiecrazy.wardance.registries;

import jackiecrazy.wardance.WarDance;
import jackiecrazy.wardance.items.DummyItem;
import jackiecrazy.wardance.items.ManualItem;
import jackiecrazy.wardance.items.ProjectilePropItem;
import jackiecrazy.wardance.items.ScrollItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class WarItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WarDance.MODID);

    public static final RegistryObject<Item> SCROLL = ITEMS.register("scroll", ScrollItem::new);
    public static final RegistryObject<Item> DUMMY = ITEMS.register("dummy", DummyItem::new);
    public static final RegistryObject<Item> MANUAL = ITEMS.register("manual", ManualItem::new);
    public static final RegistryObject<Item> PROJECTILE = ITEMS.register("projectile_prop", ProjectilePropItem::new);

}
