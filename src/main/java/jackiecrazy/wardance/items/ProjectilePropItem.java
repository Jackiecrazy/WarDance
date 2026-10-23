package jackiecrazy.wardance.items;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;

import java.util.List;

public class ProjectilePropItem extends Item {
    protected static final Properties prop = new Properties().rarity(Rarity.UNCOMMON).stacksTo(1);

    public ProjectilePropItem() {
        super(prop);
    }

    @Override
    public void appendHoverText(ItemStack stack, @org.jetbrains.annotations.Nullable Level p_41422_, List<Component> component, TooltipFlag flag) {
        component.add(Component.translatable("wardance.projectile.dummy").withStyle(ChatFormatting.WHITE));
    }
}
