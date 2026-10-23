package jackiecrazy.wardance.registries;

import jackiecrazy.wardance.WarDance;
import jackiecrazy.wardance.capability.quiver.QuiverMenu;
import jackiecrazy.wardance.client.screen.ponder.StudyTheBlade;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class WarContainers {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, WarDance.MODID);

    public static final RegistryObject<MenuType<QuiverMenu>> QUIVER_MENU = MENUS.register("quiver_menu", () -> IForgeMenuType.create(QuiverMenu::new));
    public static final RegistryObject<MenuType<StudyTheBlade>> WEEB_MENU = MENUS.register("weeb_menu", () -> IForgeMenuType.create(StudyTheBlade::new));
}
